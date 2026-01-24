package com.tpipay.hrportal;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

public class SplashActivity extends AppCompatActivity {

    private ViewPager2 viewPager;
    private ProgressBar progressBar;
    private TextView btnNext, btnSkip;
    private LinearLayout indicatorLayout;

    private View[] indicators;
    private int currentPage = 0;
    private final int TOTAL_PAGES = 4;

    private Handler handler;
    private Runnable slideRunnable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        // Views
        viewPager = findViewById(R.id.viewPager);
        progressBar = findViewById(R.id.progressBar);
        btnNext = findViewById(R.id.btnNext);
        btnSkip = findViewById(R.id.btnSkip);
        indicatorLayout = findViewById(R.id.indicatorLayout);

        // ViewPager
        viewPager.setAdapter(new SplashPagerAdapter());
        progressBar.setMax(TOTAL_PAGES);

        setupIndicators(TOTAL_PAGES);
        setCurrentIndicator(0);
        progressBar.setProgress(1);

        // Handler
        handler = new Handler(Looper.getMainLooper());
        slideRunnable = () -> {
            if (currentPage < TOTAL_PAGES - 1) {
                viewPager.setCurrentItem(currentPage + 1, true);
            } else {
                moveNext();
            }
        };

        handler.postDelayed(slideRunnable, 1500);

        // Page Change Listener
        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                currentPage = position;
                progressBar.setProgress(position + 1);
                setCurrentIndicator(position);

                btnNext.setText(
                        position == TOTAL_PAGES - 1 ? "Sign In" : "Next"
                );

                handler.removeCallbacks(slideRunnable);
                handler.postDelayed(slideRunnable, 1500);
            }
        });

        // Next Button
        btnNext.setOnClickListener(v -> {
            if (currentPage < TOTAL_PAGES - 1) {
                viewPager.setCurrentItem(currentPage + 1, true);
            } else {
                moveNext();
            }
        });

        // Skip Button
        btnSkip.setOnClickListener(v -> moveNext());
    }

    // ---------------- INDICATOR ----------------

    private void setupIndicators(int count) {
        indicators = new View[count];
        indicatorLayout.removeAllViews();

        for (int i = 0; i < count; i++) {
            View view = new View(this);
            LinearLayout.LayoutParams params =
                    new LinearLayout.LayoutParams(24, 4);
            params.setMargins(8, 0, 8, 0);
            view.setLayoutParams(params);
            view.setBackgroundResource(R.drawable.indicator_inactive);
            indicatorLayout.addView(view);
            indicators[i] = view;
        }
    }

    private void setCurrentIndicator(int index) {
        for (int i = 0; i < indicators.length; i++) {
            indicators[i].setBackgroundResource(
                    i == index
                            ? R.drawable.indicator_active
                            : R.drawable.indicator_inactive
            );
        }
    }

    // ---------------- NAVIGATION ----------------

    private void moveNext() {
        handler.removeCallbacks(slideRunnable);

        String token = getSharedPreferences("APP_PREF", MODE_PRIVATE)
                .getString("token", null);

        if (token != null && !token.isEmpty()) {
            startActivity(new Intent(this, HomeActivity.class));
        } else {
            startActivity(new Intent(this, MainActivity.class));
        }
        finish();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacks(slideRunnable);
    }
}
