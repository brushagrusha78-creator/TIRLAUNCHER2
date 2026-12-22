
package com.tirlauncher;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;
import android.view.View;

public class MainActivity extends Activity {

    LinearLayout layout;

    int purple = Color.rgb(145, 65, 255);
    int dark = Color.rgb(18, 12, 30);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(Color.rgb(25, 15, 40));
        getWindow().setNavigationBarColor(dark);

        layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(25, 30, 25, 30);

        GradientDrawable bg = new GradientDrawable(
            GradientDrawable.Orientation.TL_BR,
            new int[] {
                Color.rgb(55, 20, 100),
                dark,
                Color.rgb(25, 10, 45)
            }
        );
        layout.setBackground(bg);

        TextView logo = new TextView(this);
        logo.setText("T");
        logo.setTextSize(115);
        logo.setTextColor(Color.WHITE);
        logo.setGravity(Gravity.CENTER);
        logo.setTypeface(Typeface.DEFAULT_BOLD);
        logo.setShadowLayer(25, 0, 0, purple);
        layout.addView(logo);

        TextView title = new TextView(this);
        title.setText("TIRLAUNCHER");
        title.setTextSize(27);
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

        addButton("▶  ИГРАТЬ");
        addButton("🌐  СЕТЕВАЯ ИГРА");
        addButton("👤  АККАУНТ");
        addButton("⚙  НАСТРОЙКИ");

        TextView version = new TextView(this);
        version.setText("TIRLAUNCHER  •  v1.1");
        version.setTextColor(Color.LTGRAY);
        version.setTextSize(11);
        version.setGravity(Gravity.CENTER);
        layout.addView(version);

        setContentView(layout);
    }

    private void addButton(String text) {
        Button button = new Button(this);
        button.setText(text);
        button.setTextColor(Color.WHITE);
        button.setTextSize(15);
        button.setTypeface(Typeface.DEFAULT_BOLD);
        button.setAllCaps(false);

        GradientDrawable shape = new GradientDrawable();
        shape.setColor(Color.rgb(75, 35, 115));
        shape.setCornerRadius(22);
        shape.setStroke(2, purple);

        button.setBackground(shape);

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 65
            );

        params.setMargins(0, 9, 0, 9);
        layout.addView(button, params);
    }
}
