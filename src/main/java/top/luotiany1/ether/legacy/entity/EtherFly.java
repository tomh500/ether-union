package top.luotiany1.ether.legacy.entity;

import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;

public class EtherFly extends EntityMob {
    public int jump;
    public boolean stationary;
    private boolean jumpHeld;
    private int inputAge;

    public EtherFly(World world) { super(world); }

    public void setRiderJump(boolean pressed) {
        jumpHeld = pressed;
        inputAge = 0;
    }

    @Override public void onLivingUpdate() {
        if (++inputAge > 40) jumpHeld = false;
        super.onLivingUpdate();
        if (riddenByEntity instanceof EntityPlayer) {
            EntityPlayer rider = (EntityPlayer)riddenByEntity;
            rotationYaw = rider.rotationYaw;
            renderYawOffset = rotationYaw;
            moveStrafing = rider.moveStrafing * 0.5f;
            moveForward = rider.moveForward;
            fallDistance = 0;
            rider.fallDistance = 0;
        }
    }

    protected boolean isMovementCeased() { return stationary; }

    @Override public void moveEntity(double x, double y, double z) {
        if (riddenByEntity instanceof EntityPlayer) {
            stationary = true;
            if (jumpHeld && posY < 150) {
                motionY = Math.min(0.32, motionY + 0.1);
                y = motionY;
            } else if (y < 0) {
                motionY = y * 0.35;
                y = motionY;
            }
            fallDistance = 0;
            riddenByEntity.fallDistance = 0;
        }
        super.moveEntity(x, y, z);
    }
}
