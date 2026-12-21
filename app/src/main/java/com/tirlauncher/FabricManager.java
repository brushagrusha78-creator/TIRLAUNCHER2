
package com.tirlauncher;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;

import org.json.JSONObject;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class FabricManager {

    private static final ExecutorService executor =
        Executors.newSingleThreadExecutor();

    private static final Handler handler =
        new Handler(Looper.getMainLooper());

    public interface Listener {
        void onSuccess(File file);
        void onError(String error);
    }

    public static void install(
        Context context,
        Listener listener
    ) {
        executor.execute(() -> {
            try {
                String address =
                    "https://meta.fabricmc.net/v2/versions/loader/"
                    + "1.21.4/0.20.1/profile/json";

                HttpURLConnection connection =
                    (HttpURLConnection)
                    new URL(address).openConnection();

                connection.setConnectTimeout(15000);
                connection.setReadTimeout(20000);

                File output = null;

                try {
                    if (connection.getResponseCode() != 200) {
                        throw new Exception(
                            "Ошибка сервера Fabric: "
                            + connection.getResponseCode()
                        );
                    }

                    String json;

                    try (InputStream input =
                             connection.getInputStream()) {

                        java.io.ByteArrayOutputStream stream =
                            new java.io.ByteArrayOutputStream();

                        byte[] buffer = new byte[8192];
                        int count;

                        while ((count = input.read(buffer)) != -1) {
                            stream.write(buffer, 0, count);
                        }

                        json = stream.toString("UTF-8");
                    }

                    new JSONObject(json);

                    File folder = new File(
                        context.getFilesDir(),
                        "minecraft/fabric/1.21.4-0.20.1"
                    );

                    if (!folder.exists() && !folder.mkdirs()) {
                        throw new Exception(
                            "Не удалось создать папку Fabric"
                        );
                    }

                    output = new File(folder, "profile.json");

                    try (FileOutputStream file =
                             new FileOutputStream(output)) {
                        file.write(json.getBytes("UTF-8"));
                    }

                } finally {
                    connection.disconnect();
                }

                File result = output;

                handler.post(() ->
                    listener.onSuccess(result)
                );

            } catch (Exception e) {
                handler.post(() ->
                    listener.onError(e.getMessage())
                );
            }
        });
    }
}
