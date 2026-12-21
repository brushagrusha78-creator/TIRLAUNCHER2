package com.tirlauncher;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.*;
import android.graphics.drawable.GradientDrawable;

public class LoadingActivity extends Activity {

    Handler handler = new Handler();
    int progress = 0;
    TextView percent;
    ProgressBar bar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(Color.rgb(45,45,45));
        getWindow().setNavigationBarColor(Color.BLACK);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(45,20,45,20);
        root.setBackgroundColor(Color.rgb(45,45,45));

        TextView logo = new TextView(this);
        logo.setText("MINECRAFT");
        logo.setTextColor(Color.WHITE);
        logo.setTextSize(48);
        logo.setTypeface(Typeface.DEFAULT_BOLD);
        logo.setGravity(Gravity.CENTER);
        root.addView(logo);

        TextView edition = new TextView(this);
        edition.setText("JAVA EDITION");
        edition.setTextColor(Color.WHITE);
        edition.setTextSize(18);
        edition.setGravity(Gravity.CENTER);
        root.addView(edition);

        TextView status = new TextView(this);
        status.setText("Загрузка Minecraft...");
        status.setTextColor(Color.WHITE);
        status.setTextSize(15);
        status.setGravity(Gravity.CENTER);
        status.setPadding(0,35,0,15);
        root.addView(status);

        bar = new ProgressBar(
            this, null,
            android.R.attr.progressBarStyleHorizontal
        );

        bar.setMax(100);
        bar.setProgressTintList(
            android.content.res.ColorStateList.valueOf(
                Color.rgb(115,170,65)
            )
        );

        GradientDrawable track = new GradientDrawable();
        track.setColor(Color.rgb(80,80,80));
        track.setCornerRadius(5);
        bar.setProgressBackgroundTintList(
            android.content.res.ColorStateList.valueOf(
                Color.rgb(80,80,80)
            )
        );

        root.addView(bar,new LinearLayout.LayoutParams(
            -1,18
        ));

        percent = new TextView(this);
        percent.setText("0%");
        percent.setTextColor(Color.WHITE);
        percent.setTextSize(16);
        percent.setGravity(Gravity.CENTER);
        percent.setPadding(0,12,0,0);
        root.addView(percent);

        setContentView(root);

        startLoading();
    }

    void startLoading() {
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                progress += 2;

                bar.setProgress(progress);
                percent.setText(progress + "%");

                if(progress < 100) {
                    handler.postDelayed(this,80);
                } else {
                    finish();
                }
            }
        },80);
    }

    @Override
    protected void onDestroy() {
        handler.removeCallbacksAndMessages(null);
        super.onDestroy();
    }
}
