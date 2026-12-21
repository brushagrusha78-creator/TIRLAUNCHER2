package com.tirlauncher;

import android.app.Activity;
import android.content.Intent;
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

        getWindow().setStatusBarColor(Color.rgb(35,35,35));
        getWindow().setNavigationBarColor(Color.rgb(25,25,25));

        layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(25,25,25,25);
        layout.setBackgroundColor(Color.rgb(45,45,45));

        TextView title = new TextView(this);
        title.setText("TIRLAUNCHER");
        title.setTextSize(34);
        title.setTextColor(Color.WHITE);
        title.setTypeface(Typeface.DEFAULT_BOLD);
        title.setGravity(Gravity.CENTER);

        TextView subtitle = new TextView(this);
        subtitle.setText("Minecraft Java Edition");
        subtitle.setTextSize(15);
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setGravity(Gravity.CENTER);

        layout.addView(title);
        layout.addView(subtitle);

        addMenuButton("Одиночная игра");
        addMenuButton("Сетевая игра");

        Button settings = addMenuButton("Настройки");
        settings.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SettingsActivity.class);
            startActivity(intent);
        });

        Button exit = addMenuButton("Выйти");
        exit.setOnClickListener(v -> finish());

        setContentView(layout);
    }

    private Button addMenuButton(String text) {
        Button button = new Button(this);
        button.setText(text);
        button.setTextColor(Color.WHITE);
        button.setTextSize(16);

        button.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(
                Color.rgb(65,65,65)
            )
        );

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                60
            );

        params.setMargins(0,8,0,8);
        layout.addView(button,params);

        return button;
    }
}
