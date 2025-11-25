package com.lawpocket.ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;

import com.lawpocket.R;
import com.lawpocket.ui.auth.LoginActivity;

public class SimpleSplashActivity extends AppCompatActivity {
    private static final String TAG = "SplashActivity";
    private static final long SPLASH_DELAY = 1000; // 1 second
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, "SimpleSplashActivity onCreate started");
        
        try {
            // Simple splash screen with app logo
            Log.d(TAG, "Setting content view...");
            setContentView(R.layout.activity_splash);
            Log.d(TAG, "Content view set successfully");
            
            // Check authentication after splash delay
            Log.d(TAG, "Starting splash delay...");
            new Handler(Looper.getMainLooper()).postDelayed(() -> {
                try {
                    Log.d(TAG, "Splash delay finished, navigating to login");
                    // For now, always go to login screen
                    startActivity(new Intent(this, LoginActivity.class));
                    Log.d(TAG, "LoginActivity started successfully");
                    finish();
                } catch (Exception e) {
                    Log.e(TAG, "Error starting LoginActivity", e);
                    // If even this fails, just finish
                    finish();
                }
            }, SPLASH_DELAY);
            
        } catch (Exception e) {
            Log.e(TAG, "Error in SimpleSplashActivity onCreate", e);
            // If setContentView fails, go directly to login
            try {
                Log.d(TAG, "Attempting fallback to LoginActivity");
                startActivity(new Intent(this, LoginActivity.class));
                finish();
            } catch (Exception ex) {
                Log.e(TAG, "Fallback also failed", ex);
                finish();
            }
        }
    }
    
    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "SimpleSplashActivity onDestroy");
    }
}
