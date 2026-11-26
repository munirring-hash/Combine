
package com.combine.codm;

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

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(25, 25, 25, 25);
        layout.setBackgroundColor(Color.rgb(10, 10, 18));

        TextView logo = new TextView(this);
        logo.setText("COMBINE");
        logo.setTextSize(36);
        logo.setTextColor(Color.rgb(0, 170, 255));
        logo.setGravity(Gravity.CENTER);
        logo.setPadding(0, 20, 0, 20);

        TextView welcome = new TextView(this);
        welcome.setText("WELCOME TO CODM COMMUNITY");
        welcome.setTextSize(17);
        welcome.setTextColor(Color.WHITE);
        welcome.setGravity(Gravity.CENTER);

        TextView description = new TextView(this);
        description.setText("Connect • Compete • Conquer");
        description.setTextSize(14);
        description.setTextColor(Color.YELLOW);
        description.setGravity(Gravity.CENTER);
        description.setPadding(0, 20, 0, 20);

        layout.addView(logo);
        layout.addView(welcome);
        layout.addView(description);

        setContentView(layout);
    }
}
