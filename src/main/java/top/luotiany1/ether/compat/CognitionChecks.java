package top.luotiany1.ether.compat;

import java.util.*;
import com.mojang.authlib.GameProfile;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.*;
import net.minecraft.inventory.*;
import net.minecraft.item.*;
import net.minecraft.item.crafting.*;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.*;
import net.minecraft.util.DamageSource;
import net.minecraft.world.WorldServer;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraftforge.event.entity.living.*;
import top.luotiany1.ether.cognition.*;
import top.luotiany1.ether.legacy.client.mod_olympian;

public final class CognitionChecks {
    private static void check(boolean condition, String message) { if (!condition) throw new AssertionError(message); }

    public static void run(WorldServer world) {
        progress();
        scheduling();
        curse();
        if (CognitionConfig.enabled) {
            recipes(world);
            playerLifecycle(world);
        } else {
            check(CognitionContent.materialRecipes == 0, "Disabled feature registered material recipes");
            check(!CognitionSystem.affected(new FakePlayer(world, new GameProfile(UUID.randomUUID(), "DisabledTest"))),
                "Disabled feature affects players");
            System.out.println("ETHER_COGNITION_DISABLED_OK");
        }
        System.out.println("ETHER_COGNITION_OK");
    }

    private static void progress() {
        CognitionState state = new CognitionState();
        state.resistance = 2;
        for (int i = 0; i < CognitionConfig.exposureTicks; i++) state.tickProgress(true, false);
        check(state.entered && state.resistance == 1 && state.corruption == 0, "Resistance must absorb exposure first");
        for (int i = 0; i < CognitionConfig.exposureTicks * 2; i++) state.tickProgress(true, false);
        check(state.corruption == 1 && state.resistance == 0, "Exposure amount");
        for (int i = 0; i < CognitionConfig.recoveryTicks - 1; i++) state.tickProgress(false, true);
        check(state.corruption == 1, "Recovery fired early");
        state.tickProgress(false, true);
        check(state.corruption == 0 && state.resistance == 0, "Recovery to zero");
        for (int i = 0; i < CognitionConfig.resistanceTicks; i++) state.tickProgress(false, true);
        check(state.resistance == 1, "Resistance accumulation");
        state.resistance = 25;
        for (int i = 0; i < CognitionConfig.resistanceTicks; i++) state.tickProgress(false, true);
        check(state.resistance == 25, "Resistance exceeded cap");
        state.corruption = 16;
        for (int i = 0; i < 10; i++) state.sleep(new Random(i));
        check(state.corruption == 15, "Sleep floor must be 15");
        state.corruption = 8;
        state.sleep(new Random(1));
        check(state.corruption == 8, "Sleep below floor");
        double inversion = CognitionConfig.inversionChance, cap = CognitionConfig.capChance;
        try {
            CognitionConfig.inversionChance = 1;
            state.corruption = 0;
            state.resistance = 15;
            state.resistanceCap = 27;
            check(state.drinkInHeaven(new Random(1)) == 1 && state.corruption == 15
                && state.resistance == 0 && state.resistanceCap == 25, "Essence inversion");
            CognitionConfig.inversionChance = 0;
            CognitionConfig.capChance = 1;
            check(state.drinkInHeaven(new Random(2)) == 2 && state.resistanceCap == 26, "Essence cap upgrade");
        } finally { CognitionConfig.inversionChance = inversion; CognitionConfig.capChance = cap; }
        state.exposureClock = 17;
        CognitionState restored = CognitionState.read(state.write());
        check(restored.corruption == 15 && restored.resistanceCap == 26 && restored.exposureClock == 17, "NBT state round trip");
        System.out.println("ETHER_COGNITION_PROGRESS_OK");
    }

    private static void scheduling() {
        int currentMin = CognitionConfig.currentMin, currentMax = CognitionConfig.currentMax;
        int lowerMin = CognitionConfig.lowerMin, lowerMax = CognitionConfig.lowerMax;
        Random random = new Random(351647);
        try {
            for (int tier = 1; tier <= 4; tier++) {
                CognitionState state = new CognitionState();
                state.corruption = new int[]{25, 50, 75, 95}[tier - 1];
                state.tickEffects(random);
                for (int slot = 0; slot < tier * 3; slot++) {
                    boolean current = slot / 3 == tier - 1;
                    check(state.slotWait[slot] >= (current ? currentMin : lowerMin)
                        && state.slotWait[slot] <= (current ? currentMax : lowerMax), "Pool interval bounds");
                }
                CognitionConfig.currentMin = CognitionConfig.currentMax = 1;
                CognitionConfig.lowerMin = CognitionConfig.lowerMax = 1;
                Arrays.fill(state.slotWait, 1);
                long triggered = state.tickEffects(random);
                check(Long.bitCount(triggered) == tier * 3, "Independent pool slots did not reach " + tier * 3);
                for (int slot = 0; slot < tier * 3; slot++) {
                    int duration = state.effects[state.slotEffect[slot]];
                    boolean current = slot / 3 == tier - 1;
                    check(duration >= (current ? CognitionConfig.currentDurationMin : CognitionConfig.lowerDurationMin)
                        && duration <= (current ? CognitionConfig.currentDurationMax : CognitionConfig.lowerDurationMax), "Pool duration bounds");
                }
                CognitionState restored = CognitionState.read(state.write());
                check(restored.mask() == state.mask(), "Active effect NBT lost slots");
                for (int tick = 0; tick < 1200; tick++) {
                    state.tickEffects(random);
                    int[] counts = new int[4];
                    for (CognitionEffect effect : CognitionEffect.values()) if (state.active(effect)) {
                        int pool = effect.threshold == 25 ? 0 : effect.threshold == 50 ? 1 : effect.threshold == 75 ? 2 : 3;
                        counts[pool]++;
                    }
                    for (int pool = 0; pool < 4; pool++)
                        check(counts[pool] <= 3 && (pool < tier || counts[pool] == 0), "Effect pool exceeded quota");
                }
                state.witherLocked = true;
                check(state.tickEffects(random) == 0 && state.mask() == 0, "Curse must remove and suppress all episodes");
                CognitionConfig.currentMin = currentMin; CognitionConfig.currentMax = currentMax;
                CognitionConfig.lowerMin = lowerMin; CognitionConfig.lowerMax = lowerMax;
            }
        } finally {
            CognitionConfig.currentMin = currentMin; CognitionConfig.currentMax = currentMax;
            CognitionConfig.lowerMin = lowerMin; CognitionConfig.lowerMax = lowerMax;
        }
        System.out.println("ETHER_COGNITION_POOLS_OK caps=3,6,9,12");
    }

    private static void curse() {
        CognitionState state = new CognitionState();
        state.corruption = 99;
        state.increase(1);
        check(state.witherLocked && state.curseLevel() == 1, "Curse at 100");
        state.curseTicks = 1200;
        check(state.curseLevel() == 2 && state.curseDamage() == 2, "One minute Wither II");
        state.curseTicks = 6000;
        check(state.curseLevel() == 3 && state.curseDamage() == 4, "Five minute Wither III");
        state.curseTicks = 9600;
        check(state.curseLevel() == 6 && state.curseDamage() == 32, "Eight minute Wither VI");
        state.curseTicks = 10800;
        check(state.curseLevel() == 7 && state.curseDamage() == 40, "Final hit is twenty hearts");
        state.reduce(100);
        check(state.witherLocked && state.corruption == 0, "Purification must not unlock the curse");
        CognitionState restored = CognitionState.read(state.write());
        check(restored.witherLocked && restored.curseTicks == 10800, "Curse lost on reload");
        restored.evilDeath();
        check(restored.corruption == 25 && !restored.witherLocked && restored.curseTicks == 0, "Evil death inheritance");
        System.out.println("ETHER_COGNITION_CURSE_CURVE_OK final=40hp");
    }

    private static void recipes(WorldServer world) {
        check(CognitionContent.materialRecipes > 100, "Missing Ether material conversions");
        ItemStack result = FurnaceRecipes.instance().getSmeltingResult(new ItemStack(mod_olympian.HolyStone));
        check(result != null && result.getItem() == CognitionContent.primordial, "Legacy material smelting");
        result = FurnaceRecipes.instance().getSmeltingResult(new ItemStack(top.luotiany1.ether.reborn.common.items.ItemManager.sapphire));
        check(result != null && result.getItem() == CognitionContent.primordial, "Reborn material smelting");
        check(!CognitionContent.isMaterial(CognitionContent.primordial) && !CognitionContent.isMaterial(CognitionContent.essence)
            && !CognitionContent.isMaterial(Items.diamond) && !CognitionContent.isMaterial(top.luotiany1.ether.reborn.common.items.ItemManager.lighter),
            "Conversion must exclude vanilla, pseudo lighter and recipe outputs");
        InventoryCrafting matrix = new InventoryCrafting(new Container() {
            @Override public boolean canInteractWith(EntityPlayer player) { return true; }
        }, 3, 3);
        for (int i = 0; i < 9; i++) matrix.setInventorySlotContents(i, new ItemStack(i == 4 ? Items.glass_bottle : CognitionContent.primordial));
        result = CraftingManager.getInstance().findMatchingRecipe(matrix, world);
        check(result != null && result.getItem() == CognitionContent.essence && result.getMaxStackSize() == 1, "Essence recipe and stack limit");
        matrix.setInventorySlotContents(0, new ItemStack(Items.glass_bottle));
        matrix.setInventorySlotContents(4, new ItemStack(CognitionContent.primordial));
        result = CraftingManager.getInstance().findMatchingRecipe(matrix, world);
        check(result == null || result.getItem() != CognitionContent.essence, "Essence recipe must be shaped");
        System.out.println("ETHER_COGNITION_RECIPES_OK count=" + CognitionContent.materialRecipes);
    }

    private static void playerLifecycle(WorldServer world) {
        FakePlayer player = new FakePlayer(world, new GameProfile(UUID.randomUUID(), "CognitionTest"));
        player.playerNetServerHandler = new net.minecraft.network.NetHandlerPlayServer(
            net.minecraft.server.MinecraftServer.getServer(), new net.minecraft.network.NetworkManager(false), player);
        player.capabilities.isCreativeMode = false;
        CognitionState state = CognitionSystem.get(player);
        state.entered = true;
        state.corruption = 50;
        state.effects[CognitionEffect.POISON.ordinal()] = 100;
        CognitivePotions.apply(player, Potion.poison, 100, 0);
        state.increase(50);
        CognitionSystem.clearEpisodes(player, state);
        CognitionSystem.enforceWither(player, state);
        check(!player.isPotionActive(Potion.poison) && player.isPotionActive(Potion.wither) && state.mask() == 0,
            "Curse must remove previous cognitive debuffs");
        player.clearActivePotions();
        CognitionSystem.enforceWither(player, state);
        check(player.isPotionActive(Potion.wither), "Milk cannot clear locked Wither");
        state.curseTicks = 1200;
        CognitionSystem.enforceWither(player, state);
        check(player.getActivePotionEffect(Potion.wither).getAmplifier() == 1, "Runtime Wither amplifier");
        player.setHealth(4);
        player.heal(8);
        check(player.getHealth() == 12, "Healing must remain possible during the curse");
        potionOwnership(world);
        LivingHurtEvent hurt = new LivingHurtEvent(player, DamageSource.wither, 1);
        new CognitionSystem().hurt(hurt);
        check(hurt.ammount == 2, "Runtime Wither single-hit damage");
        boolean enabled = CognitionConfig.enabled;
        try {
            CognitionConfig.enabled = false;
            new CognitionSystem().tick(new cpw.mods.fml.common.gameevent.TickEvent.PlayerTickEvent(
                cpw.mods.fml.common.gameevent.TickEvent.Phase.END, player));
            check(!player.isPotionActive(Potion.wither) && state.witherLocked && state.curseTicks == 1200,
                "Disabling cognition must suspend the curse without losing its clock");
        } finally { CognitionConfig.enabled = enabled; }
        CognitionSystem.enforceWither(player, state);
        check(player.isPotionActive(Potion.wither), "Re-enabling cognition must resume the curse");
        CognitionSystem.save(player);
        FakePlayer clone = new FakePlayer(world, new GameProfile(UUID.randomUUID(), "CognitionClone"));
        new CognitionSystem().clonePlayer(new net.minecraftforge.event.entity.player.PlayerEvent.Clone(clone, player, false));
        check(CognitionSystem.get(clone).witherLocked && CognitionSystem.get(clone).curseTicks == 1200, "Clone lost curse");
        new CognitionSystem().death(new LivingDeathEvent(player, DamageSource.wither));
        check(state.corruption == 25 && !state.witherLocked, "Wither death must leave 25 percent");
        player.dimension = 0;
        state.corruption = 3;
        CognitionContent.drink(player);
        check(state.corruption == 1, "Overworld essence reduction");
        CognitionContent.drink(player);
        check(state.corruption == 0, "Essence can purify to zero");
        CognitionContent.drink(player);
        check(state.resistance == 1, "Overworld essence resistance");
        player.dimension = top.luotiany1.ether.EtherConfig.netherDimension;
        state.corruption = 5;
        CognitionContent.drink(player);
        check(state.corruption == 1, "Pseudo Nether essence reduction");
        player.dimension = 123456;
        CognitionContent.drink(player);
        check(state.corruption == 0, "Other-dimension essence reduction");
        CognitionContent.drink(player);
        check(state.resistance == 2, "Other-dimension resistance");
        player.dimension = world.provider.dimensionId;
        for (int x = 1200; x <= 1215; x++) for (int z = 0; z <= 15; z++)
            world.setBlock(x, 200, z, Blocks.stone, 0, 2);
        double[] landing = SafeHeavenTravel.findLanding(world, 75, 0, 1204, 4);
        check(landing != null && CognitionSystem.safeFeet(world, landing[0], landing[1], landing[2]), "Safe teleport landing");
        sleep(world);
        System.out.println("ETHER_COGNITION_LIFECYCLE_OK milk,healing,clone,death,essence,landing");
    }

    private static void potionOwnership(WorldServer world) {
        FakePlayer player = new FakePlayer(world, new GameProfile(UUID.randomUUID(), "PotionOwnerTest"));
        player.playerNetServerHandler = new net.minecraft.network.NetHandlerPlayServer(
            net.minecraft.server.MinecraftServer.getServer(), new net.minecraft.network.NetworkManager(false), player);
        PotionEffect external = new PotionEffect(Potion.moveSlowdown.id, 6000, 1);
        player.addPotionEffect(external);
        CognitivePotions.apply(player, Potion.moveSlowdown, 300, 0);
        CognitivePotions.releaseAll(player);
        check(player.getActivePotionEffect(Potion.moveSlowdown) == external, "Existing external potion was removed");
        player.clearActivePotions();
        CognitivePotions.apply(player, Potion.moveSlowdown, 300, 0);
        CognitivePotions.releaseAll(player);
        check(!player.isPotionActive(Potion.moveSlowdown), "Own potion was not removed");
        CognitivePotions.apply(player, Potion.moveSlowdown, 300, 0);
        player.addPotionEffect(new PotionEffect(Potion.moveSlowdown.id, 6000, 1));
        CognitivePotions.releaseAll(player);
        check(player.getActivePotionEffect(Potion.moveSlowdown).getAmplifier() == 1
            && player.getActivePotionEffect(Potion.moveSlowdown).getDuration() == 6000, "External stronger potion was removed");
        player.clearActivePotions();
        CognitivePotions.apply(player, Potion.moveSlowdown, 300, 0);
        player.addPotionEffect(new PotionEffect(Potion.moveSlowdown.id, 6000, 0));
        CognitivePotions.releaseAll(player);
        check(player.getActivePotionEffect(Potion.moveSlowdown).getDuration() == 6000, "External extension was removed");
        player.clearActivePotions();
        CognitivePotions.apply(player, Potion.poison, 300, 0);
        net.minecraft.nbt.NBTTagList saved = CognitivePotions.write(player);
        CognitivePotions.forget(player);
        CognitivePotions.restore(player, saved);
        CognitivePotions.releaseAll(player);
        check(!player.isPotionActive(Potion.poison), "Own potion ownership did not survive save/restore");
        CognitivePotions.apply(player, Potion.poison, 300, 0);
        player.removePotionEffect(Potion.poison.id);
        PotionEffect replacement = new PotionEffect(Potion.poison.id, 300, 0);
        player.addPotionEffect(replacement);
        CognitivePotions.releaseAll(player);
        check(player.getActivePotionEffect(Potion.poison) == replacement, "External replacement identity was not preserved");
        System.out.println("ETHER_COGNITION_POTION_OWNERSHIP_OK existing,stronger,extended,replaced,reloaded");
    }

    private static final class Sleeper extends FakePlayer {
        Sleeper(WorldServer world) { super(world, new GameProfile(UUID.randomUUID(), "SleepTest")); }
        @Override public boolean isPlayerFullyAsleep() { return true; }
    }

    private static void sleep(WorldServer world) {
        Sleeper player = new Sleeper(world);
        player.dimension = 0;
        player.capabilities.isCreativeMode = false;
        CognitionState state = CognitionSystem.get(player);
        state.corruption = 21;
        long oldTime = world.getWorldTime();
        world.setWorldTime(0);
        try {
            CognitionSystem handler = new CognitionSystem();
            handler.tick(new cpw.mods.fml.common.gameevent.TickEvent.PlayerTickEvent(
                cpw.mods.fml.common.gameevent.TickEvent.Phase.END, player));
            handler.wake(new net.minecraftforge.event.entity.player.PlayerWakeUpEvent(player, false, false, true));
            int after = state.corruption;
            check(after >= 16 && after <= 20, "Completed sleep must remove 1-5 percent");
            handler.wake(new net.minecraftforge.event.entity.player.PlayerWakeUpEvent(player, false, false, true));
            check(state.corruption == after, "One sleep must not be counted twice");
            handler.tick(new cpw.mods.fml.common.gameevent.TickEvent.PlayerTickEvent(
                cpw.mods.fml.common.gameevent.TickEvent.Phase.END, player));
            handler.wake(new net.minecraftforge.event.entity.player.PlayerWakeUpEvent(player, false, true, true));
            check(state.corruption == after, "Interrupted sleep must not purify");
        } finally { world.setWorldTime(oldTime); }
        System.out.println("ETHER_COGNITION_SLEEP_OK");
    }
}
