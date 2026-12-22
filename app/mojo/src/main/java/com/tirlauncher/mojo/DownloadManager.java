package com.tirlauncher.mojo;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class DownloadManager {

    public void download(String address, File destination) throws Exception {
        URL url = new URL(address);

        HttpURLConnection connection =
                (HttpURLConnection) url.openConnection();

        connection.setConnectTimeout(15000);
        connection.setReadTimeout(30000);

        try {
            int responseCode = connection.getResponseCode();

            if (responseCode != HttpURLConnection.HTTP_OK) {
                throw new Exception("Download failed: " + responseCode);
            }

            File parent = destination.getParentFile();

            if (parent != null && !parent.exists()
                    && !parent.mkdirs()) {
                throw new Exception("Cannot create download folder");
            }

            File temp = new File(destination.getAbsolutePath() + ".part");

            try (InputStream input = connection.getInputStream();
                 FileOutputStream output = new FileOutputStream(temp)) {

                byte[] buffer = new byte[8192];
                int count;

                while ((count = input.read(buffer)) != -1) {
                    output.write(buffer, 0, count);
                }
            }

            if (!temp.renameTo(destination)) {
                throw new Exception("Cannot save downloaded file");
            }

        } finally {
            connection.disconnect();
        }
    }
}
