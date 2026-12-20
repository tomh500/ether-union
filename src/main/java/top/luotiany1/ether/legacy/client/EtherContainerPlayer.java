package top.luotiany1.ether.legacy.client;


import top.luotiany1.ether.compat.Legacy;
import top.luotiany1.ether.compat.LegacyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.InventoryCraftResult;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.SlotCrafting;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.CraftingManager;

public class EtherContainerPlayer
extends Container {
    public InventoryCrafting craftMatrix = new InventoryCrafting((Container)this, 2, 2);
    public IInventory craftResult = new InventoryCraftResult();
    public boolean isLocalWorld = false;
    private final EntityPlayer thePlayer;

    public EtherContainerPlayer(InventoryPlayer par1InventoryPlayer, boolean par2, EntityPlayer par3EntityPlayer) {
        int var5;
        int var4;
        this.isLocalWorld = par2;
        this.thePlayer = par3EntityPlayer;
        this.addSlotToContainer((Slot)new SlotCrafting(par1InventoryPlayer.player, (IInventory)this.craftMatrix, this.craftResult, 0, 144, 36));
        for (var4 = 0; var4 < 2; ++var4) {
            for (var5 = 0; var5 < 2; ++var5) {
                this.addSlotToContainer(new Slot((IInventory)this.craftMatrix, var5 + var4 * 2, 88 + var5 * 18, 26 + var4 * 18));
            }
        }
        for (int j = 0; j < 4; ++j) {
            int j1 = j;
            this.addSlotToContainer(new Slot((IInventory)par1InventoryPlayer, par1InventoryPlayer.getSizeInventory() - 3 - j, 8, 8 + j * 18));
        }
        this.addSlotToContainer(new Slot((IInventory)par1InventoryPlayer, par1InventoryPlayer.getSizeInventory() - 2, 26, 8));
        this.addSlotToContainer(new Slot((IInventory)par1InventoryPlayer, par1InventoryPlayer.getSizeInventory() - 1, 26, 26));
        for (var4 = 0; var4 < 4; ++var4) {
            this.addSlotToContainer(new Slot((IInventory)par1InventoryPlayer, par1InventoryPlayer.getSizeInventory() - 1 - var4, 8, 8 + var4 * 18));
        }
        for (var4 = 0; var4 < 3; ++var4) {
            for (var5 = 0; var5 < 9; ++var5) {
                this.addSlotToContainer(new Slot((IInventory)par1InventoryPlayer, var5 + (var4 + 1) * 9, 8 + var5 * 18, 84 + var4 * 18));
            }
        }
        for (var4 = 0; var4 < 9; ++var4) {
            this.addSlotToContainer(new Slot((IInventory)par1InventoryPlayer, var4, 8 + var4 * 18, 142));
        }
        this.onCraftMatrixChanged((IInventory)this.craftMatrix);
    }

    public void onCraftMatrixChanged(IInventory par1IInventory) {
        this.craftResult.setInventorySlotContents(0, CraftingManager.getInstance().findMatchingRecipe(this.craftMatrix, this.thePlayer.worldObj));
    }

    public boolean canInteractWith(EntityPlayer par1EntityPlayer) {
        return true;
    }

    public ItemStack transferStackInSlot(EntityPlayer par1EntityPlayer, int par2) {
        ItemStack var3 = null;
        Slot var4 = (Slot)this.inventorySlots.get(par2);
        if (var4 != null && var4.getHasStack()) {
            int var6;
            ItemStack var5 = var4.getStack();
            var3 = var5.copy();
            if (par2 == 0) {
                if (!this.mergeItemStack(var5, 9, 45, true)) {
                    return null;
                }
                var4.onSlotChange(var5, var3);
            } else if (par2 >= 1 && par2 < 5 ? !this.mergeItemStack(var5, 9, 45, false) : (par2 >= 5 && par2 < 9 ? !this.mergeItemStack(var5, 9, 45, false) : (var3.getItem() instanceof ItemArmor && !((Slot)this.inventorySlots.get(5 + ((ItemArmor)var3.getItem()).armorType)).getHasStack() ? !this.mergeItemStack(var5, var6 = 5 + ((ItemArmor)var3.getItem()).armorType, var6 + 1, false) : (par2 >= 9 && par2 < 36 ? !this.mergeItemStack(var5, 36, 45, false) : (par2 >= 36 && par2 < 45 ? !this.mergeItemStack(var5, 9, 36, false) : !this.mergeItemStack(var5, 9, 45, false)))))) {
                return null;
            }
            if (var5.stackSize == 0) {
                var4.putStack((ItemStack)null);
            } else {
                var4.onSlotChanged();
            }
            if (var5.stackSize == var3.stackSize) {
                return null;
            }
            var4.onPickupFromSlot(par1EntityPlayer, var5);
        }
        return var3;
    }
}

