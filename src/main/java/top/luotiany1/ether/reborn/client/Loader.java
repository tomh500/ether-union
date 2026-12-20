package top.luotiany1.ether.reborn.client;

public class Loader {
    public final String MODNAME;
    public final String MODID;
    public final String VERSION;
    public final String CHANNEL;
    public static Loader instance;

    public Loader(String modName, String modID, String version, String channel) {
        this.MODNAME = modName;
        this.MODID = modID;
        this.VERSION = version;
        this.CHANNEL = channel;
        instance = this;
    }
}

