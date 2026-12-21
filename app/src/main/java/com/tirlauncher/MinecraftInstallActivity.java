package com.tirlauncher;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;

import java.io.File;

public class MinecraftInstallActivity extends Activity {

    TextView status;
    Button install;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(30, 20, 30, 20);
        root.setBackgroundColor(Color.rgb(25, 25, 25));

        TextView title = new TextView(this);
        title.setText("TIRCRAFT INSTALLER");
        title.setTextColor(Color.WHITE);
        title.setTextSize(30);
        title.setGravity(Gravity.CENTER);

        root.addView(title);

        TextView version = new TextView(this);
        version.setText("Minecraft Java 1.21.4");
        version.setTextColor(Color.LTGRAY);
        version.setTextSize(19);
        version.setGravity(Gravity.CENTER);
        version.setPadding(0, 20, 0, 20);

        root.addView(version);

        status = new TextView(this);
        status.setText("Готов к загрузке");
        status.setTextColor(Color.WHITE);
        status.setTextSize(16);
        status.setGravity(Gravity.CENTER);

        root.addView(status);

        install = new Button(this);
        install.setText("ЗАГРУЗИТЬ ДАННЫЕ ВЕРСИИ");
        root.addView(install);

        install.setOnClickListener(v -> {
            install.setEnabled(false);
            status.setText("Подключение к серверам Mojang...");

            MinecraftVersionManager.downloadVersion(
                this,
                "1.21.4",
                new MinecraftVersionManager.Listener() {

                    @Override
                    public void onSuccess(File file) {
                        status.setText(
                            "Описание версии загружено!\n" +
                            file.getAbsolutePath()
                        );
                        install.setText("ГОТОВО");
                    }

                    @Override
                    public void onError(String error) {
                        status.setText("Ошибка: " + error);
                        install.setEnabled(true);
                    }
                }
            );
        });

        setContentView(root);
    }
}
