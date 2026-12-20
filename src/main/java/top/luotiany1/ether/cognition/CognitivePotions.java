package top.luotiany1.ether.cognition;

import java.util.*;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.*;
import net.minecraft.potion.*;

/** Only remove a potion while its instance, strength and lifetime still belong to us. */
public final class CognitivePotions {
    private static final Map<EntityPlayer, Map<Integer, Lease>> leases = new WeakHashMap<EntityPlayer, Map<Integer, Lease>>();

    private static final class Lease {
        final PotionEffect effect;
        final int amplifier, duration, started;
        Lease(EntityPlayer player, PotionEffect effect) {
            this.effect = effect;
            amplifier = effect.getAmplifier();
            duration = effect.getDuration();
            started = player.ticksExisted;
        }
        int remaining(EntityPlayer player) { return Math.max(0, duration - (player.ticksExisted - started)); }
        boolean owns(EntityPlayer player) {
            PotionEffect current = player.getActivePotionEffect(Potion.potionTypes[effect.getPotionID()]);
            return current == effect && current.getAmplifier() == amplifier && current.getDuration() <= remaining(player) + 2;
        }
    }

    public static void apply(EntityPlayer player, Potion potion, int duration, int amplifier) {
        // Existing effects take precedence, including effects stronger than this episode.
        if (player.isPotionActive(potion)) return;
        PotionEffect effect = new PotionEffect(potion.id, duration, amplifier);
        player.addPotionEffect(effect);
        if (player.getActivePotionEffect(potion) != effect) return;
        Map<Integer, Lease> owned = leases.get(player);
        if (owned == null) { owned = new HashMap<Integer, Lease>(); leases.put(player, owned); }
        owned.put(potion.id, new Lease(player, effect));
    }

    public static void release(EntityPlayer player, int potion) {
        Map<Integer, Lease> owned = leases.get(player);
        if (owned == null) return;
        Lease lease = owned.remove(potion);
        if (lease != null && lease.owns(player)) player.removePotionEffect(potion);
        if (owned.isEmpty()) leases.remove(player);
    }

    public static void releaseAll(EntityPlayer player) {
        Map<Integer, Lease> owned = leases.get(player);
        if (owned == null) return;
        for (Integer id : new ArrayList<Integer>(owned.keySet())) release(player, id);
    }

    public static NBTTagList write(EntityPlayer player) {
        NBTTagList result = new NBTTagList();
        Map<Integer, Lease> owned = leases.get(player);
        if (owned != null) for (Lease lease : owned.values()) {
            if (!lease.owns(player)) continue;
            NBTTagCompound tag = new NBTTagCompound();
            tag.setInteger("id", lease.effect.getPotionID());
            tag.setInteger("amplifier", lease.amplifier);
            tag.setInteger("duration", lease.effect.getDuration());
            result.appendTag(tag);
        }
        return result;
    }

    public static void restore(EntityPlayer player, NBTTagList saved) {
        Map<Integer, Lease> owned = new HashMap<Integer, Lease>();
        for (int i = 0; i < saved.tagCount(); i++) {
            NBTTagCompound tag = saved.getCompoundTagAt(i);
            int id = tag.getInteger("id"), duration = tag.getInteger("duration");
            if (id < 0 || id >= Potion.potionTypes.length || Potion.potionTypes[id] == null) continue;
            PotionEffect current = player.getActivePotionEffect(Potion.potionTypes[id]);
            if (current != null && current.getAmplifier() == tag.getInteger("amplifier")
                && current.getDuration() <= duration && current.getDuration() >= duration - 40)
                owned.put(id, new Lease(player, current));
        }
        if (owned.isEmpty()) leases.remove(player); else leases.put(player, owned);
    }

    public static void forget(EntityPlayer player) { leases.remove(player); }
}
