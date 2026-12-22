package com.tirlauncher.mojo;

import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;

public class FileVerifier {

    public boolean verifySha1(File file, String expectedSha1)
            throws Exception {

        if (file == null || !file.isFile()) {
            return false;
        }

        MessageDigest digest = MessageDigest.getInstance("SHA-1");

        try (FileInputStream input = new FileInputStream(file)) {
            byte[] buffer = new byte[8192];
            int count;

            while ((count = input.read(buffer)) != -1) {
                digest.update(buffer, 0, count);
            }
        }

        StringBuilder result = new StringBuilder();

        for (byte value : digest.digest()) {
            result.append(String.format("%02x", value & 0xff));
        }

        return result.toString().equalsIgnoreCase(expectedSha1);
    }
}
