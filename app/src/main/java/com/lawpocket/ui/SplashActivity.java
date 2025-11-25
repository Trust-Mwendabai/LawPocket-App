package com.lawpocket.ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import androidx.appcompat.app.AppCompatActivity;

import com.lawpocket.LawPocketApp;
import com.lawpocket.R;
import com.lawpocket.data.repo.AuthRepository;
import com.lawpocket.ui.auth.LoginActivity;

public class SplashActivity extends AppCompatActivity {
    
    private static final long SPLASH_DELAY = 1000; // 1 second
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        try {
            // Simple splash screen with app logo
            setContentView(R.layout.activity_splash);
            
            // Check authentication after splash delay
            new Handler(Looper.getMainLooper()).postDelayed(() -> {
                try {
                    AuthRepository authRepository = LawPocketApp.getAuthRepository();
                    
                    if (authRepository.isLoggedIn()) {
                        // User is logged in, go to main app
                        startActivity(new Intent(this, MainActivity.class));
                    } else {
                        // User not logged in, go to login
                        startActivity(new Intent(this, LoginActivity.class));
                    }
                    
                    finish();
                } catch (Exception e) {
                    // If there's any error, default to login screen
                    startActivity(new Intent(this, LoginActivity.class));
                    finish();
                }
            }, SPLASH_DELAY);
        } catch (Exception e) {
            // If setContentView fails, go directly to login
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        }
    }
}
