package com.example.stupid;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class sign_up_page extends AppCompatActivity {

    Button btnGoBack, btnSignUp;
    TextInputEditText fullNameInput, emailInput, passwordInput;
    TextInputLayout fullNameLayout, emailLayout, passwordLayout;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sign_up_page);

        // Fix padding for system bars
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Find views from XML (IDs must match XML)
        btnGoBack = findViewById(R.id.GoBackButton);
        btnSignUp = findViewById(R.id.SignUpbutton2);

        fullNameInput = findViewById(R.id.Fullname);
        fullNameLayout = findViewById(R.id.FullNameLayout);

        emailInput = findViewById(R.id.EmailAddress1);
        emailLayout = findViewById(R.id.emailLayout1);

        passwordInput = findViewById(R.id.Password1);
        passwordLayout = findViewById(R.id.passwordLayout1);

        // Go Back button click
        btnGoBack.setOnClickListener(v -> {
            Intent intent = new Intent(sign_up_page.this, MainActivity.class);
            startActivity(intent);
            finish();
        });

        // Sign Up button click with validation
        btnSignUp.setOnClickListener(v -> {
            String fullName = fullNameInput.getText() != null ? fullNameInput.getText().toString().trim() : "";
            String email = emailInput.getText() != null ? emailInput.getText().toString().trim() : "";
            String password = passwordInput.getText() != null ? passwordInput.getText().toString().trim() : "";

            boolean valid = true;

            // Validate full name
            if (fullName.isEmpty()) {
                fullNameLayout.setError("Please enter your full name");
                valid = false;
            } else {
                fullNameLayout.setError(null);
            }

            // Validate email
            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                emailLayout.setError("Please enter a valid email address");
                valid = false;
            } else {
                emailLayout.setError(null);
            }

            // Validate password length
            if (password.length() < 8) {
                passwordLayout.setError("Password must be at least 8 characters");
                valid = false;
            } else {
                passwordLayout.setError(null);
            }

            // If valid, proceed with sign-up logic
            if (valid) {
                // Example: show success message
                Toast.makeText(sign_up_page.this, "Sign Up Successful!", Toast.LENGTH_SHORT).show();

                // TODO: Replace with Firebase or database sign-up
            }
        });
    }
}


