package com.tirlauncher;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class LoadingActivity extends Activity {

    Handler handler = new Handler();
    int progress = 0;

    TextView percent;
    TextView status;
    TextView info;
    ProgressBar bar;
    Button back;

    String[] messages = {
        "Подготовка TIRLAUNCHER...",
        "Проверка настроек...",
        "Подготовка игрового профиля...",
        "Проверка выбранной версии...",
        "Подготовка интерфейса...",
        "Почти готово..."
    };

    Runnable loadingTask;

    int red = Color.rgb(170, 15, 20);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(Color.rgb(65, 0, 0));
        getWindow().setNavigationBarColor(Color.BLACK);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(35, 15, 35, 15);

        GradientDrawable background = new GradientDrawable(
            GradientDrawable.Orientation.TL_BR,
            new int[]{
                Color.rgb(100, 0, 0),
                Color.rgb(35, 0, 0),
                Color.rgb(12, 12, 12)
            }
        );
        root.setBackground(background);

        TextView brand = new TextView(this);
        brand.setText("T I R L A U N C H E R");
        brand.setTextColor(Color.LTGRAY);
        brand.setTextSize(15);
        brand.setGravity(Gravity.CENTER);
        root.addView(brand);

        TextView logo = new TextView(this);
        logo.setText("MINECRAFT");
        logo.setTextColor(Color.WHITE);
        logo.setTextSize(46);
        logo.setTypeface(Typeface.DEFAULT_BOLD);
        logo.setGravity(Gravity.CENTER);
        logo.setShadowLayer(8, 3, 4, Color.BLACK);

        root.addView(logo);

        TextView edition = new TextView(this);
        edition.setText("JAVA EDITION");
        edition.setTextColor(Color.LTGRAY);
        edition.setTextSize(17);
        edition.setTypeface(Typeface.DEFAULT_BOLD);
        edition.setGravity(Gravity.CENTER);

        root.addView(edition);

        View space = new View(this);
        root.addView(space,
            new LinearLayout.LayoutParams(1, 35));

        status = new TextView(this);
        status.setText(messages[0]);
        status.setTextColor(Color.WHITE);
        status.setTextSize(17);
        status.setGravity(Gravity.CENTER);

        root.addView(status);

        View space2 = new View(this);
        root.addView(space2,
            new LinearLayout.LayoutParams(1, 15));

        bar = new ProgressBar(
            this,
            null,
            android.R.attr.progressBarStyleHorizontal
        );

        bar.setMax(100);
        bar.setProgress(0);
        bar.setProgressTintList(
            android.content.res.ColorStateList.valueOf(
                Color.rgb(220, 35, 35)
            )
        );
        bar.setProgressBackgroundTintList(
            android.content.res.ColorStateList.valueOf(
                Color.rgb(65, 30, 30)
            )
        );

        root.addView(bar,
            new LinearLayout.LayoutParams(-1, 18));

        percent = new TextView(this);
        percent.setText("0%");
        percent.setTextColor(Color.WHITE);
        percent.setTextSize(19);
        percent.setTypeface(Typeface.DEFAULT_BOLD);
        percent.setGravity(Gravity.CENTER);
        percent.setPadding(0, 10, 0, 0);

        root.addView(percent);

        info = new TextView(this);
        info.setText("Пожалуйста, подождите...");
        info.setTextColor(Color.LTGRAY);
        info.setTextSize(12);
        info.setGravity(Gravity.CENTER);
        info.setPadding(0, 12, 0, 0);

        root.addView(info);

        back = new Button(this);
        back.setText("НАЗАД В ЛАУНЧЕР");
        back.setTextColor(Color.WHITE);
        back.setTextSize(13);
        back.setTypeface(Typeface.DEFAULT_BOLD);

        GradientDrawable buttonBg = new GradientDrawable();
        buttonBg.setColor(red);
        buttonBg.setCornerRadius(14);
        back.setBackground(buttonBg);

        LinearLayout.LayoutParams buttonParams =
            new LinearLayout.LayoutParams(260, 48);

        buttonParams.topMargin = 18;

        root.addView(back, buttonParams);
        back.setVisibility(View.GONE);

        back.setOnClickListener(v -> finish());

        setContentView(root);

        startLoading();
    }

    void startLoading() {

        loadingTask = new Runnable() {
            @Override
            public void run() {

                progress++;

                bar.setProgress(progress);
                percent.setText(progress + "%");

                int messageIndex = Math.min(
                    messages.length - 1,
                    progress / 17
                );

                status.setText(messages[messageIndex]);

                if (progress < 100) {
                    handler.postDelayed(this, 120);
                } else {
                    status.setText("Загрузка завершена!");
                    info.setText(
                        "Игровой модуль Minecraft Java пока не подключён."
                    );
                    back.setVisibility(View.VISIBLE);
                }
            }
        };

        handler.postDelayed(loadingTask, 120);
    }

    @Override
    protected void onDestroy() {
        handler.removeCallbacksAndMessages(null);
        super.onDestroy();
    }
}
