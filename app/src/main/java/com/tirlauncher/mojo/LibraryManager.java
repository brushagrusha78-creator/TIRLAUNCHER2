package com.tirlauncher.mojo;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class LibraryManager {

    public List<File> getLibraries(File gameDirectory) {
        List<File> libraries = new ArrayList<>();

        File libraryFolder = new File(gameDirectory, "libraries");

        if (!libraryFolder.exists() || !libraryFolder.isDirectory()) {
            return libraries;
        }

        collectLibraries(libraryFolder, libraries);

        return libraries;
    }

    private void collectLibraries(File folder, List<File> result) {
        File[] files = folder.listFiles();

        if (files == null) {
            return;
        }

        for (File file : files) {
            if (file.isDirectory()) {
                collectLibraries(file, result);
            } else if (file.getName().endsWith(".jar")) {
                result.add(file);
            }
        }
    }
}
