package com.behindthedarksea.borealis;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(28, 36, 28, 36);
        root.setBackgroundColor(Color.rgb(245, 247, 255));

        TextView title = new TextView(this);
        title.setText("BOREALIS");
        title.setTextSize(30);
        title.setTextColor(Color.rgb(48, 57, 104));
        title.setGravity(Gravity.CENTER);
        title.setTypeface(null, 1);

        TextView info = new TextView(this);
        info.setText("Dynamic Icon Pack • Preview 0.1.0\n\nالنسخة التأسيسية قيد التطوير. سيتم اختبار توافق الأيقونات مع Smart Launcher على Realme 10 قبل إضافة أدوات تخصيص الألوان والحواف.");
        info.setTextSize(16);
        info.setTextColor(Color.rgb(44, 49, 70));
        info.setGravity(Gravity.CENTER);
        info.setPadding(0, 24, 0, 0);
        root.addView(title);
        root.addView(info);
        setContentView(root);
    }
}
