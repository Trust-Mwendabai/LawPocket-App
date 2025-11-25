package com.lawpocket.ui.auth;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.lawpocket.LawPocketApp;
import com.lawpocket.R;
import com.lawpocket.data.db.User;
import com.lawpocket.data.repo.AuthRepository;
import com.lawpocket.databinding.ActivityRegisterBinding;
import com.lawpocket.ui.MainActivity;

public class RegisterActivity extends AppCompatActivity {
    
    private ActivityRegisterBinding binding;
    private AuthRepository authRepository;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            binding = ActivityRegisterBinding.inflate(getLayoutInflater());
            setContentView(binding.getRoot());
            
            authRepository = LawPocketApp.getAuthRepository();
            if (authRepository == null) {
                android.util.Log.e("RegisterActivity", "AuthRepository is null");
                Toast.makeText(this, "Application initialization failed. Please restart the app.", Toast.LENGTH_LONG).show();
                finish();
                return;
            }
            
            setupToolbar();
            setupClickListeners();
            setupTextWatchers();
        } catch (Exception e) {
            android.util.Log.e("RegisterActivity", "Error in onCreate", e);
            Toast.makeText(this, "Error initializing registration: " + e.getMessage(), Toast.LENGTH_LONG).show();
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
        binding.registerButton.setOnClickListener(v -> attemptRegister());
        
        binding.loginText.setOnClickListener(v -> {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });
    }
    
    private void setupTextWatchers() {
        // Clear errors when user types
        TextWatcher clearErrorWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                TextInputLayout parent = null;
                if (binding.fullNameEditText.isFocused()) {
                    parent = binding.fullNameLayout;
                } else if (binding.emailEditText.isFocused()) {
                    parent = binding.emailLayout;
                } else if (binding.passwordEditText.isFocused()) {
                    parent = binding.passwordLayout;
                } else if (binding.confirmPasswordEditText.isFocused()) {
                    parent = binding.confirmPasswordLayout;
                }
                
                if (parent != null) {
                    parent.setError(null);
                }
            }
            
            @Override
            public void afterTextChanged(Editable s) {}
        };
        
        binding.fullNameEditText.addTextChangedListener(clearErrorWatcher);
        binding.emailEditText.addTextChangedListener(clearErrorWatcher);
        binding.passwordEditText.addTextChangedListener(clearErrorWatcher);
        binding.confirmPasswordEditText.addTextChangedListener(clearErrorWatcher);
    }
    
    private void attemptRegister() {
        // Reset errors
        binding.fullNameLayout.setError(null);
        binding.emailLayout.setError(null);
        binding.passwordLayout.setError(null);
        binding.confirmPasswordLayout.setError(null);
        
        // Get values
        String fullName = binding.fullNameEditText.getText().toString().trim();
        String email = binding.emailEditText.getText().toString().trim();
        String password = binding.passwordEditText.getText().toString();
        String confirmPassword = binding.confirmPasswordEditText.getText().toString();
        String lawFirm = binding.lawFirmEditText.getText().toString().trim();
        String phone = binding.phoneEditText.getText().toString().trim();
        
        boolean cancel = false;
        View focusView = null;
        
        // Check if passwords match
        if (!TextUtils.isEmpty(password) && !password.equals(confirmPassword)) {
            binding.confirmPasswordLayout.setError("Passwords do not match");
            focusView = binding.confirmPasswordEditText;
            cancel = true;
        }
        
        // Check for valid password
        if (TextUtils.isEmpty(password)) {
            binding.passwordLayout.setError("Password is required");
            focusView = binding.passwordEditText;
            cancel = true;
        } else if (password.length() < 6) {
            binding.passwordLayout.setError("Password must be at least 6 characters");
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
        
        // Check for valid name
        if (TextUtils.isEmpty(fullName)) {
            binding.fullNameLayout.setError("Full name is required");
            focusView = binding.fullNameEditText;
            cancel = true;
        }
        
        if (cancel) {
            focusView.requestFocus();
        } else {
            showProgress(true);
            authRepository.register(email, password, fullName, lawFirm, phone, new AuthRepository.AuthCallback() {
                @Override
                public void onSuccess(User user) {
                    showProgress(false);
                    Toast.makeText(RegisterActivity.this, "Account created successfully!", Toast.LENGTH_SHORT).show();
                    
                    // Auto-login after successful registration
                    authRepository.login(email, password, new AuthRepository.AuthCallback() {
                        @Override
                        public void onSuccess(User loggedInUser) {
                            // Add a small delay to ensure session is properly saved
                            new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(() -> {
                                startMainActivity();
                                finish();
                            }, 500);
                        }
                        
                        @Override
                        public void onError(String error) {
                            // Registration succeeded but login failed, go to login screen
                            startActivity(new Intent(RegisterActivity.this, LoginActivity.class));
                            finish();
                        }
                    });
                }
                
                @Override
                public void onError(String error) {
                    showProgress(false);
                    Toast.makeText(RegisterActivity.this, error, Toast.LENGTH_LONG).show();
                    binding.emailEditText.requestFocus();
                }
            });
        }
    }
    
    private boolean isEmailValid(String email) {
        return email.contains("@") && email.contains(".");
    }
    
    private void showProgress(boolean show) {
        binding.progressBar.setVisibility(show ? View.VISIBLE : View.GONE);
        binding.registerButton.setEnabled(!show);
        binding.fullNameEditText.setEnabled(!show);
        binding.emailEditText.setEnabled(!show);
        binding.passwordEditText.setEnabled(!show);
        binding.confirmPasswordEditText.setEnabled(!show);
        binding.lawFirmEditText.setEnabled(!show);
        binding.phoneEditText.setEnabled(!show);
    }
    
    private void startMainActivity() {
        startActivity(new Intent(this, MainActivity.class));
    }
}
