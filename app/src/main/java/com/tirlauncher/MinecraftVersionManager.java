package com.tirlauncher;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MinecraftVersionManager {

    private static final String MANIFEST_URL =
        "https://piston-meta.mojang.com/mc/game/version_manifest_v2.json";

    private static final ExecutorService executor =
        Executors.newSingleThreadExecutor();

    private static final Handler mainHandler =
        new Handler(Looper.getMainLooper());

    public interface Listener {
        void onSuccess(File file);
        void onError(String error);
    }

    public static void downloadVersion(
        Context context,
        String version,
        Listener listener
    ) {

        Context appContext = context.getApplicationContext();

        executor.execute(() -> {
            try {
                String manifest = downloadText(MANIFEST_URL);

                JSONObject root = new JSONObject(manifest);
                JSONArray versions = root.getJSONArray("versions");

                String versionUrl = null;

                for (int i = 0; i < versions.length(); i++) {
                    JSONObject item = versions.getJSONObject(i);

                    if (item.getString("id").equals(version)) {
                        versionUrl = item.getString("url");
                        break;
                    }
                }

                if (versionUrl == null) {
                    throw new Exception("Версия не найдена: " + version);
                }

                String json = downloadText(versionUrl);

                File folder = new File(
                    appContext.getFilesDir(),
                    "minecraft/versions/" + version
                );

                if (!folder.exists() && !folder.mkdirs()) {
                    throw new Exception("Не удалось создать папку");
                }

                File output = new File(folder, version + ".json");

                try (FileOutputStream stream =
                         new FileOutputStream(output)) {
                    stream.write(json.getBytes("UTF-8"));
                }

                mainHandler.post(() -> listener.onSuccess(output));

            } catch (Exception e) {
                mainHandler.post(() ->
                    listener.onError(e.getMessage())
                );
            }
        });
    }

    private static String downloadText(String address)
        throws Exception {

        HttpURLConnection connection =
            (HttpURLConnection) new URL(address).openConnection();

        connection.setRequestMethod("GET");
        connection.setConnectTimeout(15000);
        connection.setReadTimeout(20000);
        connection.setInstanceFollowRedirects(true);

        try {
            int response = connection.getResponseCode();

            if (response != 200) {
                throw new Exception(
                    "Ошибка загрузки: HTTP " + response
                );
            }

            try (InputStream input = connection.getInputStream();
                 java.io.ByteArrayOutputStream output =
                     new java.io.ByteArrayOutputStream()) {

                byte[] buffer = new byte[8192];
                int count;

                while ((count = input.read(buffer)) != -1) {
                    output.write(buffer, 0, count);
                }

                return output.toString("UTF-8");
            }
        } finally {
            connection.disconnect();
        }
    }
}
