
package com.tirlauncher;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;
import android.content.res.ColorStateList;

public class MainActivity extends Activity {

    LinearLayout layout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(Color.BLACK);
        getWindow().setNavigationBarColor(Color.BLACK);

        layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(25, 30, 25, 30);
        layout.setBackgroundColor(Color.rgb(25, 25, 25));

        TextView logo = new TextView(this);
        logo.setText("T");
        logo.setTextSize(115);
        logo.setTextColor(Color.WHITE);
        logo.setGravity(Gravity.CENTER);
        logo.setTypeface(Typeface.DEFAULT_BOLD);
        logo.setShadowLayer(18, 0, 0, Color.GRAY);

        layout.addView(logo);

        TextView title = new TextView(this);
        title.setText("TIRLAUNCHER");
        title.setTextSize(25);
        title.setTextColor(Color.WHITE);
        title.setGravity(Gravity.CENTER);
        title.setTypeface(Typeface.DEFAULT_BOLD);

        layout.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("MINECRAFT JAVA EDITION");
        subtitle.setTextSize(12);
        subtitle.setTextColor(Color.LTGRAY);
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
        button.setTextSize(16);
        button.setTypeface(Typeface.DEFAULT_BOLD);
        button.setBackgroundTintList(
            ColorStateList.valueOf(Color.rgb(55, 55, 55))
        );

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(280, 65);

        params.setMargins(0, 7, 0, 7);
        layout.addView(button, params);
    }
}
