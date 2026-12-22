package com.tirlauncher.mojo;

public class GameProfile {

    private String minecraftVersion;
    private String loader;

    public GameProfile(String minecraftVersion, String loader) {
        this.minecraftVersion = minecraftVersion;
        this.loader = loader;
    }

    public String getMinecraftVersion() {
        return minecraftVersion;
    }

    public String getLoader() {
        return loader;
    }

    public void setMinecraftVersion(String version) {
        this.minecraftVersion = version;
    }

    public void setLoader(String loader) {
        this.loader = loader;
    }
}
