package com.mahmoud.azkar;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private int currentPrayerIndex = 0;
    private String[] prayerNames = {"الفجر", "الظهر", "العصر", "المغرب", "العشاء"};
    private int[] prayerTimes = {545, 1230, 1545, 1830, 2000}; // times in HHMM format
    private String[] azkar = {
        "سبحان الله",
        "الحمد لله",
        "الله أكبر",
        "لا إله إلا الله",
        "استغفر الله"
    };
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        TextView prayerText = findViewById(R.id.prayer_text);
        Button nextButton = findViewById(R.id.next_prayer_btn);
        TextView azkarText = findViewById(R.id.azkar_text);
        if (prayerText != null) {
            prayerText.setText(getString(R.string.next_prayer, prayerNames[currentPrayerIndex], prayerTimes[currentPrayerIndex]));
        }
        if (azkarText != null) {
            azkarText.setText(azkar[currentPrayerIndex % azkar.length]);
        }
        if (nextButton != null) {
            nextButton.setOnClickListener(v -> {
                currentPrayerIndex = (currentPrayerIndex + 1) % prayerNames.length;
                if (prayerText != null) {
                    prayerText.setText(getString(R.string.next_prayer, prayerNames[currentPrayerIndex], prayerTimes[currentPrayerIndex]));
                }
                if (azkarText != null) {
                    azkarText.setText(azkar[currentPrayerIndex % azkar.length]);
                }
            });
        }
    }
}
