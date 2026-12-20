package top.luotiany1.ether.reborn.client;

import top.luotiany1.ether.reborn.client.Inventory;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.minecraftforge.common.IExtendedEntityProperties;

public class ExtendedPlayer
implements IExtendedEntityProperties {
    public static final String EXT_PROP_NAME = "EtherUnionPlayer";
    public EntityPlayer player;
    private int currentMana;
    private int maxMana;
    public final Inventory inventory = new Inventory();
    public boolean wingFlight;
    public boolean previousFlight;

    public ExtendedPlayer(EntityPlayer player) {
        this.player = player;
        this.maxMana = 50;
        this.currentMana = 50;
    }

    public static final void register(EntityPlayer player) {
        player.registerExtendedProperties(EXT_PROP_NAME, (IExtendedEntityProperties)new ExtendedPlayer(player));
    }

    public static final ExtendedPlayer get(EntityPlayer player) {
        ExtendedPlayer properties = (ExtendedPlayer)player.getExtendedProperties(EXT_PROP_NAME);
        if (properties == null) {
            register(player);
            properties = (ExtendedPlayer)player.getExtendedProperties(EXT_PROP_NAME);
        }
        return properties;
    }

    public void saveNBTData(NBTTagCompound compound) {
        NBTTagCompound properties = new NBTTagCompound();
        properties.setInteger("CurrentMana", this.currentMana);
        properties.setInteger("MaxMana", this.maxMana);
        compound.setTag(EXT_PROP_NAME, (NBTBase)properties);
        this.inventory.writeToNBT(properties);
    }

    public void loadNBTData(NBTTagCompound compound) {
        if (!compound.hasKey(EXT_PROP_NAME, 10)) return;
        NBTTagCompound properties = compound.getCompoundTag(EXT_PROP_NAME);
        this.maxMana = Math.max(1, properties.getInteger("MaxMana"));
        this.currentMana = Math.max(0, Math.min(this.maxMana, properties.getInteger("CurrentMana")));
        this.inventory.readFromNBT(properties);
    }

    public void init(Entity entity, World world) {
    }

    public boolean consumeMana(int amount) {
        if (amount < 0 || amount > this.currentMana) return false;
        this.currentMana -= amount;
        return true;
    }

    public void replenishMana() {
        this.currentMana = this.maxMana;
    }
}

