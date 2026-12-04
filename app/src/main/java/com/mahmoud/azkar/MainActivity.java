package com.mahmoud.azkar;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class MainActivity extends Activity {

    private static final String[] PRAYER_NAMES = {"الفجر", "الشروق", "الظهر", "العصر", "المغرب", "العشاء"};
    // دقائق من منتصف الليل (تقريبية - قابلة للتعديل حسب مدينتك)
    private static final int[] PRAYER_MINUTES = {300, 372, 720, 990, 1140, 1260};

    private TextView tvDate, tvNextName, tvCountdown, tvDhikr, tvCounter;
    private LinearLayout prayerContainer, tabContainer;
    private final Handler handler = new Handler();

    private final List<String[]> sections = new ArrayList<>();
    private int sectionIndex = 0;
    private int dhikrIndex = 0;
    private int count = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvDate = findViewById(R.id.tvDate);
        tvNextName = findViewById(R.id.tvNextName);
        tvCountdown = findViewById(R.id.tvCountdown);
        tvDhikr = findViewById(R.id.tvDhikr);
        tvCounter = findViewById(R.id.tvCounter);
        prayerContainer = findViewById(R.id.prayerContainer);
        tabContainer = findViewById(R.id.tabContainer);

        buildAzkar();
        buildPrayers();
        buildTabs();
        showDhikr();

        findViewById(R.id.btnCount).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                count++;
                tvCounter.setText(String.valueOf(count));
                if (count >= targetOf(currentSection())) {
                    count = 0;
                    tvCounter.setText("0");
                    nextDhikr();
                }
            }
        });

        findViewById(R.id.btnReset).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                count = 0;
                tvCounter.setText("0");
            }
        });

        handler.post(ticker);
    }

    private final Runnable ticker = new Runnable() {
        public void run() {
            updateCountdown();
            handler.postDelayed(this, 1000);
        }
    };

    private int nowMinutes() {
        Calendar c = Calendar.getInstance();
        return c.get(Calendar.HOUR_OF_DAY) * 60 + c.get(Calendar.MINUTE);
    }

    private void updateCountdown() {
        int now = nowMinutes();
        int nextIdx = -1;
        for (int i = 0; i < PRAYER_MINUTES.length; i++) {
            if (PRAYER_MINUTES[i] > now) { nextIdx = i; break; }
        }
        if (nextIdx < 0) nextIdx = 0;
        int target = PRAYER_MINUTES[nextIdx];
        int diff = target - now;
        if (diff < 0) diff += 24 * 60;
        tvNextName.setText(PRAYER_NAMES[nextIdx]);
        tvCountdown.setText(String.format(Locale.US, "%02d:%02d", diff / 60, diff % 60));
        tvDate.setText(new SimpleDateFormat("EEEE - d MMMM yyyy", new Locale("ar")).format(new Date()));
    }

    private void buildPrayers() {
        prayerContainer.removeAllViews();
        for (int i = 0; i < PRAYER_NAMES.length; i++) {
            LinearLayout row = new LinearLayout(this);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setPadding(0, 28, 0, 28);
            row.setBackgroundResource(i % 2 == 0 ? 0x00000000 : 0x14FFFFFF);

            TextView name = new TextView(this);
            name.setText(PRAYER_NAMES[i]);
            name.setTextColor(Color.parseColor("#F2F5F3"));
            name.setTextSize(17f);
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0,
                    LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
            row.addView(name, lp);

            TextView time = new TextView(this);
            time.setText(String.format(Locale.US, "%02d:%02d", PRAYER_MINUTES[i] / 60, PRAYER_MINUTES[i] % 60));
            time.setTextColor(Color.parseColor("#E8C87A"));
            time.setTextSize(17f);
            row.addView(time);

            prayerContainer.addView(row);
        }
    }

    private void buildAzkar() {
        sections.add(new String[]{
                "أمسى وأمسى الملك لله، والحمد لله، ولا إله إلا الله وحده لا شريك له",
                "اللهم بك أصبحنا وبك أمسينا وبك نحيا وبك نموت وإليك النشور",
                "رضيت بالله رباً، وبالإسلام ديناً، وبمحمد نبياً",
                "حسبي الله لا إله إلا هو عليه توكلت وهو رب العرش العظيم"
        });
        sections.add(new String[]{
                "أصبحنا وأصبح الملك لله، والحمد لله، ولا إله إلا الله وحده لا شريك له",
                "اللهم بك أصبحنا وبك أمسينا وبك نحيا وبك نموت وإليك المصير",
                "سبحان الله وبحمده عدد خلقه، ورضا نفسه، وزنة عرشه، ومداد كلماته"
        });
        sections.add(new String[]{
                "باسمك اللهم أموت وأحيا",
                "الحمد لله الذي أطعمنا وسقانا وكفانا وآوانا، فكم ممن لا كافي له ولا مؤوي",
                "سبحان الله ثلاثاً وثلاثين، والحمد لله ثلاثاً وثلاثين، والله أكبر ثلاثاً وثلاثين"
        });
        sections.add(new String[]{
                "الحمد لله الذي أحيانا بعدما أماتنا وإليه النشور",
                "لا إله إلا الله وحده لا شريك له، له الملك وله الحمد وهو على كل شيء قدير",
                "اللهم إني أسألك العفو والعافية في الدنيا والآخرة"
        });
    }

    private String[] sectionNames() { return new String[]{"أذكار المساء", "أذكار الصباح", "أذكار النوم", "أذكار الاستيقاظ"}; }

    private int targetOf(String[] s) { return 3; }

    private String[] currentSection() { return sections.get(sectionIndex); }

    private void buildTabs() {
        tabContainer.removeAllViews();
        String[] names = sectionNames();
        for (int i = 0; i < names.length; i++) {
            TextView t = new TextView(this);
            t.setText(names[i]);
            t.setTextSize(12f);
            t.setPadding(18, 14, 18, 14);
            t.setTextColor(Color.parseColor(i == sectionIndex ? "#0E1A17" : "#9BB8AE"));
            t.setBackgroundResource(i == sectionIndex ? 0xFFE8C87A.toInt() : 0xFF16261F.toInt());
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0,
                    LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
            lp.rightMargin = 8;
            t.setGravity(Gravity.CENTER);
            final int idx = i;
            t.setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) {
                    sectionIndex = idx;
                    dhikrIndex = 0;
                    count = 0;
                    tvCounter.setText("0");
                    buildTabs();
                    showDhikr();
                }
            });
            tabContainer.addView(t, lp);
        }
    }

    private void showDhikr() {
        String[] list = currentSection();
        if (dhikrIndex >= list.length) dhikrIndex = 0;
        tvDhikr.setText(list[dhikrIndex]);
    }

    private void nextDhikr() {
        dhikrIndex++;
        showDhikr();
    }

    @Override
    protected void onDestroy() {
        handler.removeCallbacks(ticker);
        super.onDestroy();
    }
}
