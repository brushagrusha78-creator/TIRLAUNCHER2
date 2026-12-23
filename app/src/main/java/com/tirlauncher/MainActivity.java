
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

    private final int purple = Color.rgb(145, 65, 255);
    private final int dark = Color.rgb(18, 12, 30);

    private LinearLayout root;
    private LinearLayout menu;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(Color.rgb(25, 15, 40));
        getWindow().setNavigationBarColor(dark);

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.HORIZONTAL);
        root.setGravity(Gravity.CENTER_VERTICAL);
        root.setPadding(35, 20, 35, 20);

        GradientDrawable bg = new GradientDrawable(
            GradientDrawable.Orientation.TL_BR,
            new int[] {
                Color.rgb(55, 20, 100),
                dark,
                Color.rgb(25, 10, 45)
            }
        );
        root.setBackground(bg);

        LinearLayout left = new LinearLayout(this);
        left.setOrientation(LinearLayout.VERTICAL);
        left.setGravity(Gravity.CENTER);
        left.setLayoutParams(new LinearLayout.LayoutParams(
            0, LinearLayout.LayoutParams.MATCH_PARENT, 1
        ));

        TextView logo = new TextView(this);
        logo.setText("T");
        logo.setTextSize(115);
        logo.setTextColor(Color.WHITE);
        logo.setGravity(Gravity.CENTER);
        logo.setTypeface(Typeface.DEFAULT_BOLD);
        logo.setShadowLayer(25, 0, 0, purple);
        left.addView(logo);

        TextView title = new TextView(this);
        title.setText("TIRLAUNCHER");
        title.setTextSize(25);
        title.setTextColor(Color.WHITE);
        title.setTypeface(Typeface.DEFAULT_BOLD);
        title.setGravity(Gravity.CENTER);
        left.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("MINECRAFT JAVA EDITION");
        subtitle.setTextSize(11);
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setGravity(Gravity.CENTER);
        left.addView(subtitle);

        TextView version = new TextView(this);
        version.setText("TIRLAUNCHER  •  v1.1");
        version.setTextColor(Color.LTGRAY);
        version.setTextSize(11);
        version.setGravity(Gravity.CENTER);

        LinearLayout.LayoutParams vp = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        );
        vp.topMargin = 25;
        left.addView(version, vp);

        root.addView(left);

        menu = new LinearLayout(this);
        menu.setOrientation(LinearLayout.VERTICAL);
        menu.setGravity(Gravity.CENTER);
        menu.setLayoutParams(new LinearLayout.LayoutParams(
            0, LinearLayout.LayoutParams.MATCH_PARENT, 1.2f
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
        shape.setColor(Color.rgb(75, 35, 115));
        shape.setCornerRadius(22);
        shape.setStroke(2, purple);
        button.setBackground(shape);

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 58
            );
        params.setMargins(12, 6, 12, 6);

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
