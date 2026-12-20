package top.luotiany1.ether.compat;

import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public final class Legacy {
    private Legacy() {}
    public static int id(Block block) { return Block.getIdFromBlock(block); }
    public static Block block(int id) { return Block.getBlockById(id); }
    public static int itemId(Item item) { return Item.getIdFromItem(item); }
    public static int itemId(ItemStack stack) { return stack == null ? 0 : itemId(stack.getItem()); }
    public static int getBlockId(IBlockAccess world, int x, int y, int z) {
        return id(world.getBlock(x, y, z));
    }
    public static boolean setBlock(World world, int x, int y, int z, int block) {
        return world.setBlock(x, y, z, block(block));
    }
    public static boolean setBlock(World world, int x, int y, int z, int block, int meta, int flags) {
        return world.setBlock(x, y, z, block(block), meta, flags);
    }
    public static void setBlockAndMetadata(World world, int x, int y, int z, int block, int meta) {
        world.setBlock(x, y, z, block(block), meta, 3);
    }
    public static EntityItem dropItem(Entity entity, int item, int count) {
        return entity.dropItem(Item.getItemById(item), count);
    }
    public static EntityItem dropItemWithOffset(Entity entity, int item, int count, float offset) {
        return entity.dropItemWithOffset(Item.getItemById(item), count, offset);
    }
    public static ItemStack stack(Item item) { return new ItemStack(item); }
    public static ItemStack stack(Item item, int count) { return new ItemStack(item, count); }
    public static ItemStack stack(Item item, int count, int meta) { return new ItemStack(item, count, meta); }
    public static ItemStack stack(Block item) { return new ItemStack(item); }
    public static ItemStack stack(Block item, int count) { return new ItemStack(item, count); }
    public static ItemStack stack(Block item, int count, int meta) { return new ItemStack(item, count, meta); }
    public static ItemStack stack(int item, int count, int meta) { return new ItemStack(Item.getItemById(item), count, meta); }
    public static void registerContent(Class<?> holder) {
        try {
            java.util.Set<Object> seen = java.util.Collections.newSetFromMap(new java.util.IdentityHashMap<Object, Boolean>());
            for (java.lang.reflect.Field field : holder.getDeclaredFields()) {
                if (!java.lang.reflect.Modifier.isStatic(field.getModifiers())) continue;
                field.setAccessible(true);
                Object value = field.get(null);
                if (value == null || !seen.add(value)) continue;
                if (value instanceof Block) {
                    ((Block)value).setUnlocalizedName("etherlegacy." + field.getName().toLowerCase(java.util.Locale.ROOT));
                    cpw.mods.fml.common.registry.GameRegistry.registerBlock((Block)value, "legacy_" + field.getName().toLowerCase(java.util.Locale.ROOT));
                } else if (value instanceof Item) {
                    ((Item)value).setUnlocalizedName("etherlegacy." + field.getName().toLowerCase(java.util.Locale.ROOT));
                    cpw.mods.fml.common.registry.GameRegistry.registerItem((Item)value, "legacy_" + field.getName().toLowerCase(java.util.Locale.ROOT));
                }
            }
        } catch (ReflectiveOperationException error) {
            throw new IllegalStateException("Cannot register legacy content", error);
        }
    }
    private static int entityId;
    public static void registerEntity(Class<? extends Entity> type, String name, int primary, int secondary, Object owner) {
        int global = cpw.mods.fml.common.registry.EntityRegistry.findGlobalUniqueEntityId();
        cpw.mods.fml.common.registry.EntityRegistry.registerGlobalEntityID(type, name, global, primary, secondary);
        cpw.mods.fml.common.registry.EntityRegistry.registerModEntity(type, name, entityId++, owner, 128, 3, true);
    }
}
