package com.techcare.services.activities;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.app.AppCompatActivity;
import com.techcare.services.R;
import com.techcare.services.utils.SharedPreferencesManager;

public class SplashActivity extends AppCompatActivity {
    private static final long SPLASH_DELAY = 2000; // 2 seconds

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
            @Override
            public void run() {
                SharedPreferencesManager prefsManager = SharedPreferencesManager.getInstance(SplashActivity.this);

                Intent intent;
                if (prefsManager.isLoggedIn()) {
                    // User is logged in, go to MainActivity
                    intent = new Intent(SplashActivity.this, MainActivity.class);
                } else if (prefsManager.isFirstTime()) {
                    // First time user, go to WelcomeActivity
                    prefsManager.setFirstTime(false);
                    intent = new Intent(SplashActivity.this, WelcomeActivity.class);
                } else {
                    // Returning user but not logged in, go to LoginRegisterActivity
                    intent = new Intent(SplashActivity.this, LoginRegisterActivity.class);
                }

                startActivity(intent);
                finish();
            }
        }, SPLASH_DELAY);
    }
}
