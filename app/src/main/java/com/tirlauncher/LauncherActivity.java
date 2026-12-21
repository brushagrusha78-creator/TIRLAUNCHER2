package com.tirlauncher;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class LauncherActivity extends Activity {

    LinearLayout root;
    SharedPreferences prefs;
    EditText nick;
    TextView ramValue;
    int ram = 2048;

    int bg = Color.rgb(45,45,45);
    int panel = Color.rgb(65,65,65);
    int white = Color.WHITE;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        prefs = getSharedPreferences("TIRLAUNCHER", MODE_PRIVATE);
        ram = prefs.getInt("ram", 2048);

        getWindow().setStatusBarColor(bg);
        getWindow().setNavigationBarColor(Color.BLACK);

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(18,18,18,12);
        root.setBackgroundColor(bg);

        ScrollView scroll = new ScrollView(this);
        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);

        TextView header = text("TIRLAUNCHER", 27, true);
        page.addView(header);

        TextView sub = text("JAVA EDITION • NEZOR", 13, false);
        page.addView(sub);

        space(page,20);

        LinearLayout hero = card();
        hero.setPadding(18,22,18,22);

        TextView logo = text("NEZOR", 43, true);
        logo.setGravity(Gravity.CENTER);
        hero.addView(logo);

        TextView edition = text("MINECRAFT JAVA EDITION", 13, false);
        edition.setGravity(Gravity.CENTER);
        hero.addView(edition);

        space(hero,18);

        Button play = button("ИГРАТЬ");
        hero.addView(play);

        play.setOnClickListener(v -> {
            prefs.edit()
                .putString("nick", nick.getText().toString())
                .apply();

            startActivity(new Intent(
                LauncherActivity.this, MainActivity.class
            ));
        });

        page.addView(hero);

        space(page,18);

        page.addView(text("АККАУНТ",20,true));

        LinearLayout account = card();
        nick = new EditText(this);
        nick.setSingleLine(true);
        nick.setTextColor(white);
        nick.setHintTextColor(Color.LTGRAY);
        nick.setHint("Твой игровой ник");
        nick.setText(prefs.getString("nick",""));
        account.addView(nick);

        Button save = button("СОХРАНИТЬ НИК");
        account.addView(save);

        save.setOnClickListener(v ->
            prefs.edit().putString(
                "nick", nick.getText().toString()
            ).apply()
        );

        page.addView(account);

        space(page,18);

        page.addView(text("ОПЕРАТИВНАЯ ПАМЯТЬ",20,true));

        LinearLayout memory = card();

        ramValue = text(ram + " MB",18,true);
        memory.addView(ramValue);

        SeekBar seek = new SeekBar(this);
        seek.setMax(6144);
        seek.setProgress(ram);
        memory.addView(seek);

        seek.setOnSeekBarChangeListener(
            new SeekBar.OnSeekBarChangeListener() {
                public void onProgressChanged(
                    SeekBar s, int p, boolean user) {
                    ram = Math.max(512,p);
                    ramValue.setText(ram + " MB");
                    if(user) prefs.edit().putInt("ram",ram).apply();
                }
                public void onStartTrackingTouch(SeekBar s) {}
                public void onStopTrackingTouch(SeekBar s) {}
            }
        );

        page.addView(memory);

        space(page,18);

        page.addView(text("ВЕРСИЯ ИГРЫ",20,true));

        LinearLayout version = card();
        TextView versionName = text(
            "Minecraft Java • Выбор версии появится позже",
            15,false
        );
        version.addView(versionName);
        page.addView(version);

        space(page,18);

        Button settings = button("НАСТРОЙКИ ЛАУНЧЕРА");
        page.addView(settings);

        settings.setOnClickListener(v ->
            startActivity(new Intent(
                LauncherActivity.this, SettingsActivity.class
            ))
        );

        scroll.addView(page);
        root.addView(scroll, new LinearLayout.LayoutParams(
            -1,0,1
        ));

        TextView footer = text(
            "ГЛАВНАЯ       АККАУНТ       НАСТРОЙКИ",
            13,true
        );
        footer.setGravity(Gravity.CENTER);
        footer.setPadding(0,16,0,10);
        root.addView(footer);

        setContentView(root);
    }

    TextView text(String value, int size, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(white);
        if(bold) t.setTypeface(Typeface.DEFAULT_BOLD);
        return t;
    }

    LinearLayout card() {
        LinearLayout c = new LinearLayout(this);
        c.setOrientation(LinearLayout.VERTICAL);
        c.setPadding(15,15,15,15);
        c.setBackground(shape(panel,18));
        return c;
    }

    Button button(String value) {
        Button b = new Button(this);
        b.setText(value);
        b.setTextColor(white);
        b.setTextSize(16);
        b.setTypeface(Typeface.DEFAULT_BOLD);
        b.setBackground(shape(Color.BLACK,14));
        return b;
    }

    GradientDrawable shape(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(radius);
        return d;
    }

    void space(LinearLayout l, int height) {
        View v = new View(this);
        l.addView(v,new LinearLayout.LayoutParams(1,height));
    }
}
