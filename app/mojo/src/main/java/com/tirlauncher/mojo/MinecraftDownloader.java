package com.tirlauncher.mojo;

public class MinecraftDownloader {

    public String getManifestUrl() {
        return "https://piston-meta.mojang.com/mc/game/version_manifest_v2.json";
    }

    public String getDownloadFolder() {
        return "versions";
    }

    public boolean isReady() {
        return true;
    }
}
