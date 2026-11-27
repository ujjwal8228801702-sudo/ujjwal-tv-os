
package com.ujjwal.tvos;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER_VERTICAL);
        root.setPadding(60, 40, 60, 40);
        root.setBackgroundColor(Color.rgb(8, 12, 28));

        TextView title = new TextView(this);
        title.setText("UJJWAL TV OS");
        title.setTextSize(36);
        title.setTextColor(Color.WHITE);
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("YOUR ENTERTAINMENT. YOUR WORLD.");
        subtitle.setTextSize(16);
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setGravity(Gravity.CENTER);
        root.addView(subtitle);

        TextView apps = new TextView(this);
        apps.setText("\n\n   HOME       MOVIES       LIVE TV       APPS       SETTINGS");
        apps.setTextSize(20);
        apps.setTextColor(Color.WHITE);
        apps.setFocusable(true);
        apps.setPadding(20, 30, 20, 30);
        root.addView(apps);

        setContentView(root);
    }
}
