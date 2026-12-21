package com.tirlauncher;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;

public class MainActivity extends Activity {

    LinearLayout layout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(Color.rgb(85,85,85));
        getWindow().setNavigationBarColor(Color.BLACK);

        layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(25,20,25,20);
        layout.setBackgroundColor(Color.rgb(105,105,105));

        TextView logo = new TextView(this);
        logo.setText("NEZOR");
        logo.setTextSize(58);
        logo.setTextColor(Color.rgb(105,105,105));
        logo.setGravity(Gravity.CENTER);
        logo.setTypeface(Typeface.DEFAULT_BOLD);
        logo.setShadowLayer(2, 0, 0, Color.WHITE);

        layout.addView(logo);

        TextView subtitle = new TextView(this);
        subtitle.setText("TIRLAUNCHER");
        subtitle.setTextSize(19);
        subtitle.setTextColor(Color.WHITE);
        subtitle.setGravity(Gravity.CENTER);

        layout.addView(subtitle);

        addButton("ОДИНОЧНАЯ ИГРА");
        addButton("СЕТЕВАЯ ИГРА");
        addButton("АККАУНТ");
        addButton("НАСТРОЙКИ");
        addButton("ВЫЙТИ");

        setContentView(layout);
    }

    private void addButton(String text) {
        Button button = new Button(this);
        button.setText(text);
        button.setTextColor(Color.WHITE);
        button.setTextSize(18);
        button.setTypeface(Typeface.DEFAULT_BOLD);

        button.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(Color.BLACK)
        );

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(280, 75);

        params.setMargins(0,7,0,7);
        layout.addView(button, params);
    }
}
