package com.tirlauncher;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;

public class SettingsActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(Color.rgb(35,35,35));
        getWindow().setNavigationBarColor(Color.rgb(25,25,25));

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(25,25,25,25);
        layout.setBackgroundColor(Color.rgb(45,45,45));

        TextView title = new TextView(this);
        title.setText("НАСТРОЙКИ");
        title.setTextSize(28);
        title.setTextColor(Color.WHITE);
        title.setTypeface(Typeface.DEFAULT_BOLD);
        title.setGravity(Gravity.CENTER);

        layout.addView(title);

        TextView note = new TextView(this);
        note.setText("Настройки TIRLAUNCHER");
        note.setTextSize(16);
        note.setTextColor(Color.LTGRAY);
        note.setGravity(Gravity.CENTER);

        layout.addView(note);

        Button back = new Button(this);
        back.setText("НАЗАД");
        back.setTextColor(Color.WHITE);
        back.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(
                Color.rgb(65,65,65)
            )
        );

        layout.addView(back, new LinearLayout.LayoutParams(-1, 60));

        back.setOnClickListener(v -> finish());

        setContentView(layout);
    }
}
