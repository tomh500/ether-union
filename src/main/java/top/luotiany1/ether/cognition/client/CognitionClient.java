package top.luotiany1.ether.cognition.client;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.TickEvent;
import java.util.*;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityClientPlayerMP;
import net.minecraft.client.gui.*;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.init.Items;
import net.minecraft.item.*;
import net.minecraft.util.*;
import net.minecraftforge.client.event.*;
import org.lwjgl.input.Keyboard;
import top.luotiany1.ether.EtherConfig;
import top.luotiany1.ether.cognition.*;
import static top.luotiany1.ether.cognition.CognitionEffect.*;

public final class CognitionClient extends Gui {
    private static final ConcurrentLinkedQueue<CognitionNetwork.Status> incoming = new ConcurrentLinkedQueue<CognitionNetwork.Status>();
    private static CognitionNetwork.Status status = new CognitionNetwork.Status();
    private final Minecraft game = Minecraft.getMinecraft();
    private final Map<EntityItem, ItemStack> renderedDrops = new HashMap<EntityItem, ItemStack>();
    private EntityClientPlayerMP hookedPlayer;
    private DelayedMovement movement;
    private GuiScreen pendingInventory;
    private int guiDelay, ticks, flashTicks, flashAmount;
    private boolean replaying;

    public static void receive(CognitionNetwork.Status message) { incoming.offer(message); }
    public static CognitionNetwork.Status status() { return status; }
    public static void checkInputs() {
        if (!Boolean.getBoolean("ether.clientSmoke")) return;
        CognitionNetwork.Status previous = status;
        GuiScreen previousScreen = Minecraft.getMinecraft().currentScreen;
        try {
            Minecraft.getMinecraft().currentScreen = null;
            status = new CognitionNetwork.Status();
            status.enabled = status.distortions = true;
            status.mask = INPUT_LAG.bit();
            CognitionClient test = new CognitionClient();
            MovementInput raw = new MovementInput();
            DelayedMovement delayed = test.new DelayedMovement(raw);
            raw.moveForward = 1;
            for (int i = 0; i < 3; i++) {
                delayed.updatePlayerMoveState();
                if (delayed.moveForward != 0) throw new AssertionError("Movement input delay fired early");
            }
            delayed.updatePlayerMoveState();
            if (delayed.moveForward != 1) throw new AssertionError("Movement input did not arrive");
            raw.moveForward = 0;
            for (int i = 0; i < 3; i++) {
                delayed.updatePlayerMoveState();
                if (delayed.moveForward != 1) throw new AssertionError("Movement release delay fired early");
            }
            delayed.updatePlayerMoveState();
            if (delayed.moveForward != 0) throw new AssertionError("Movement release did not arrive");
            GuiOpenEvent gui = new GuiOpenEvent(new net.minecraft.client.gui.inventory.GuiInventory(test.game.thePlayer));
            test.gui(gui);
            if (!gui.isCanceled() || test.pendingInventory == null || test.guiDelay <= 0)
                throw new AssertionError("Inventory open was not delayed");
            status.locked = true;
            if (active(INPUT_LAG) || inputDelay() != 0) throw new AssertionError("Curse did not disable input impairments");
            System.out.println("ETHER_CLIENT_INPUT_DELAY_OK");
        } finally {
            status = previous;
            Minecraft.getMinecraft().currentScreen = previousScreen;
        }
    }
    private static boolean active(CognitionEffect effect) {
        return status.enabled && status.distortions && !status.locked && CognitionConfig.clientDistortions
            && (status.mask & effect.bit()) != 0;
    }
    private static int inputDelay() {
        return active(INPUT_STALL) ? 15 : active(INPUT_LAG) ? 3 : 0;
    }

    @SubscribeEvent public void tick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        ticks++;
        if (game.thePlayer == null || game.theWorld == null) {
            incoming.clear();
            status = new CognitionNetwork.Status();
            restoreMovement();
            pendingInventory = null;
            flashTicks = 0;
            restoreDrops();
            return;
        }
        CognitionNetwork.Status message;
        while ((message = incoming.poll()) != null) {
            status = message;
            if (message.flash > 0) { flashTicks = 60; flashAmount = message.flash; }
        }
        if (flashTicks > 0) flashTicks--;
        if (hookedPlayer != game.thePlayer) {
            restoreMovement();
            hookedPlayer = game.thePlayer;
        }
        boolean alteredMovement = inputDelay() > 0 || active(REVERSED_STRAFE) || active(BACKWARD_PULSE)
            || active(JUMP_LOCK) || active(JUMP_FAILURE);
        if (alteredMovement && !(game.thePlayer.movementInput instanceof DelayedMovement)) {
            movement = new DelayedMovement(game.thePlayer.movementInput);
            game.thePlayer.movementInput = movement;
        } else if (!alteredMovement) restoreMovement();
        if (game.currentScreen != null && movement != null) movement.queue.clear();
        if (pendingInventory != null) {
            if (!game.thePlayer.isEntityAlive() || Keyboard.isKeyDown(Keyboard.KEY_ESCAPE)) pendingInventory = null;
            else if (--guiDelay <= 0 || status.locked || !status.enabled) {
                GuiScreen screen = pendingInventory;
                pendingInventory = null;
                if (game.currentScreen == null) {
                    replaying = true;
                    try { game.displayGuiScreen(screen); } finally { replaying = false; }
                }
            }
        }
        if (game.currentScreen != null) return;
        EntityClientPlayerMP player = game.thePlayer;
        if (active(SPRINT_FAILURE)) player.setSprinting(false);
        if (active(HAND_TREMOR) && ticks % 3 == 0) player.rotationYaw += (float)Math.sin(ticks * 1.7) * .25f;
        if (active(PITCH_PULL)) player.rotationPitch = MathHelper.clamp_float(player.rotationPitch + (float)Math.sin(ticks * .025) * .3f, -85, 85);
        if (active(CAMERA_SPASM) && ticks % 35 == 0) {
            player.rotationYaw += player.getRNG().nextBoolean() ? 18 : -18;
            player.rotationPitch = MathHelper.clamp_float(player.rotationPitch + player.getRNG().nextInt(17) - 8, -85, 85);
        }
        if (active(SLOW_SWING) && ticks % 2 == 0 && player.swingProgressInt > 0) player.swingProgressInt--;
        if (active(PHANTOM_STEPS) && ticks % 35 == 0)
            game.theWorld.playSound(player.posX + Math.sin(ticks) * 4, player.posY, player.posZ + Math.cos(ticks) * 4,
                "step.stone", .6f, .85f, false);
        if (active(PHANTOM_BELLS) && ticks % 70 == 0)
            game.theWorld.playSound(player.posX - 4, player.posY, player.posZ + 3,
                ticks % 140 == 0 ? "creeper.primed" : "random.bow", .65f, .8f, false);
        if (active(ASH_VISION) && ticks % 5 == 0) {
            Vec3 look = player.getLookVec();
            for (int i = 0; i < 2; i++) game.theWorld.spawnParticle("smoke",
                player.posX + look.xCoord * 2 + player.getRNG().nextDouble() - .5,
                player.posY + player.getEyeHeight() + player.getRNG().nextDouble() - .5,
                player.posZ + look.zCoord * 2 + player.getRNG().nextDouble() - .5, 0, .01, 0);
        }
    }

    private void restoreMovement() {
        if (hookedPlayer != null && movement != null && hookedPlayer.movementInput == movement)
            hookedPlayer.movementInput = movement.original;
        movement = null;
        hookedPlayer = game.thePlayer;
    }

    @SubscribeEvent public void gui(GuiOpenEvent event) {
        if (replaying || !(event.gui instanceof net.minecraft.client.gui.inventory.GuiInventory)) return;
        int delay = inputDelay();
        if (active(INTERACTION_HESITATION)) delay = Math.max(delay, 8);
        if (delay == 0) return;
        event.setCanceled(true);
        if (pendingInventory == null) { pendingInventory = event.gui; guiDelay = delay; }
    }

    @SubscribeEvent public void preOverlay(RenderGameOverlayEvent.Pre event) {
        if (event.type == RenderGameOverlayEvent.ElementType.CROSSHAIRS && active(CROSSHAIR_DRIFT))
            event.setCanceled(true);
    }

    @SubscribeEvent public void overlay(RenderGameOverlayEvent.Post event) {
        if (event.type != RenderGameOverlayEvent.ElementType.ALL || game.thePlayer == null || game.gameSettings.hideGUI) return;
        int width = event.resolution.getScaledWidth(), height = event.resolution.getScaledHeight();
        if (active(DARK_VEIL)) {
            int alpha = (int)(55 + 45 * (Math.sin(ticks * .09) + 1) / 2);
            drawRect(0, 0, width / 5, height, alpha << 24);
            drawRect(width * 4 / 5, 0, width, height, alpha << 24);
        }
        if (active(BLACKOUT) && ticks % 60 < 18) drawRect(0, 0, width, height, 0xEB000000);
        if (active(CROSSHAIR_DRIFT) && game.currentScreen == null) {
            int x = width / 2 + (int)(Math.sin(ticks * .06) * 9);
            int y = height / 2 + (int)(Math.cos(ticks * .07) * 6);
            drawRect(x - 4, y, x + 5, y + 1, 0xFFFFFFFF);
            drawRect(x, y - 4, x + 1, y + 5, 0xFFFFFFFF);
        }
        if (!status.enabled) return;
        boolean zeroInPseudoNether = game.theWorld != null
            && game.theWorld.provider.dimensionId == EtherConfig.netherDimension
            && status.corruption == 0 && status.resistance == 0;
        boolean corruptionVisible = (status.entered && status.corruption > 0) || zeroInPseudoNether;
        if (!corruptionVisible && status.resistance == 0) return;
        int color = corruptionVisible ? status.corruption >= 95 ? 0xFF5555 : status.corruption >= 75 ? 0xFF9955
            : status.corruption >= 50 ? 0xFFFF55 : 0xEEEEEE : 0x88EEDD;
        String text = corruptionVisible
            ? StatCollector.translateToLocalFormatted("ether.cognition.hud.corruption", status.corruption)
            : StatCollector.translateToLocalFormatted("ether.cognition.hud.resistance", status.resistance, status.cap);
        if (flashTicks > 35) text = "\u00a7k" + StatCollector.translateToLocalFormatted("ether.cognition.hud.resistance", flashAmount, status.cap);
        int x = (width - game.fontRendererObj.getStringWidth(text)) / 2;
        int y = height - 72;
        game.fontRendererObj.drawStringWithShadow(text, x, y, color);
        int value = corruptionVisible ? status.corruption : status.resistance;
        int max = corruptionVisible ? 100 : Math.max(1, status.cap);
        drawRect(width / 2 - 50, y + 11, width / 2 + 50, y + 13, 0x99000000);
        drawRect(width / 2 - 50, y + 11, width / 2 - 50 + (int)(100L * value / max), y + 13, 0xFF000000 | color);
    }

    @SubscribeEvent public void render(TickEvent.RenderTickEvent event) {
        if (event.phase == TickEvent.Phase.END) { restoreDrops(); return; }
        restoreDrops();
        if (!active(FALSE_LOOT) || game.theWorld == null || game.thePlayer == null) return;
        Item[] illusion = {Items.diamond, Items.bone, Items.gold_ingot, Items.rotten_flesh, Items.nether_star};
        List drops = game.theWorld.getEntitiesWithinAABB(EntityItem.class, game.thePlayer.boundingBox.expand(12, 6, 12));
        for (Object value : drops) {
            if (renderedDrops.size() >= 32) break;
            EntityItem item = (EntityItem)value;
            ItemStack original = item.getEntityItem();
            if (original == null) continue;
            renderedDrops.put(item, original);
            item.setEntityItemStack(new ItemStack(illusion[Math.abs(item.getEntityId() % illusion.length)], original.stackSize));
        }
    }

    private void restoreDrops() {
        for (Map.Entry<EntityItem, ItemStack> entry : renderedDrops.entrySet())
            entry.getKey().setEntityItemStack(entry.getValue());
        renderedDrops.clear();
    }

    private final class DelayedMovement extends MovementInput {
        final MovementInput original;
        final Deque<Frame> queue = new ArrayDeque<Frame>();
        DelayedMovement(MovementInput original) { this.original = original; }
        @Override public void updatePlayerMoveState() {
            original.updatePlayerMoveState();
            Frame sample = new Frame(original);
            int delay = inputDelay();
            if (game.currentScreen != null) { queue.clear(); sample = new Frame(new MovementInput()); }
            else if (delay > 0) {
                queue.addLast(sample);
                sample = queue.size() > delay ? queue.removeFirst() : new Frame(new MovementInput());
                while (queue.size() > 20) queue.removeFirst();
            } else queue.clear();
            moveStrafe = active(REVERSED_STRAFE) ? -sample.strafe : sample.strafe;
            moveForward = active(BACKWARD_PULSE) ? -sample.forward : sample.forward;
            jump = sample.jump && !active(JUMP_LOCK) && !(active(JUMP_FAILURE) && ticks % 20 < 8);
            sneak = sample.sneak;
        }
    }

    private static final class Frame {
        final float strafe, forward;
        final boolean jump, sneak;
        Frame(MovementInput input) { strafe = input.moveStrafe; forward = input.moveForward; jump = input.jump; sneak = input.sneak; }
    }
}
