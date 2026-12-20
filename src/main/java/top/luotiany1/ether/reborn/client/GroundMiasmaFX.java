package top.luotiany1.ether.reborn.client;

import net.minecraft.client.particle.EntityFX;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public final class GroundMiasmaFX extends EntityFX {
    private final double floorHeight;
    private final float phase;
    private final float size;
    private final double driftX;
    private final double driftZ;

    public GroundMiasmaFX(World world, double x, double y, double z) {
        super(world, x, y, z, 0, 0, 0);
        floorHeight = y;
        phase = rand.nextFloat() * (float)Math.PI * 2;
        size = 18 + rand.nextFloat() * 8;
        driftX = (rand.nextDouble() - 0.5) * 0.008;
        driftZ = (rand.nextDouble() - 0.5) * 0.008;
        particleMaxAge = 130 + rand.nextInt(100);
        particleGravity = 0;
        particleRed = particleGreen = particleBlue = 0.025f;
        particleAlpha = 0;
        particleScale = size;
        noClip = true;
        setParticleIcon(PseudoNetherMist.cloud);
    }

    @Override public void onUpdate() {
        prevPosX = posX;
        prevPosY = posY;
        prevPosZ = posZ;
        if (particleAge++ >= particleMaxAge) {
            setDead();
            return;
        }
        float life = (float)particleAge / particleMaxAge;
        particleAlpha = 0.62f * Math.min(1, particleAge / 25.0f) *
            Math.min(1, (particleMaxAge - particleAge) / 50.0f);
        particleScale = size * (0.85f + life * 0.4f + MathHelper.sin(particleAge * 0.04f + phase) * 0.06f);
        setPosition(posX + driftX + Math.sin(particleAge * 0.025 + phase) * 0.002,
            floorHeight + Math.sin(particleAge * 0.035 + phase) * 0.14,
            posZ + driftZ + Math.cos(particleAge * 0.025 + phase) * 0.002);
    }

    @Override public int getFXLayer() { return 1; }
    @Override public int getBrightnessForRender(float partialTick) { return 0x00F000F0; }
    @Override public float getBrightness(float partialTick) { return 1; }
}
