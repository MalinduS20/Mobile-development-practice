package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class Page3Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_page3);

        // Find views
        TextView usernameTextView = findViewById(R.id.profile_username);
        TextView emailTextView = findViewById(R.id.profile_email);
        TextView passwordTextView = findViewById(R.id.profile_password);
        Button editProfileButton = findViewById(R.id.edit_profile_button);
        Button backToLoginButton = findViewById(R.id.back_to_login_button);

        // Get data from Intent
        String username = getIntent().getStringExtra("USERNAME");
        String email = getIntent().getStringExtra("EMAIL");
        String password = getIntent().getStringExtra("PASSWORD");

        // Set text for the views
        usernameTextView.setText("Username: " + username);
        emailTextView.setText("Email: " + email);
        passwordTextView.setText("Password: " + password);

        // Set click listener for "Edit Profile" button
        editProfileButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(Page3Activity.this, "Edit Profile Clicked", Toast.LENGTH_SHORT).show();
            }
        });

        // Set click listener for "Back to Login" button
        backToLoginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Page3Activity.this, MainActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
                finish();
            }
        });
    }
}
