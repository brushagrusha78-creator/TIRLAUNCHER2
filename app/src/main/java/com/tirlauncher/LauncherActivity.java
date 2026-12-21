
package com.tirlauncher;

import android.app.Activity;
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

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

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
        nickTitle.setTextSize(17);
        layout.addView(nickTitle);

        EditText nick = new EditText(this);
        nick.setHint("Введи свой ник");
        nick.setTextColor(Color.WHITE);
        nick.setHintTextColor(Color.LTGRAY);
        layout.addView(nick);

        TextView ramTitle = new TextView(this);
        ramTitle.setText("ОПЕРАТИВНАЯ ПАМЯТЬ");
        ramTitle.setTextColor(Color.WHITE);
        ramTitle.setTextSize(17);
        layout.addView(ramTitle);

        SeekBar ram = new SeekBar(this);
        ram.setMax(6144);
        ram.setProgress(2048);
        layout.addView(ram);

        TextView ramValue = new TextView(this);
        ramValue.setText("2048 MB");
        ramValue.setTextColor(Color.WHITE);
        layout.addView(ramValue);

        ram.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            public void onProgressChanged(SeekBar s, int progress, boolean user) {
                int value = Math.max(512, progress);
                ramValue.setText(value + " MB");
            }
            public void onStartTrackingTouch(SeekBar s) {}
            public void onStopTrackingTouch(SeekBar s) {}
        });

        addButton("ИГРАТЬ");
        addButton("НАСТРОЙКИ");
        setContentView(layout);
    }

    private void addButton(String text) {
        Button button = new Button(this);
        button.setText(text);
        button.setTextColor(Color.WHITE);
        button.setTextSize(18);
        button.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(Color.BLACK)
        );

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(280, 70);
        params.setMargins(0,8,0,8);

        layout.addView(button, params);
    }
}
