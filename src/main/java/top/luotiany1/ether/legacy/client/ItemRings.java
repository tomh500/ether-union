package top.luotiany1.ether.legacy.client;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import top.luotiany1.ether.legacy.client.mod_olympian;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.Item.ToolMaterial;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class ItemRings
extends Item {
    private int weaponDamage;
    private final ToolMaterial toolMaterial;

    public ItemRings(int par1, ToolMaterial par2EnumToolMaterial) {
        super();
        this.toolMaterial = par2EnumToolMaterial;
        this.maxStackSize = 1;
        this.setMaxDurability(par2EnumToolMaterial.getMaxUses());
        this.setCreativeTab(CreativeTabs.tabCombat);
    }

    public void addInformation(ItemStack itemstack, EntityPlayer entityplayer, List list, boolean par4) {
        int var1;
        int var0;
        if (Legacy.itemId(itemstack) == Legacy.itemId(mod_olympian.RingOfFire)) {
            var0 = itemstack.getMetadata();
            var1 = 700 - var0;
            list.add("\u00a78 Damage + 1");
            list.add("\u00a78 Speed + 1");
        }
        if (Legacy.itemId(itemstack) == Legacy.itemId(mod_olympian.RingOfRuin)) {
            var0 = itemstack.getMetadata();
            var1 = 700 - var0;
            list.add("\u00a78 Damage + 1");
            list.add("\u00a78 Strength + 1");
        }
    }

    @SideOnly(value=Side.CLIENT)
    public boolean hasEffect(ItemStack par1ItemStack) {
        return true;
    }

    public EnumRarity getRarity(ItemStack par1ItemStack) {
        return par1ItemStack.getMetadata() == 0 ? EnumRarity.rare : EnumRarity.rare;
    }

    public int getItemEnchantability() {
        return this.toolMaterial.getEnchantability();
    }

    public float getStrVsBlock(ItemStack par1ItemStack, Block par2Block) {
        if (Legacy.id(par2Block) == Legacy.id(Blocks.web)) {
            return 15.0f;
        }
        Material var3 = par2Block.getMaterial();
        return var3 != Material.plants && var3 != Material.vine && var3 != Material.coral && var3 != Material.leaves && var3 != Material.gourd ? 1.0f : 1.5f;
    }

    @SideOnly(value=Side.CLIENT)
    public boolean isFull3D() {
        return true;
    }

    public String getTextureFile() {
        return "/items.png";
    }

    public boolean canItemHarvestBlock(Block par1Block) {
        return Legacy.id(par1Block) == Legacy.id(Blocks.web);
    }

    public String getToolMaterialName() {
        return this.toolMaterial.toString();
    }

    public boolean getIsRepairable(ItemStack par1ItemStack, ItemStack par2ItemStack) {
        return this.toolMaterial.getBaseItemForRepair() == par2ItemStack.getItem() ? true : super.getIsRepairable(par1ItemStack, par2ItemStack);
    }
}

