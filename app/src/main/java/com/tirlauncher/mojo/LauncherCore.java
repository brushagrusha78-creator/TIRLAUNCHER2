package com.tirlauncher.mojo;

public class LauncherCore {

    private static final String VERSION = "1.0";

    public static String getVersion() {
        return VERSION;
    }

    public static boolean isSupportedVersion(String version) {
        return version != null && !version.isEmpty();
    }
}
