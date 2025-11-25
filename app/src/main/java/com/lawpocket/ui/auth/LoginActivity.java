package com.lawpocket.ui.auth;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import android.app.Activity;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.lawpocket.LawPocketApp;
import com.lawpocket.R;
import com.lawpocket.data.db.User;
import com.lawpocket.data.repo.AuthRepository;
import com.lawpocket.databinding.ActivityLoginBinding;
import com.lawpocket.ui.MainActivity;

public class LoginActivity extends AppCompatActivity {
    
    private static final String TAG = "LoginActivity";
    private ActivityLoginBinding binding;
    private AuthRepository authRepository;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, "onCreate: Initializing LoginActivity");
        
        try {
            binding = ActivityLoginBinding.inflate(getLayoutInflater());
            setContentView(binding.getRoot());
            Log.d(TAG, "Layout binding successful");
            
            authRepository = LawPocketApp.getAuthRepository();
            if (authRepository == null) {
                Log.e(TAG, "AuthRepository is null - Application initialization failed");
                Toast.makeText(this, "Application initialization failed. Please restart the app.", Toast.LENGTH_LONG).show();
                finish();
                return;
            }
            Log.d(TAG, "AuthRepository obtained");
            
            setupToolbar();
            setupClickListeners();
            setupTextWatchers();
            Log.d(TAG, "Setup methods completed");
            
            // TEMPORARY: Skip login and go directly to MainActivity for testing
            Log.d(TAG, "TEMPORARY: Skipping login, going directly to MainActivity");
            startMainActivity();
            finish();
            
            // Check if user is already logged in
            /*if (authRepository.isLoggedIn()) {
                Log.d(TAG, "User already logged in, redirecting to MainActivity");
                startMainActivity();
                finish();
            } else {
                Log.d(TAG, "User not logged in, showing login screen");
            }*/
        } catch (Exception e) {
            Log.e(TAG, "Error in LoginActivity onCreate", e);
            Toast.makeText(this, "Error initializing login: " + e.getMessage(), Toast.LENGTH_LONG).show();
            finish();
        }
    }
    
    private void setupToolbar() {
        setSupportActionBar(binding.toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        binding.toolbar.setNavigationOnClickListener(v -> finish());
    }
    
    private void setupClickListeners() {
        binding.loginButton.setOnClickListener(v -> attemptLogin());
        
        binding.signUpText.setOnClickListener(v -> {
            startActivity(new Intent(this, RegisterActivity.class));
            finish();
        });
        
        binding.forgotPasswordText.setOnClickListener(v -> {
            // TODO: Implement forgot password functionality
            Toast.makeText(this, "Forgot password feature coming soon", Toast.LENGTH_SHORT).show();
        });
    }
    
    private void setupTextWatchers() {
        // Clear errors when user types
        binding.emailEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                binding.emailLayout.setError(null);
            }
            
            @Override
            public void afterTextChanged(Editable s) {}
        });
        
        binding.passwordEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                binding.passwordLayout.setError(null);
            }
            
            @Override
            public void afterTextChanged(Editable s) {}
        });
    }
    
    private void attemptLogin() {
        // Reset errors
        binding.emailLayout.setError(null);
        binding.passwordLayout.setError(null);
        
        // Get values
        String email = binding.emailEditText.getText().toString().trim();
        String password = binding.passwordEditText.getText().toString();
        
        boolean cancel = false;
        View focusView = null;
        
        // Check for valid password
        if (TextUtils.isEmpty(password)) {
            binding.passwordLayout.setError("Password is required");
            focusView = binding.passwordEditText;
            cancel = true;
        }
        
        // Check for valid email
        if (TextUtils.isEmpty(email)) {
            binding.emailLayout.setError("Email is required");
            focusView = binding.emailEditText;
            cancel = true;
        } else if (!isEmailValid(email)) {
            binding.emailLayout.setError("Invalid email address");
            focusView = binding.emailEditText;
            cancel = true;
        }
        
        if (cancel) {
            focusView.requestFocus();
        } else {
            showProgress(true);
            authRepository.login(email, password, new AuthRepository.AuthCallback() {
                @Override
                public void onSuccess(User user) {
                    showProgress(false);
                    Toast.makeText(LoginActivity.this, "Welcome back, " + user.fullName, Toast.LENGTH_SHORT).show();
                    
                    // Add a small delay to ensure session is properly saved
                    new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(() -> {
                        startMainActivity();
                        finish();
                    }, 500);
                }
                
                @Override
                public void onError(String error) {
                    showProgress(false);
                    Toast.makeText(LoginActivity.this, error, Toast.LENGTH_LONG).show();
                    binding.passwordEditText.requestFocus();
                }
            });
        }
    }
    
    private boolean isEmailValid(String email) {
        return email.contains("@") && email.contains(".");
    }
    
    private void showProgress(boolean show) {
        binding.progressBar.setVisibility(show ? View.VISIBLE : View.GONE);
        binding.loginButton.setEnabled(!show);
        binding.emailEditText.setEnabled(!show);
        binding.passwordEditText.setEnabled(!show);
    }
    
    private void startMainActivity() {
        startActivity(new Intent(this, MainActivity.class));
    }
}
