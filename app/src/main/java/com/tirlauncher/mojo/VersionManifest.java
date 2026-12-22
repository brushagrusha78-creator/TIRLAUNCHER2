package com.tirlauncher.mojo;

import java.util.List;

public class VersionManifest {

    private Latest latest;
    private List<VersionEntry> versions;

    public Latest getLatest() {
        return latest;
    }

    public List<VersionEntry> getVersions() {
        return versions;
    }

    public static class Latest {
        private String release;
        private String snapshot;

        public String getRelease() {
            return release;
        }

        public String getSnapshot() {
            return snapshot;
        }
    }

    public static class VersionEntry {
        private String id;
        private String type;
        private String url;

        public String getId() {
            return id;
        }

        public String getType() {
            return type;
        }

        public String getUrl() {
            return url;
        }
    }
}
