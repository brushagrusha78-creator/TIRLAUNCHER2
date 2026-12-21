package com.tirlauncher;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.SeekBar;

public class LauncherActivity extends Activity {

    LinearLayout layout;
    EditText nick;
    TextView ramValue;
    SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        prefs = getSharedPreferences("TIRLAUNCHER", MODE_PRIVATE);

        getWindow().setStatusBarColor(Color.rgb(65,65,65));
        getWindow().setNavigationBarColor(Color.BLACK);

        layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(25,20,25,20);
        layout.setBackgroundColor(Color.rgb(90,90,90));

        TextView title = new TextView(this);
        title.setText("TIRLAUNCHER");
        title.setTextSize(32);
        title.setTextColor(Color.WHITE);
        title.setTypeface(Typeface.DEFAULT_BOLD);
        title.setGravity(Gravity.CENTER);
        layout.addView(title);

        TextView nickTitle = new TextView(this);
        nickTitle.setText("НИК АККАУНТА");
        nickTitle.setTextColor(Color.WHITE);
        nickTitle.setTextSize(18);
        layout.addView(nickTitle);

        nick = new EditText(this);
        nick.setSingleLine(true);
        nick.setHint("Введи свой ник");
        nick.setTextColor(Color.WHITE);
        nick.setHintTextColor(Color.LTGRAY);
        nick.setText(prefs.getString("nick", ""));
        layout.addView(nick);

        TextView ramTitle = new TextView(this);
        ramTitle.setText("ОПЕРАТИВНАЯ ПАМЯТЬ");
        ramTitle.setTextColor(Color.WHITE);
        ramTitle.setTextSize(18);
        layout.addView(ramTitle);

        SeekBar ram = new SeekBar(this);
        ram.setMax(6144);
        int savedRam = prefs.getInt("ram", 2048);
        ram.setProgress(savedRam);

        layout.addView(ram);

        ramValue = new TextView(this);
        ramValue.setText(savedRam + " MB");
        ramValue.setTextColor(Color.WHITE);
        ramValue.setTextSize(16);
        layout.addView(ramValue);

        ram.setOnSeekBarChangeListener(
            new SeekBar.OnSeekBarChangeListener() {
                public void onProgressChanged(
                    SeekBar s, int progress, boolean user) {
                    int value = Math.max(512, progress);
                    ramValue.setText(value + " MB");
                    if (user) {
                        prefs.edit().putInt("ram", value).apply();
                    }
                }

                public void onStartTrackingTouch(SeekBar s) {}
                public void onStopTrackingTouch(SeekBar s) {}
            }
        );

        Button play = addButton("ИГРАТЬ");
        play.setOnClickListener(v -> {
            prefs.edit()
                .putString("nick", nick.getText().toString())
                .apply();

            // Переход в игровое меню
            startActivity(new Intent(
                LauncherActivity.this, MainActivity.class
            ));
        });

        Button settings = addButton("НАСТРОЙКИ");
        settings.setOnClickListener(v -> {
            startActivity(new Intent(
                LauncherActivity.this, SettingsActivity.class
            ));
        });

        setContentView(layout);
    }

    private Button addButton(String text) {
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

        params.setMargins(0,8,0,8);
        layout.addView(button, params);

        return button;
    }
}
