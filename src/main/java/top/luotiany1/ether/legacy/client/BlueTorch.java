package top.luotiany1.ether.legacy.client;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import top.luotiany1.ether.legacy.client.mod_olympian;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class BlueTorch
extends Block {
    protected BlueTorch(int i) {
        super(Material.circuits);
    }

    public AxisAlignedBB getCollisionBoundingBoxFromPool(World world, int i, int j, int k) {
        return null;
    }

    public boolean isOpaqueCube() {
        return false;
    }

    public boolean renderAsNormalBlock() {
        return false;
    }

    public int getRenderType() {
        return 2;
    }

    private boolean func_31032_h(World world, int i, int j, int k) {
        return world.getBlock(i, j, k).isNormalCube() || Legacy.getBlockId(world, i, j, k) == Legacy.id(Blocks.fence);
    }

    public boolean canPlaceBlockAt(World world, int i, int j, int k) {
        if (world.getBlock(i - 1, j, k).isNormalCube()) {
            return true;
        }
        if (world.getBlock(i + 1, j, k).isNormalCube()) {
            return true;
        }
        if (world.getBlock(i, j, k - 1).isNormalCube()) {
            return true;
        }
        if (world.getBlock(i, j, k + 1).isNormalCube()) {
            return true;
        }
        return this.func_31032_h(world, i, j - 1, k);
    }

    public void onBlockPlaced(World world, int i, int j, int k, int l) {
        int i1 = world.getBlockMetadata(i, j, k);
        if (l == 1 && this.func_31032_h(world, i, j - 1, k)) {
            i1 = 5;
        }
        if (l == 2 && world.getBlock(i, j, k + 1).isNormalCube()) {
            i1 = 4;
        }
        if (l == 3 && world.getBlock(i, j, k - 1).isNormalCube()) {
            i1 = 3;
        }
        if (l == 4 && world.getBlock(i + 1, j, k).isNormalCube()) {
            i1 = 2;
        }
        if (l == 5 && world.getBlock(i - 1, j, k).isNormalCube()) {
            i1 = 1;
        }
        world.setBlockMetadataWithNotify(i, j, k, i1, i1);
    }

    public void updateTick(World world, int i, int j, int k, Random random) {
        super.updateTick(world, i, j, k, random);
        if (world.getBlockMetadata(i, j, k) == 0) {
            this.onBlockAdded(world, i, j, k);
        }
    }

    public void onBlockAdded(World world, int i, int j, int k) {
        if (world.getBlock(i - 1, j, k).isNormalCube()) {
            world.setBlockMetadataWithNotify(i, j, k, 1, k);
        } else if (world.getBlock(i + 1, j, k).isNormalCube()) {
            world.setBlockMetadataWithNotify(i, j, k, 2, k);
        } else if (world.getBlock(i, j, k - 1).isNormalCube()) {
            world.setBlockMetadataWithNotify(i, j, k, 3, k);
        } else if (world.getBlock(i, j, k + 1).isNormalCube()) {
            world.setBlockMetadataWithNotify(i, j, k, 4, k);
        } else if (this.func_31032_h(world, i, j - 1, k)) {
            world.setBlockMetadataWithNotify(i, j, k, 5, k);
        }
        this.dropTorchIfCantStay(world, i, j, k);
    }

    public void onNeighborBlockChange(World world, int i, int j, int k, Block changedBlock) {
        int l = Legacy.id(changedBlock);
        if (this.dropTorchIfCantStay(world, i, j, k)) {
            int i1 = world.getBlockMetadata(i, j, k);
            boolean flag = false;
            if (!world.getBlock(i - 1, j, k).isNormalCube() && i1 == 1) {
                flag = true;
            }
            if (!world.getBlock(i + 1, j, k).isNormalCube() && i1 == 2) {
                flag = true;
            }
            if (!world.getBlock(i, j, k - 1).isNormalCube() && i1 == 3) {
                flag = true;
            }
            if (!world.getBlock(i, j, k + 1).isNormalCube() && i1 == 4) {
                flag = true;
            }
            if (!this.func_31032_h(world, i, j - 1, k) && i1 == 5) {
                flag = true;
            }
            if (flag) {
                this.dropBlockAsItem(world, i, j, k, world.getBlockMetadata(i, j, k), i1);
                Legacy.setBlock(world, i, j, k, 0);
            }
        }
    }

    private boolean dropTorchIfCantStay(World world, int i, int j, int k) {
        if (!this.canPlaceBlockAt(world, i, j, k)) {
            this.dropBlockAsItem(world, i, j, k, world.getBlockMetadata(i, j, k), k);
            Legacy.setBlock(world, i, j, k, 0);
            return false;
        }
        return true;
    }

    public MovingObjectPosition collisionRayTrace(World world, int i, int j, int k, Vec3 vec3d, Vec3 vec3d1) {
        int l = world.getBlockMetadata(i, j, k) & 7;
        float f = 0.15f;
        if (l == 1) {
            this.setBlockBounds(0.0f, 0.2f, 0.5f - f, f * 2.0f, 0.8f, 0.5f + f);
        } else if (l == 2) {
            this.setBlockBounds(1.0f - f * 2.0f, 0.2f, 0.5f - f, 1.0f, 0.8f, 0.5f + f);
        } else if (l == 3) {
            this.setBlockBounds(0.5f - f, 0.2f, 0.0f, 0.5f + f, 0.8f, f * 2.0f);
        } else if (l == 4) {
            this.setBlockBounds(0.5f - f, 0.2f, 1.0f - f * 2.0f, 0.5f + f, 0.8f, 1.0f);
        } else {
            float f1 = 0.1f;
            this.setBlockBounds(0.5f - f1, 0.0f, 0.5f - f1, 0.5f + f1, 0.6f, 0.5f + f1);
        }
        return super.collisionRayTrace(world, i, j, k, vec3d, vec3d1);
    }

    public void randomDisplayTick(World world, int i, int j, int k, Random random) {
        int l = world.getBlockMetadata(i, j, k);
        double d = (float)i + 0.5f;
        double d1 = (float)j + 0.85f;
        double d2 = (float)k + 0.5f;
        double d3 = 0.22f;
        double d4 = 0.27f;
        if (l == 1) {
            world.spawnParticle("snowshovel", d - d4, d1 + d3, d2, 0.0, 0.0, 0.0);
            world.spawnParticle("snowshovel", d - d4, d1 + d3, d2, 0.0, 0.0, 0.0);
        } else if (l == 2) {
            world.spawnParticle("snowshovel", d + d4, d1 + d3, d2, 0.0, 0.0, 0.0);
            world.spawnParticle("snowshovel", d + d4, d1 + d3, d2, 0.0, 0.0, 0.0);
        } else if (l == 3) {
            world.spawnParticle("snowshovel", d, d1 + d3, d2 - d4, 0.0, 0.0, 0.0);
            world.spawnParticle("snowshovel", d, d1 + d3, d2 - d4, 0.0, 0.0, 0.0);
        } else if (l == 4) {
            world.spawnParticle("snowshovel", d, d1 + d3, d2 + d4, 0.0, 0.0, 0.0);
            world.spawnParticle("snowshovel", d, d1 + d3, d2 + d4, 0.0, 0.0, 0.0);
        } else {
            world.spawnParticle("snowshovel", d, d1, d2, 0.0, 0.0, 0.0);
            world.spawnParticle("snowshovel", d, d1, d2, 0.0, 0.0, 0.0);
        }
    }

    public String getTextureFile() {
        return "/blocks.png";
    }

    public int legacyDropId(int i, Random random) {
        return Legacy.id(mod_olympian.BlueTorch);
    }

    public int quantityDropped(Random random) {
        return 1;
    }
    @Override public net.minecraft.item.Item getItemDropped(int meta, java.util.Random random, int fortune) {
        return net.minecraft.item.Item.getItemById(legacyDropId(meta, random));
    }
}
