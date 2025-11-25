package com.lawpocket.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.lawpocket.R;

public class TestActivity extends AppCompatActivity {
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Create a simple layout programmatically to avoid any layout issues
        TextView textView = new TextView(this);
        textView.setText("LawPocket - Test Activity\nApp is working!");
        textView.setTextSize(20);
        textView.setPadding(50, 100, 50, 50);
        
        Button goToLoginButton = new Button(this);
        goToLoginButton.setText("Go to Login");
        goToLoginButton.setOnClickListener(v -> {
            startActivity(new Intent(this, com.lawpocket.ui.auth.LoginActivity.class));
            finish();
        });
        
        // Simple vertical layout
        android.widget.LinearLayout layout = new android.widget.LinearLayout(this);
        layout.setOrientation(android.widget.LinearLayout.VERTICAL);
        layout.addView(textView);
        layout.addView(goToLoginButton);
        
        setContentView(layout);
    }
}
