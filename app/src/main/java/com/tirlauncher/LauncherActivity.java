package com.tirlauncher;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class LauncherActivity extends Activity {

    int bg = Color.rgb(25, 25, 25);
    int panel = Color.rgb(43, 43, 43);
    int red = Color.rgb(190, 35, 35);
    int white = Color.WHITE;

    SharedPreferences prefs;
    EditText nick;
    TextView ramText;

    int ram = 2048;

    String[] versions = {
        "1.8.9", "1.9", "1.9.4", "1.10.2",
        "1.11.2", "1.12.2", "1.13.2",
        "1.14.4", "1.15.2", "1.16.5",
        "1.17.1", "1.18.2", "1.19.4",
        "1.20.1", "1.20.4", "1.20.6",
        "1.21", "1.21.1", "1.21.4",
        "1.21.5", "1.21.8", "1.21.11"
    };

    String[] cores = {
        "Vanilla", "Fabric", "Forge", "OptiFine"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        prefs = getSharedPreferences("TIRLAUNCHER", MODE_PRIVATE);
        ram = prefs.getInt("ram", 2048);

        getWindow().setStatusBarColor(bg);
        getWindow().setNavigationBarColor(Color.BLACK);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.HORIZONTAL);
        root.setPadding(18, 12, 18, 12);
        root.setBackgroundColor(bg);

        // ЛЕВАЯ ЧАСТЬ

        LinearLayout left = new LinearLayout(this);
        left.setOrientation(LinearLayout.VERTICAL);
        left.setGravity(Gravity.CENTER);
        left.setPadding(15, 10, 15, 10);
        left.setBackground(shape(panel, 22));

        TextView brand = text("TIRLAUNCHER", 24, true);
        brand.setGravity(Gravity.CENTER);
        left.addView(brand);

        TextView logo = text("NEZOR", 48, true);
        logo.setTextColor(red);
        logo.setGravity(Gravity.CENTER);
        left.addView(logo);

        TextView edition = text("MINECRAFT JAVA EDITION", 12, true);
        edition.setGravity(Gravity.CENTER);
        left.addView(edition);

        View gap = new View(this);
        left.addView(gap, new LinearLayout.LayoutParams(1, 15));

        nick = new EditText(this);
        nick.setSingleLine(true);
        nick.setTextSize(15);
        nick.setTextColor(white);
        nick.setHintTextColor(Color.LTGRAY);
        nick.setHint("ТВОЙ ИГРОВОЙ НИК");
        nick.setPadding(12, 5, 12, 5);
        nick.setBackground(shape(Color.rgb(65,65,65), 10));
        nick.setText(prefs.getString("nick", ""));

        left.addView(nick, new LinearLayout.LayoutParams(
            -1, 48
        ));

        nick.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(
                CharSequence s, int start, int count, int after) {}

            public void onTextChanged(
                CharSequence s, int start, int before, int count) {
                prefs.edit().putString("nick", s.toString()).apply();
            }

            public void afterTextChanged(Editable e) {}
        });

        View gap2 = new View(this);
        left.addView(gap2, new LinearLayout.LayoutParams(1, 12));

        Button play = button("ИГРАТЬ", red);
        left.addView(play, new LinearLayout.LayoutParams(
            -1, 58
        ));

        play.setOnClickListener(v -> {
            startActivity(new Intent(
                LauncherActivity.this,
                LoadingActivity.class
            ));
        });

        // ПРАВАЯ ЧАСТЬ

        LinearLayout right = new LinearLayout(this);
        right.setOrientation(LinearLayout.VERTICAL);
        right.setPadding(16, 5, 5, 5);

        TextView settingsTitle = text("НАСТРОЙКА ЗАПУСКА", 21, true);
        right.addView(settingsTitle);

        TextView versionTitle = text("ВЕРСИЯ MINECRAFT", 13, true);
        versionTitle.setPadding(0, 10, 0, 4);
        right.addView(versionTitle);

        Spinner versionSpinner = spinner(versions);
        right.addView(versionSpinner,
            new LinearLayout.LayoutParams(-1, 45));

        versionSpinner.setSelection(
            Math.max(0, indexOf(
                versions,
                prefs.getString("version", "1.21.1")
            ))
        );

        versionSpinner.setOnItemSelectedListener(
            new AdapterView.OnItemSelectedListener() {
                public void onItemSelected(
                    AdapterView<?> p, View v, int position, long id) {
                    prefs.edit().putString(
                        "version", versions[position]
                    ).apply();
                }

                public void onNothingSelected(AdapterView<?> p) {}
            }
        );

        TextView coreTitle = text("ЯДРО ИГРЫ", 13, true);
        coreTitle.setPadding(0, 8, 0, 4);
        right.addView(coreTitle);

        Spinner coreSpinner = spinner(cores);
        right.addView(coreSpinner,
            new LinearLayout.LayoutParams(-1, 45));

        coreSpinner.setSelection(
            Math.max(0, indexOf(
                cores,
                prefs.getString("core", "Vanilla")
            ))
        );

        coreSpinner.setOnItemSelectedListener(
            new AdapterView.OnItemSelectedListener() {
                public void onItemSelected(
                    AdapterView<?> p, View v, int position, long id) {
                    prefs.edit().putString(
                        "core", cores[position]
                    ).apply();
                }

                public void onNothingSelected(AdapterView<?> p) {}
            }
        );

        TextView memoryTitle = text("ОПЕРАТИВНАЯ ПАМЯТЬ", 13, true);
        memoryTitle.setPadding(0, 8, 0, 2);
        right.addView(memoryTitle);

        ramText = text(ram + " MB", 16, true);
        right.addView(ramText);

        SeekBar memory = new SeekBar(this);
        memory.setMax(6144);
        memory.setProgress(Math.max(512, ram));
        memory.setProgressTintList(
            android.content.res.ColorStateList.valueOf(red)
        );

        right.addView(memory,
            new LinearLayout.LayoutParams(-1, 35));

        memory.setOnSeekBarChangeListener(
            new SeekBar.OnSeekBarChangeListener() {
                public void onProgressChanged(
                    SeekBar s, int progress, boolean user) {
                    ram = Math.max(512, progress);
                    ramText.setText(ram + " MB");

                    if (user) {
                        prefs.edit().putInt("ram", ram).apply();
                    }
                }

                public void onStartTrackingTouch(SeekBar s) {}
                public void onStopTrackingTouch(SeekBar s) {}
            }
        );

        Button launcherSettings = button("НАСТРОЙКИ ЛАУНЧЕРА",
            Color.rgb(65,65,65));

        right.addView(launcherSettings,
            new LinearLayout.LayoutParams(-1, 45));

        launcherSettings.setOnClickListener(v ->
            startActivity(new Intent(
                LauncherActivity.this,
                SettingsActivity.class
            ))
        );

        root.addView(left, new LinearLayout.LayoutParams(
            0, -1, 4
        ));

        LinearLayout.LayoutParams rightParams =
            new LinearLayout.LayoutParams(0, -1, 6);
        rightParams.leftMargin = 15;

        root.addView(right, rightParams);

        setContentView(root);
    }

    int indexOf(String[] array, String value) {
        for (int i = 0; i < array.length; i++) {
            if (array[i].equals(value)) return i;
        }
        return 0;
    }

    TextView text(String value, int size, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(white);

        if (bold) {
            t.setTypeface(Typeface.DEFAULT_BOLD);
        }

        return t;
    }

    Button button(String value, int color) {
        Button b = new Button(this);
        b.setText(value);
        b.setTextColor(white);
        b.setTextSize(15);
        b.setTypeface(Typeface.DEFAULT_BOLD);
        b.setBackground(shape(color, 12));
        return b;
    }

    Spinner spinner(String[] items) {
        Spinner s = new Spinner(this);

        ArrayAdapter<String> adapter =
            new ArrayAdapter<String>(
                this,
                android.R.layout.simple_spinner_item,
                items
            );

        adapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        );

        s.setAdapter(adapter);
        return s;
    }

    GradientDrawable shape(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(radius);
        return d;
    }
}
