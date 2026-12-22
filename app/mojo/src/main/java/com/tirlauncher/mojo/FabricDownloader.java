package com.tirlauncher.mojo;

public class FabricDownloader {

    private static final String API_URL =
            "https://meta.fabricmc.net/v2";

    public String getLoaderVersionsUrl(String minecraftVersion) {
        return API_URL + "/versions/loader/" + minecraftVersion;
    }

    public String getInstallerVersionsUrl() {
        return API_URL + "/versions/installer";
    }

    public String getLoaderName() {
        return "Fabric";
    }
}
