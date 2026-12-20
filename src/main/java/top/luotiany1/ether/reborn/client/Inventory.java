package top.luotiany1.ether.reborn.client;

import top.luotiany1.ether.reborn.common.items.ItemWings;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;

public class Inventory
implements IInventory {
    private final String name = "Custom Inventory";
    private final String tagName = "CustomInvTag";
    public static final int INV_SIZE = 2;
    private ItemStack[] inventory = new ItemStack[2];

    public int getSizeInventory() {
        return this.inventory.length;
    }

    public ItemStack getStackInSlot(int slot) {
        return this.inventory[slot];
    }

    public ItemStack decrStackSize(int slot, int amount) {
        ItemStack stack = this.getStackInSlot(slot);
        if (stack != null) {
            if (stack.stackSize > amount) {
                stack = stack.splitStack(amount);
                if (this.inventory[slot].stackSize == 0) {
                    this.setInventorySlotContents(slot, null);
                }
            } else {
                this.setInventorySlotContents(slot, null);
            }
            this.markDirty();
        }
        return stack;
    }

    public ItemStack getStackInSlotOnClosing(int slot) {
        ItemStack stack = this.getStackInSlot(slot);
        if (stack != null) {
            this.setInventorySlotContents(slot, null);
        }
        return stack;
    }

    public void setInventorySlotContents(int slot, ItemStack itemstack) {
        this.inventory[slot] = itemstack;
        if (itemstack != null && itemstack.stackSize > this.getInventoryStackLimit()) {
            itemstack.stackSize = this.getInventoryStackLimit();
        }
        this.markDirty();
    }

    public String getInventoryName() {
        return "Custom Inventory";
    }

    public boolean isCustomInventoryName() {
        return "Custom Inventory".length() > 0;
    }

    public int getInventoryStackLimit() {
        return 1;
    }

    public void markDirty() {
        for (int i = 0; i < this.getSizeInventory(); ++i) {
            if (this.getStackInSlot(i) == null || this.getStackInSlot((int)i).stackSize != 0) continue;
            this.setInventorySlotContents(i, null);
        }
    }

    public boolean isUseableByPlayer(EntityPlayer entityplayer) {
        return true;
    }

    public void openChest() {
    }

    public void closeChest() {
    }

    public boolean isItemValidForSlot(int slot, ItemStack itemstack) {
        return top.luotiany1.ether.Wings.isWing(itemstack);
    }

    public void writeToNBT(NBTTagCompound compound) {
        NBTTagList items = new NBTTagList();
        for (int i = 0; i < this.getSizeInventory(); ++i) {
            if (this.getStackInSlot(i) == null) continue;
            NBTTagCompound item = new NBTTagCompound();
            item.setByte("Slot", (byte)i);
            this.getStackInSlot(i).writeToNBT(item);
            items.appendTag((NBTBase)item);
        }
        compound.setTag("CustomInvTag", (NBTBase)items);
    }

    public void readFromNBT(NBTTagCompound compound) {
        java.util.Arrays.fill(this.inventory, null);
        NBTTagList items = compound.getTagList("CustomInvTag", 10);
        for (int i = 0; i < items.tagCount(); ++i) {
            NBTTagCompound item = items.getCompoundTagAt(i);
            byte slot = item.getByte("Slot");
            if (slot < 0 || slot >= this.getSizeInventory()) continue;
            this.inventory[slot] = ItemStack.loadItemStackFromNBT((NBTTagCompound)item);
        }
    }
}

