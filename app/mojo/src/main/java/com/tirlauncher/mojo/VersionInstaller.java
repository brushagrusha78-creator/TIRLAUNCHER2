
package com.tirlauncher.mojo;

public class VersionInstaller {

    private final ManifestManager manifestManager;

    public VersionInstaller() {
        manifestManager = new ManifestManager();
    }

    public VersionManifest getAvailableVersions() throws Exception {
        return manifestManager.downloadManifest();
    }

    public boolean isVersionAvailable(String version) throws Exception {
        if (version == null || version.isEmpty()) {
            return false;
        }

        VersionManifest manifest = getAvailableVersions();

        if (manifest == null || manifest.getVersions() == null) {
            return false;
        }

        for (VersionManifest.VersionEntry entry : manifest.getVersions()) {
            if (entry != null && version.equals(entry.getId())) {
                return true;
            }
        }

        return false;
    }
}
