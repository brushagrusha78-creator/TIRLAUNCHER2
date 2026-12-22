
package com.tirlauncher.mojo;

import com.google.gson.Gson;

public class ManifestManager {

    private static final String MANIFEST_URL =
            "https://piston-meta.mojang.com/mc/game/version_manifest_v2.json";

    private final HttpClient httpClient;
    private final Gson gson;

    public ManifestManager() {
        httpClient = new HttpClient();
        gson = new Gson();
    }

    public VersionManifest downloadManifest() throws Exception {
        String json = httpClient.get(MANIFEST_URL);
        return gson.fromJson(json, VersionManifest.class);
    }
}
