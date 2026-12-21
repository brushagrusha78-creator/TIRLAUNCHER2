
package com.tirlauncher;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.*;

import java.io.File;

public class MinecraftInstallActivity extends Activity {

    TextView status;
    Button install;
    ProgressBar progress;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(Color.rgb(65, 0, 0));
        getWindow().setNavigationBarColor(Color.BLACK);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(30, 20, 30, 20);
        root.setBackgroundColor(Color.rgb(25, 15, 15));

        TextView title = new TextView(this);
        title.setText("TIRCRAFT INSTALLER");
        title.setTextColor(Color.WHITE);
        title.setTextSize(30);
        title.setTypeface(Typeface.DEFAULT_BOLD);
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        TextView version = new TextView(this);
        version.setText("Minecraft Java 1.21.4");
        version.setTextColor(Color.LTGRAY);
        version.setTextSize(19);
        version.setGravity(Gravity.CENTER);
        version.setPadding(0, 20, 0, 10);
        root.addView(version);

        TextView fabric = new TextView(this);
        fabric.setText("Fabric Loader 0.20.1");
        fabric.setTextColor(Color.LTGRAY);
        fabric.setTextSize(16);
        fabric.setGravity(Gravity.CENTER);
        root.addView(fabric);

        status = new TextView(this);
        status.setText("Готов к установке");
        status.setTextColor(Color.WHITE);
        status.setTextSize(16);
        status.setGravity(Gravity.CENTER);
        status.setPadding(0, 25, 0, 15);
        root.addView(status);

        progress = new ProgressBar(this);
        progress.setIndeterminate(true);
        progress.setVisibility(ProgressBar.GONE);
        root.addView(progress);

        install = new Button(this);
        install.setText("УСТАНОВИТЬ TIRCRAFT");
        root.addView(install);

        install.setOnClickListener(v -> startInstall());

        setContentView(root);
    }

    private void startInstall() {
        install.setEnabled(false);
        progress.setVisibility(ProgressBar.VISIBLE);
        status.setText("Загрузка Minecraft 1.21.4...");

        MinecraftVersionManager.downloadVersion(
            this,
            "1.21.4",
            new MinecraftVersionManager.Listener() {

                @Override
                public void onSuccess(File file) {
                    status.setText("Minecraft найден! Загружаем Fabric...");

                    FabricManager.install(
                        MinecraftInstallActivity.this,
                        new FabricManager.Listener() {

                            @Override
                            public void onSuccess(File fabricFile) {
                                progress.setVisibility(ProgressBar.GONE);

                                status.setText(
                                    "Метаданные Minecraft и Fabric загружены!\n\n" +
                                    "Полная установка игровых файлов ещё не завершена."
                                );

                                install.setText("ГОТОВО");
                                install.setEnabled(true);
                            }

                            @Override
                            public void onError(String error) {
                                showError(error);
                            }
                        }
                    );
                }

                @Override
                public void onError(String error) {
                    showError(error);
                }
            }
        );
    }

    private void showError(String error) {
        progress.setVisibility(ProgressBar.GONE);
        status.setText("Ошибка загрузки:\n" + error);
        install.setEnabled(true);
    }
}
