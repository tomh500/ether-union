package top.luotiany1.ether.legacy.entity;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import top.luotiany1.ether.legacy.client.mod_olympian;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public abstract class EntityEtherAnimal
extends EntityAnimal {
    public EntityEtherAnimal(World world) {
        super(world);
    }

    protected void entityInit() {
        super.entityInit();
    }

    public float getBlockPathWeight(int i, int j, int k) {
        if (Legacy.getBlockId(this.worldObj, i, j - 1, k) == Legacy.id(mod_olympian.OlympianGrass)) {
            return 10.0f;
        }
        return this.worldObj.getLightBrightness(i, j, k) - 0.5f;
    }

    public boolean getCanSpawnHere() {
        int i = MathHelper.floor_double((double)this.posX);
        int j = MathHelper.floor_double((double)this.boundingBox.minY);
        int k = MathHelper.floor_double((double)this.posZ);
        return this.worldObj.checkBlockCollision(this.boundingBox) && this.worldObj.getCollidingBoundingBoxes((Entity)this, this.boundingBox).size() == 0 && !this.worldObj.isAnyLiquid(this.boundingBox) && Legacy.getBlockId(this.worldObj, i, j - 1, k) == Legacy.id(mod_olympian.OlympianGrass) && this.worldObj.getFullBlockLightValue(i, j, k) > 8 && this.getBlockPathWeight(i, j, k) >= 0.0f;
    }

    protected EntityAnimal func_40145_a(EntityAnimal entityanimal) {
        return null;
    }
}

