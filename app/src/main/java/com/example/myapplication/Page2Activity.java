package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class Page2Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_page2);

        TextView welcomeTextView = findViewById(R.id.welcome_text);
        TextView emailTextView = findViewById(R.id.email_text);
        Button profileButton = findViewById(R.id.profile_button);

        // Get data from Intent
        String username = getIntent().getStringExtra("USERNAME");
        String password = getIntent().getStringExtra("PASSWORD");
        String email = getIntent().getStringExtra("EMAIL");

        // Set the text for the views
        welcomeTextView.setText("Welcome, " + username);
        emailTextView.setText("Email: " + email);

        profileButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Display Toast message
                Toast.makeText(Page2Activity.this, "You are on Profile Page", Toast.LENGTH_SHORT).show();

                // Create intent for Page 3
                Intent intent = new Intent(Page2Activity.this, Page3Activity.class);
                intent.putExtra("USERNAME", username);
                intent.putExtra("PASSWORD", password);
                intent.putExtra("EMAIL", email);
                startActivity(intent);
            }
        });
    }
}
