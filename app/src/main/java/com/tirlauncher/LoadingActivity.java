package com.tirlauncher;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.*;
import android.content.Intent;
import android.content.res.ColorStateList;

public class LoadingActivity extends Activity {

    int progress = 0;
    Handler handler = new Handler();

    TextView percent;
    ProgressBar bar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(Color.BLACK);
        getWindow().setNavigationBarColor(Color.BLACK);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(1);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(25,25,25,25);
        layout.setBackgroundColor(Color.rgb(20,10,10));

        TextView title = new TextView(this);
        title.setText("MINECRAFT");
        title.setTextSize(38);
        title.setTextColor(Color.RED);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        layout.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("ЗАПУСК ИГРЫ...");
        subtitle.setTextColor(Color.WHITE);
        subtitle.setTextSize(16);
        subtitle.setPadding(0,20,0,35);
        layout.addView(subtitle);

        bar = new ProgressBar(
            this, null,
            android.R.attr.progressBarStyleHorizontal
        );

        bar.setMax(100);
        bar.setProgressTintList(
            ColorStateList.valueOf(Color.RED)
        );

        layout.addView(bar,
            new LinearLayout.LayoutParams(-1,15));

        percent = new TextView(this);
        percent.setText("0%");
        percent.setTextColor(Color.WHITE);
        percent.setTextSize(18);
        percent.setGravity(Gravity.CENTER);
        percent.setPadding(0,15,0,0);
        layout.addView(percent);

        setContentView(layout);

        loadGame();
    }

    void loadGame() {
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                progress += 2;

                bar.setProgress(progress);
                percent.setText(progress + "%");

                if(progress < 100) {
                    handler.postDelayed(this, 80);
                } else {
                    startActivity(new Intent(
                        LoadingActivity.this,
                        MainActivity.class
                    ));
                    finish();
                }
            }
        }, 80);
    }
}
