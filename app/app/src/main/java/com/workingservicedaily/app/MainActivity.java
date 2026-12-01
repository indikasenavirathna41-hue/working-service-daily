
package com.workingservicedaily.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(30, 50, 30, 30);
        layout.setGravity(Gravity.CENTER_HORIZONTAL);
        layout.setBackgroundColor(Color.WHITE);

        TextView title = new TextView(this);
        title.setText("Working Service Daily");
        title.setTextSize(27);
        title.setTextColor(Color.rgb(20, 70, 130));
        title.setGravity(Gravity.CENTER);
        layout.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("දෛනික රැකියා සහ සේවා අවස්ථා");
        subtitle.setTextSize(18);
        subtitle.setTextColor(Color.BLACK);
        subtitle.setPadding(0, 25, 0, 25);
        layout.addView(subtitle);

        Button worker = new Button(this);
        worker.setText("සේවක ලියාපදිංචිය");
        layout.addView(worker);

        Button employer = new Button(this);
        employer.setText("සේවාදායක ලියාපදිංචිය");
        layout.addView(employer);

        Button jobs = new Button(this);
        jobs.setText("රැකියා දැන්වීම්");
        layout.addView(jobs);

        setContentView(layout);
    }
}
