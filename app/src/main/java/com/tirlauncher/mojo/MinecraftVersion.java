package com.tirlauncher.mojo;

public class MinecraftVersion {

    private final String id;
    private final String type;

    public MinecraftVersion(String id, String type) {
        this.id = id;
        this.type = type;
    }

    public String getId() {
        return id;
    }

    public String getType() {
        return type;
    }

    public boolean supportsFabric() {
        return !id.equals("1.8.9");
    }
}
