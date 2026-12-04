package com.mahmoud.azkar;

import android.app.Activity;
import android.os.Bundle;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_main);
        } catch (Throwable t) {
            // لو الليّاوت فيه مشكلة، اعرض نص بسيط بدل ما التطبيق يقفل
            android.widget.TextView tv = new android.widget.TextView(this);
            tv.setText(R.string.app_name);
            setContentView(tv);
        }
    }
}
