package com.tirlauncher.mojo;

public class FabricManager {

    public boolean isFabricSupported(String minecraftVersion) {
        if (minecraftVersion == null) {
            return false;
        }

        return !minecraftVersion.equals("1.8.9");
    }

    public String getLoaderName() {
        return "Fabric";
    }
}
