package top.luotiany1.ether.cognition;

import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.eventhandler.EventPriority;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.TickEvent;
import java.util.*;
import net.minecraft.entity.*;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.player.*;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.*;
import net.minecraft.util.*;
import net.minecraft.world.World;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.living.*;
import net.minecraftforge.event.entity.player.*;
import top.luotiany1.ether.EtherConfig;
import static top.luotiany1.ether.cognition.CognitionEffect.*;

public final class CognitionSystem {
    private static final String KEY = "EtherCognition";
    private static final Map<EntityPlayer, CognitionState> states = new WeakHashMap<EntityPlayer, CognitionState>();
    private static final Map<EntityPlayer, RuntimeState> runtime = new WeakHashMap<EntityPlayer, RuntimeState>();
    public static final DamageSource MIASMA = new DamageSource("ether_miasma").setDamageBypassesArmor().setDamageIsAbsolute().setDamageAllowedInCreativeMode();

    private static final class RuntimeState {
        boolean sleepEligible, anchorValid;
        double anchorX, anchorY, anchorZ;
        int anchorDimension, teleportCooldown;
        int lastSwingTick = -1000;
    }

    public static void init() {
        CognitionSystem handler = new CognitionSystem();
        MinecraftForge.EVENT_BUS.register(handler);
        FMLCommonHandler.instance().bus().register(handler);
    }

    public static CognitionState get(EntityPlayer player) {
        CognitionState state = states.get(player);
        if (state == null) {
            NBTTagCompound persisted = player.getEntityData().getCompoundTag(EntityPlayer.PERSISTED_NBT_TAG);
            state = CognitionState.read(persisted.getCompoundTag(KEY));
            states.put(player, state);
            CognitivePotions.restore(player, persisted.getTagList("EtherCognitionPotions", 10));
        }
        return state;
    }

    public static void save(EntityPlayer player) {
        NBTTagCompound data = player.getEntityData();
        if (!data.hasKey(EntityPlayer.PERSISTED_NBT_TAG))
            data.setTag(EntityPlayer.PERSISTED_NBT_TAG, new NBTTagCompound());
        data.getCompoundTag(EntityPlayer.PERSISTED_NBT_TAG).setTag(KEY, get(player).write());
        data.getCompoundTag(EntityPlayer.PERSISTED_NBT_TAG).setTag("EtherCognitionPotions", CognitivePotions.write(player));
    }

    public static boolean affected(EntityPlayer player) {
        return CognitionConfig.enabled && player.isEntityAlive()
            && (CognitionConfig.affectCreative || !player.capabilities.isCreativeMode);
    }

    public static void sync(EntityPlayerMP player, int flash) {
        save(player);
        if (!(player instanceof net.minecraftforge.common.util.FakePlayer))
            CognitionNetwork.sync(player, get(player), affected(player), flash);
    }

    private static RuntimeState runtime(EntityPlayer player) {
        RuntimeState state = runtime.get(player);
        if (state == null) { state = new RuntimeState(); runtime.put(player, state); }
        return state;
    }

    @SubscribeEvent public void tick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !(event.player instanceof EntityPlayerMP)) return;
        EntityPlayerMP player = (EntityPlayerMP)event.player;
        CognitionState state = get(player);
        if (!affected(player)) {
            suspend(player, state);
            if (player.ticksExisted % 20 == 0) sync(player, 0);
            return;
        }
        long previousMask = state.mask();
        boolean previousLock = state.witherLocked;
        state.tickProgress(player.dimension == EtherConfig.netherDimension, CognitionConfig.isHeaven(player.dimension));
        if (state.witherLocked) clearEpisodes(player, state);
        long started = state.tickEffects(player.getRNG());
        long stopped = previousMask & ~state.mask();
        for (CognitionEffect effect : CognitionEffect.values()) {
            Potion potion = potionFor(effect);
            if ((stopped & effect.bit()) == 0 || potion == null) continue;
            boolean stillActive = false;
            for (CognitionEffect other : CognitionEffect.values())
                if (state.active(other) && potionFor(other) == potion) stillActive = true;
            if (!stillActive) CognitivePotions.release(player, potion.id);
        }
        for (CognitionEffect effect : CognitionEffect.values())
            if ((started & effect.bit()) != 0) start(player, state, effect);
        if (state.witherLocked) {
            state.curseTicks++;
            if (state.curseTicks > 3600) award(player, CognitionAchievements.boundary);
            if (state.curseTicks > 6000) award(player, CognitionAchievements.serious);
            if (state.curseDamage() >= 40) {
                award(player, CognitionAchievements.finale);
                player.hurtResistantTime = 0;
                player.attackEntityFrom(MIASMA, 40);
                if (player.isEntityAlive()) {
                    player.setHealth(0);
                    player.onDeath(MIASMA);
                }
                return;
            }
            enforceWither(player, state);
        }
        RuntimeState transientState = runtime(player);
        if (player.isPlayerFullyAsleep()) transientState.sleepEligible = true;
        if (transientState.teleportCooldown > 0) transientState.teleportCooldown--;
        if (state.active(SPRINT_FAILURE) && player.ticksExisted % 10 == 0) player.setSprinting(false);
        if (player.ticksExisted % 20 == 0) {
            if (state.active(EXHAUSTION)) player.addExhaustion(.5f);
            if (state.active(HOTBAR_DRIFT) && player.getRNG().nextInt(3) == 0) {
                player.inventory.currentItem = (player.inventory.currentItem + 1) % 9;
                player.playerNetServerHandler.sendPacket(new net.minecraft.network.play.server.S09PacketHeldItemChange(player.inventory.currentItem));
            }
            if (state.active(USE_INTERRUPTION) && player.isUsingItem()
                && player.getItemInUse().getItem() != CognitionContent.essence) player.stopUsingItem();
        }
        if (player.ticksExisted % 10 == 0) nearbyEffects(player, state);
        if (state.active(RUBBERBAND) && player.ticksExisted % 60 == 0 && transientState.anchorValid
            && transientState.anchorDimension == player.dimension && player.ridingEntity == null
            && player.getDistanceSq(transientState.anchorX, transientState.anchorY, transientState.anchorZ) < 256
            && safeFeet(player.worldObj, transientState.anchorX, transientState.anchorY, transientState.anchorZ)) {
            player.playerNetServerHandler.setPlayerLocation(transientState.anchorX, transientState.anchorY, transientState.anchorZ,
                player.rotationYaw, player.rotationPitch);
        }
        if (player.ticksExisted % 80 == 5 && player.onGround && safeFeet(player.worldObj, player.posX, player.posY, player.posZ)) {
            transientState.anchorX = player.posX;
            transientState.anchorY = player.posY;
            transientState.anchorZ = player.posZ;
            transientState.anchorDimension = player.dimension;
            transientState.anchorValid = true;
        }
        if (started != 0 || previousMask != state.mask() || previousLock != state.witherLocked || player.ticksExisted % 20 == 0) sync(player, 0);
    }

    private static void award(EntityPlayerMP player, net.minecraft.stats.Achievement achievement) {
        if (!player.getStatFile().hasAchievementUnlocked(achievement)) player.addStat(achievement, 1);
    }

    public static void suspend(EntityPlayer player, CognitionState state) {
        clearEpisodes(player, state);
        PotionEffect wither = player.getActivePotionEffect(Potion.wither);
        if (state.witherLocked && wither != null && wither.getDuration() > 1000000)
            player.removePotionEffect(Potion.wither.id);
    }

    private static void start(EntityPlayerMP player, CognitionState state, CognitionEffect effect) {
        Potion potion = potionFor(effect);
        int amplifier = 0;
        switch (effect) {
            case SEVERE_SLOWNESS: case SEVERE_FATIGUE: case SEVERE_WEAKNESS: amplifier = 3; break;
            case VERTIGO: amplifier = 1; break;
            default: break;
        }
        if (potion != null) CognitivePotions.apply(player, potion, state.effects[effect.ordinal()], amplifier);
    }

    private static Potion potionFor(CognitionEffect effect) {
        switch (effect) {
            case SLOWNESS: case SEVERE_SLOWNESS: return Potion.moveSlowdown;
            case MINING_FATIGUE: case SEVERE_FATIGUE: return Potion.digSlowdown;
            case WEAKNESS: case SEVERE_WEAKNESS: return Potion.weakness;
            case HUNGER: return Potion.hunger;
            case NAUSEA: case VERTIGO: return Potion.confusion;
            case BLINDNESS: return Potion.blindness;
            case POISON: return Potion.poison;
            case WITHER: return Potion.wither;
            default: return null;
        }
    }

    public static void clearEpisodes(EntityPlayer player, CognitionState state) {
        CognitivePotions.releaseAll(player);
        state.clearEffects();
    }

    public static void enforceWither(EntityPlayer player, CognitionState state) {
        if (!state.witherLocked || !affected(player)) return;
        PotionEffect current = player.getActivePotionEffect(Potion.wither);
        if (current == null || current.getAmplifier() != state.curseLevel() - 1 || current.getDuration() < 1200) {
            player.removePotionEffect(Potion.wither.id);
            player.addPotionEffect(new PotionEffect(Potion.wither.id, Integer.MAX_VALUE, state.curseLevel() - 1));
        }
    }

    @SubscribeEvent(priority = EventPriority.LOWEST) public void livingUpdate(LivingEvent.LivingUpdateEvent event) {
        if (event.entityLiving instanceof EntityPlayerMP)
            enforceWither((EntityPlayer)event.entityLiving, get((EntityPlayer)event.entityLiving));
    }

    @SubscribeEvent(priority = EventPriority.LOWEST) public void hurt(LivingHurtEvent event) {
        if (event.entityLiving instanceof EntityPlayerMP && event.source == DamageSource.wither) {
            EntityPlayer player = (EntityPlayer)event.entityLiving;
            CognitionState state = get(player);
            if (affected(player) && state.witherLocked) event.ammount = state.curseDamage();
        }
    }

    @SubscribeEvent(priority = EventPriority.LOWEST) public void death(LivingDeathEvent event) {
        if (event.entityLiving instanceof EntityPlayerMP && CognitionConfig.enabled) {
            EntityPlayer player = (EntityPlayer)event.entityLiving;
            CognitionState state = get(player);
            boolean evilDeath = event.source == MIASMA || (event.source == DamageSource.wither
                && (state.witherLocked || state.active(WITHER)));
            if (evilDeath) state.evilDeath();
            state.witherLocked = false;
            state.curseTicks = 0;
            state.clearEffects();
            CognitivePotions.forget(player);
            save(player);
        }
    }

    @SubscribeEvent public void clonePlayer(PlayerEvent.Clone event) {
        if (event.entityPlayer.worldObj.isRemote) return;
        CognitionState copy = CognitionState.read(get(event.original).write());
        states.put(event.entityPlayer, copy);
        CognitivePotions.restore(event.entityPlayer, CognitivePotions.write(event.original));
        if (!event.wasDeath && event.entityPlayer instanceof EntityPlayerMP && affected(event.entityPlayer))
            for (CognitionEffect effect : CognitionEffect.values())
                if (copy.active(effect) && !copy.witherLocked) start((EntityPlayerMP)event.entityPlayer, copy, effect);
        runtime.remove(event.original);
        save(event.entityPlayer);
    }

    @SubscribeEvent public void login(cpw.mods.fml.common.gameevent.PlayerEvent.PlayerLoggedInEvent event) {
        if (event.player instanceof EntityPlayerMP) sync((EntityPlayerMP)event.player, 0);
    }
    @SubscribeEvent public void logout(cpw.mods.fml.common.gameevent.PlayerEvent.PlayerLoggedOutEvent event) {
        save(event.player);
        states.remove(event.player);
        runtime.remove(event.player);
        CognitivePotions.forget(event.player);
    }
    @SubscribeEvent public void respawn(cpw.mods.fml.common.gameevent.PlayerEvent.PlayerRespawnEvent event) {
        if (event.player instanceof EntityPlayerMP) sync((EntityPlayerMP)event.player, 0);
    }
    @SubscribeEvent public void dimension(cpw.mods.fml.common.gameevent.PlayerEvent.PlayerChangedDimensionEvent event) {
        runtime.remove(event.player);
        if (event.player instanceof EntityPlayerMP) sync((EntityPlayerMP)event.player, 0);
    }

    @SubscribeEvent public void wake(PlayerWakeUpEvent event) {
        EntityPlayer player = event.entityPlayer;
        if (!(player instanceof EntityPlayerMP)) return;
        RuntimeState transientState = runtime(player);
        boolean eligible = transientState.sleepEligible;
        transientState.sleepEligible = false;
        if (affected(player) && player.dimension == 0 && eligible && !event.wakeImmediatly && !event.updateWorld
            && event.setSpawn && player.worldObj.getWorldTime() % 24000 < 12000) {
            get(player).sleep(player.getRNG());
            sync((EntityPlayerMP)player, 0);
        }
    }

    @SubscribeEvent public void jump(LivingEvent.LivingJumpEvent event) {
        if (!(event.entityLiving instanceof EntityPlayerMP)) return;
        EntityPlayer player = (EntityPlayer)event.entityLiving;
        CognitionState state = get(player);
        if (affected(player) && (state.active(JUMP_LOCK) || (state.active(JUMP_FAILURE) && player.getRNG().nextBoolean())))
            player.motionY = Math.min(0, player.motionY);
    }

    @SubscribeEvent public void attack(AttackEntityEvent event) {
        EntityPlayer player = event.entityPlayer;
        if (player.worldObj.isRemote || !affected(player)) return;
        CognitionState state = get(player);
        if (state.active(ATTACK_HESITATION) && player.getRNG().nextInt(3) == 0) event.setCanceled(true);
        if (state.active(SLOW_SWING)) {
            RuntimeState transientState = runtime(player);
            if (player.ticksExisted - transientState.lastSwingTick < 12) event.setCanceled(true);
            else transientState.lastSwingTick = player.ticksExisted;
        }
    }

    @SubscribeEvent public void breakSpeed(PlayerEvent.BreakSpeed event) {
        if (!event.entityPlayer.worldObj.isRemote && affected(event.entityPlayer)) {
            CognitionState state = get(event.entityPlayer);
            if (state.active(FRACTURED_MINING) && (event.entityPlayer.ticksExisted / 10) % 2 == 0) event.newSpeed *= .2f;
        }
    }

    @SubscribeEvent public void pickup(EntityItemPickupEvent event) {
        if (!event.entityPlayer.worldObj.isRemote && affected(event.entityPlayer) && get(event.entityPlayer).active(PICKUP_DELAY))
            event.setCanceled(true);
    }

    @SubscribeEvent public void target(LivingSetAttackTargetEvent event) {
        if (event.target instanceof EntityPlayerMP && event.entityLiving instanceof IMob) {
            EntityPlayer player = (EntityPlayer)event.target;
            if (affected(player) && pacified(get(player)) && event.entityLiving instanceof EntityLiving) {
                ((EntityLiving)event.entityLiving).setAttackTarget(null);
                if (event.entityLiving instanceof EntityCreature) ((EntityCreature)event.entityLiving).setTarget(null);
            }
        }
    }

    @SubscribeEvent public void monsterAttack(LivingAttackEvent event) {
        if (event.entityLiving instanceof EntityPlayerMP && event.source.getEntity() instanceof IMob) {
            EntityPlayer player = (EntityPlayer)event.entityLiving;
            if (affected(player) && pacified(get(player))) event.setCanceled(true);
        }
    }

    private static boolean pacified(CognitionState state) {
        return state.active(HOSTILE_AMNESIA) || state.active(SOCIAL_INVERSION);
    }

    private static void nearbyEffects(EntityPlayerMP player, CognitionState state) {
        if (state.active(PASSIVE_HOSTILITY) || state.active(SOCIAL_INVERSION) || state.active(MOB_PANIC) || pacified(state)) {
            List entities = player.worldObj.getEntitiesWithinAABB(EntityLiving.class, player.boundingBox.expand(16, 8, 16));
            for (Object value : entities) {
                EntityLiving mob = (EntityLiving)value;
                if (mob instanceof IMob && pacified(state)) {
                    if (mob.getAttackTarget() == player) {
                        mob.setAttackTarget(null);
                        mob.getNavigator().clearPathEntity();
                    }
                    if (mob instanceof EntityCreature && ((EntityCreature)mob).getEntityToAttack() == player)
                        ((EntityCreature)mob).setTarget(null);
                }
                if (!(mob instanceof EntityAnimal)) continue;
                if (state.active(PASSIVE_HOSTILITY) || state.active(SOCIAL_INVERSION)) {
                    mob.getNavigator().tryMoveToEntityLiving(player, 1.25);
                    mob.faceEntity(player, 20, 20);
                    if (player.ticksExisted % 30 == 0 && mob.getDistanceSqToEntity(player) < 4
                        && mob.getEntitySenses().canSee(player)) player.attackEntityFrom(DamageSource.causeMobDamage(mob), 2);
                } else if (state.active(MOB_PANIC)) {
                    double dx = mob.posX - player.posX, dz = mob.posZ - player.posZ;
                    double length = Math.max(1, Math.sqrt(dx * dx + dz * dz));
                    mob.getNavigator().tryMoveToXYZ(mob.posX + dx / length * 6, mob.posY, mob.posZ + dz / length * 6, 1.6);
                }
            }
        }
        if ((state.active(DROP_SCATTER) || state.active(DROP_LAUNCH)) && player.ticksExisted % 40 == 0) {
            List drops = player.worldObj.getEntitiesWithinAABB(EntityItem.class, player.boundingBox.expand(8, 4, 8));
            int count = 0;
            for (Object value : drops) {
                if (++count > 32) break;
                EntityItem item = (EntityItem)value;
                item.motionX += (player.getRNG().nextDouble() - .5) * .25;
                item.motionZ += (player.getRNG().nextDouble() - .5) * .25;
                if (state.active(DROP_LAUNCH)) item.motionY = Math.max(item.motionY, .22);
                item.velocityChanged = true;
            }
        }
    }

    public static boolean safeFeet(World world, double x, double y, double z) {
        int bx = MathHelper.floor_double(x), by = MathHelper.floor_double(y), bz = MathHelper.floor_double(z);
        if (by < 2 || by >= world.getActualHeight() - 2 || !world.blockExists(bx, by, bz)) return false;
        net.minecraft.block.Block floor = world.getBlock(bx, by - 1, bz);
        if (!floor.getMaterial().isSolid() || floor == Blocks.cactus || floor == Blocks.fire) return false;
        AxisAlignedBB box = AxisAlignedBB.getBoundingBox(x - .3, y, z - .3, x + .3, y + 1.8, z + .3);
        return world.func_147461_a(box).isEmpty() && !world.isAnyLiquid(box)
            && world.getBlock(bx, by, bz) != Blocks.fire && world.getBlock(bx, by + 1, bz) != Blocks.fire;
    }
}
