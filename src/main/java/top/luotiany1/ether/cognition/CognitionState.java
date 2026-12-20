package top.luotiany1.ether.cognition;

import java.util.Random;
import net.minecraft.nbt.NBTTagCompound;

/** Server-owned progress. All clocks count ticks actually spent in the relevant dimension. */
public final class CognitionState {
    public int corruption, resistance, resistanceCap = 25;
    public boolean entered, witherLocked;
    public int exposureClock, recoveryClock, resistanceClock;
    public int curseTicks;
    public final int[] effects = new int[CognitionEffect.values().length];
    public final int[] slotEffect = new int[12], slotWait = new int[12];
    private int previousTier;

    public CognitionState() { java.util.Arrays.fill(slotEffect, -1); }

    public void increase(int amount) {
        int absorbed = Math.min(resistance, amount);
        resistance -= absorbed;
        corruption = (int)Math.min(100L, (long)corruption + amount - absorbed);
        if (corruption >= 100) witherLocked = true;
    }

    public void reduce(int amount) {
        corruption = Math.max(0, corruption - amount);
        if (corruption == 0) {
            recoveryClock = 0;
            java.util.Arrays.fill(effects, 0);
            java.util.Arrays.fill(slotEffect, -1);
            java.util.Arrays.fill(slotWait, 0);
        }
    }

    public void addResistance(int amount) {
        resistance += Math.min(resistanceCap - resistance, amount);
    }

    public void tickProgress(boolean pseudoNether, boolean heaven) {
        if (pseudoNether) {
            entered = true;
            if (++exposureClock >= CognitionConfig.exposureTicks) {
                exposureClock = 0;
                increase(1);
            }
        } else if (heaven) {
            if (corruption > 0) {
                if (++recoveryClock >= CognitionConfig.recoveryTicks) {
                    recoveryClock = 0;
                    reduce(1);
                }
            } else if (resistance < resistanceCap && ++resistanceClock >= CognitionConfig.resistanceTicks) {
                resistanceClock = 0;
                addResistance(1);
            }
        }
        if (corruption > 0) resistanceClock = 0;
    }

    public int tier() {
        return corruption >= 95 ? 4 : corruption >= 75 ? 3 : corruption >= 50 ? 2 : corruption >= 25 ? 1 : 0;
    }

    public int curseLevel() {
        return curseTicks < 1200 ? 1 : curseTicks < 6000 ? 2 : Math.min(7, 3 + (curseTicks - 6000) / 1200);
    }

    public int curseDamage() { return Math.min(40, 1 << (curseLevel() - 1)); }

    public boolean active(CognitionEffect effect) { return effects[effect.ordinal()] > 0; }
    public void clearEffects() {
        java.util.Arrays.fill(effects, 0);
        java.util.Arrays.fill(slotEffect, -1);
        java.util.Arrays.fill(slotWait, 0);
    }

    public long tickEffects(Random random) {
        if (witherLocked) { clearEffects(); return 0; }
        int tier = tier();
        for (int i = 0; i < effects.length; i++) if (effects[i] > 0) effects[i]--;
        long started = 0;
        for (int slot = 0; slot < 12; slot++) {
            int pool = slot / 3 + 1;
            int effect = slotEffect[slot];
            if (pool > tier) {
                if (effect >= 0) effects[effect] = 0;
                slotEffect[slot] = -1;
                slotWait[slot] = 0;
                continue;
            }
            boolean current = pool == tier;
            if (effect >= 0 && effects[effect] > 0) {
                if (tier > previousTier && !current)
                    effects[effect] = Math.min(effects[effect], duration(random, false));
                continue;
            }
            slotEffect[slot] = -1;
            if (slotWait[slot] == 0) {
                slotWait[slot] = interval(random, current);
                continue;
            }
            if (tier > previousTier && !current)
                slotWait[slot] = Math.min(slotWait[slot], interval(random, false));
            if (--slotWait[slot] > 0) continue;
            java.util.List<CognitionEffect> candidates = new java.util.ArrayList<CognitionEffect>();
            int threshold = new int[]{25, 50, 75, 95}[pool - 1];
            for (CognitionEffect candidate : CognitionEffect.values())
                if (candidate.threshold == threshold && !active(candidate) && !conflicts(candidate)) candidates.add(candidate);
            if (candidates.isEmpty()) { slotWait[slot] = 20; continue; }
            CognitionEffect selected = candidates.get(random.nextInt(candidates.size()));
            effects[selected.ordinal()] = duration(random, current);
            slotEffect[slot] = selected.ordinal();
            started |= selected.bit();
        }
        previousTier = tier;
        return started;
    }

    private boolean conflicts(CognitionEffect effect) {
        if (effect == CognitionEffect.NAUSEA) return active(CognitionEffect.VERTIGO);
        if (effect == CognitionEffect.VERTIGO) return active(CognitionEffect.NAUSEA);
        if (effect == CognitionEffect.SLOWNESS) return active(CognitionEffect.SEVERE_SLOWNESS);
        if (effect == CognitionEffect.SEVERE_SLOWNESS) return active(CognitionEffect.SLOWNESS);
        if (effect == CognitionEffect.MINING_FATIGUE) return active(CognitionEffect.SEVERE_FATIGUE);
        if (effect == CognitionEffect.SEVERE_FATIGUE) return active(CognitionEffect.MINING_FATIGUE);
        if (effect == CognitionEffect.WEAKNESS) return active(CognitionEffect.SEVERE_WEAKNESS);
        if (effect == CognitionEffect.SEVERE_WEAKNESS) return active(CognitionEffect.WEAKNESS);
        if (effect == CognitionEffect.INPUT_LAG) return active(CognitionEffect.INPUT_STALL);
        if (effect == CognitionEffect.INPUT_STALL) return active(CognitionEffect.INPUT_LAG);
        return false;
    }

    private static int interval(Random random, boolean current) {
        int min = current ? CognitionConfig.currentMin : CognitionConfig.lowerMin;
        int max = current ? CognitionConfig.currentMax : CognitionConfig.lowerMax;
        return min + random.nextInt(max - min + 1);
    }

    private static int duration(Random random, boolean current) {
        int min = current ? CognitionConfig.currentDurationMin : CognitionConfig.lowerDurationMin;
        int max = current ? CognitionConfig.currentDurationMax : CognitionConfig.lowerDurationMax;
        return min + random.nextInt(max - min + 1);
    }
    public long mask() {
        long mask = 0;
        for (CognitionEffect effect : CognitionEffect.values()) if (active(effect)) mask |= effect.bit();
        return mask;
    }

    public void sleep(Random random) {
        if (corruption > 15) corruption = Math.max(15, corruption - 1 - random.nextInt(5));
    }

    /** Returns 1 for inversion, 2 for a cap upgrade, 0 for no change. */
    public int drinkInHeaven(Random random) {
        if (resistance > 0 && random.nextDouble() < CognitionConfig.inversionChance) {
            int oldResistance = resistance;
            resistance = 0;
            resistanceCap = 25;
            increase(oldResistance);
            return 1;
        }
        if (random.nextDouble() < CognitionConfig.capChance && resistanceCap < Integer.MAX_VALUE) {
            resistanceCap++;
            return 2;
        }
        return 0;
    }

    public void evilDeath() {
        corruption = 25;
        resistance = 0;
        entered = true;
        witherLocked = false;
        curseTicks = 0;
        exposureClock = recoveryClock = resistanceClock = 0;
        java.util.Arrays.fill(effects, 0);
        java.util.Arrays.fill(slotEffect, -1);
        java.util.Arrays.fill(slotWait, 0);
    }

    public NBTTagCompound write() {
        NBTTagCompound tag = new NBTTagCompound();
        tag.setInteger("version", 1);
        tag.setInteger("corruption", corruption);
        tag.setInteger("resistance", resistance);
        tag.setInteger("cap", resistanceCap);
        tag.setBoolean("entered", entered);
        tag.setBoolean("witherLocked", witherLocked);
        tag.setInteger("curseTicks", curseTicks);
        tag.setInteger("exposure", exposureClock);
        tag.setInteger("recovery", recoveryClock);
        tag.setInteger("resistanceClock", resistanceClock);
        tag.setIntArray("effects", effects);
        tag.setIntArray("slots", slotEffect);
        tag.setIntArray("wait", slotWait);
        tag.setInteger("previousTier", previousTier);
        return tag;
    }

    public static CognitionState read(NBTTagCompound tag) {
        CognitionState state = new CognitionState();
        state.corruption = Math.max(0, Math.min(100, tag.getInteger("corruption")));
        state.resistanceCap = Math.max(25, tag.getInteger("cap"));
        state.resistance = Math.max(0, Math.min(state.resistanceCap, tag.getInteger("resistance")));
        state.entered = tag.getBoolean("entered");
        state.witherLocked = tag.getBoolean("witherLocked");
        state.curseTicks = Math.max(0, Math.min(10800, tag.getInteger("curseTicks")));
        state.exposureClock = Math.max(0, tag.getInteger("exposure"));
        state.recoveryClock = Math.max(0, tag.getInteger("recovery"));
        state.resistanceClock = Math.max(0, tag.getInteger("resistanceClock"));
        int[] effects = tag.getIntArray("effects");
        int[] slots = tag.getIntArray("slots"), waits = tag.getIntArray("wait");
        for (int i = 0; i < Math.min(slots.length, 12); i++) {
            int effect = slots[i];
            if (effect < 0 || effect >= effects.length || effect >= state.effects.length) continue;
            if (CognitionEffect.values()[effect].threshold != new int[]{25, 50, 75, 95}[i / 3]) continue;
            state.slotEffect[i] = effect;
            state.effects[effect] = Math.max(0, Math.min(1728000, effects[effect]));
        }
        for (int i = 0; i < Math.min(waits.length, 12); i++) state.slotWait[i] = Math.max(0, Math.min(1728000, waits[i]));
        state.previousTier = state.tier();
        return state;
    }
}
