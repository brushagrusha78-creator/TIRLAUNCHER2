
package com.tirlauncher;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;
import android.widget.Toast;

public class MainActivity extends Activity {

    private final int dark = Color.rgb(15, 15, 18);
    private final int gray = Color.rgb(65, 65, 72);
    private final int light = Color.rgb(210, 210, 215);

    private LinearLayout menu;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(dark);
        getWindow().setNavigationBarColor(dark);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.HORIZONTAL);
        root.setGravity(Gravity.CENTER_VERTICAL);
        root.setPadding(25, 15, 25, 15);

        GradientDrawable background = new GradientDrawable(
            GradientDrawable.Orientation.TL_BR,
            new int[] {
                Color.rgb(45, 45, 50),
                dark,
                Color.rgb(25, 25, 29)
            }
        );
        root.setBackground(background);

        LinearLayout left = new LinearLayout(this);
        left.setOrientation(LinearLayout.VERTICAL);
        left.setGravity(Gravity.CENTER);
        left.setLayoutParams(new LinearLayout.LayoutParams(
            0,
            LinearLayout.LayoutParams.MATCH_PARENT,
            1.1f
        ));

        TextView logo = new TextView(this);
        logo.setText("T");
        logo.setTextSize(170);
        logo.setTextColor(Color.argb(45, 255, 255, 255));
        logo.setTypeface(Typeface.DEFAULT_BOLD);
        logo.setGravity(Gravity.CENTER);
        left.addView(logo);

        TextView title = new TextView(this);
        title.setText("TIRLAUNCHER");
        title.setTextSize(27);
        title.setTextColor(Color.WHITE);
        title.setTypeface(Typeface.DEFAULT_BOLD);
        title.setGravity(Gravity.CENTER);
        left.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("MINECRAFT JAVA EDITION");
        subtitle.setTextSize(11);
        subtitle.setTextColor(light);
        subtitle.setGravity(Gravity.CENTER);
        left.addView(subtitle);

        root.addView(left);

        menu = new LinearLayout(this);
        menu.setOrientation(LinearLayout.VERTICAL);
        menu.setGravity(Gravity.CENTER);
        menu.setLayoutParams(new LinearLayout.LayoutParams(
            0,
            LinearLayout.LayoutParams.MATCH_PARENT,
            1.2f
        ));

        addButton("▶   ИГРАТЬ");
        addButton("📦   ВЕРСИИ");
        addButton("👤   АККАУНТ");
        addButton("🧩   МОДЫ");
        addButton("⚙   НАСТРОЙКИ");

        root.addView(menu);

        setContentView(root);
    }

    private void addButton(final String text) {
        Button button = new Button(this);

        button.setText(text);
        button.setTextColor(Color.WHITE);
        button.setTextSize(15);
        button.setTypeface(Typeface.DEFAULT_BOLD);
        button.setAllCaps(false);

        GradientDrawable shape = new GradientDrawable();
        shape.setColor(gray);
        shape.setCornerRadius(18);
        shape.setStroke(2, Color.rgb(105, 105, 115));

        button.setBackground(shape);

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                52
            );

        params.setMargins(12, 5, 12, 5);

        menu.addView(button, params);

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(
                    MainActivity.this,
                    text + " — скоро появится!",
                    Toast.LENGTH_SHORT
                ).show();
            }
        });
    }
}
