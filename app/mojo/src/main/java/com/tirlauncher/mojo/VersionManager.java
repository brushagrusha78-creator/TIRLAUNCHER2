package com.tirlauncher.mojo;

import java.util.ArrayList;
import java.util.List;

public class VersionManager {

    public List<MinecraftVersion> getVersions() {
        List<MinecraftVersion> versions = new ArrayList<>();

        versions.add(new MinecraftVersion("1.8.9", "release"));
        versions.add(new MinecraftVersion("1.12.2", "release"));
        versions.add(new MinecraftVersion("1.16.5", "release"));
        versions.add(new MinecraftVersion("1.18.2", "release"));
        versions.add(new MinecraftVersion("1.20.1", "release"));
        versions.add(new MinecraftVersion("1.21.4", "release"));

        return versions;
    }

    public MinecraftVersion getLatestVersion() {
        List<MinecraftVersion> versions = getVersions();
        return versions.get(versions.size() - 1);
    }
}
