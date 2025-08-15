package com.example.stupid;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class MainActivity extends AppCompatActivity {

    private TextInputEditText emailInput;
    private TextInputLayout emailLayout;
    private Button loginBtn, signupBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.log_in_page);

        // Initialize views
        emailInput = findViewById(R.id.EmailAddress);
        emailLayout = findViewById(R.id.emailLayout);
        loginBtn = findViewById(R.id.LogIn);
        signupBtn = findViewById(R.id.Signupbutton);

        // Handle Login button
        loginBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (validateEmail()) {
                    Toast.makeText(MainActivity.this, "Valid Email", Toast.LENGTH_SHORT).show();
                    // Proceed to next page after validation
                    Intent intent = new Intent(MainActivity.this, sign_up_page.class);
                    startActivity(intent);
                }
            }
        });

        // Handle Signup button
        signupBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, sign_up_page.class);
                startActivity(intent);
            }
        });
    }

    // Email validation method
    private boolean validateEmail() {
        String email = emailInput.getText().toString().trim();

        if (email.isEmpty()) {
            emailLayout.setError("Email cannot be empty");
            return false;
        } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            emailLayout.setError("Please enter a valid email address");
            return false;
        } else {
            emailLayout.setError(null); // clear error
            return true;
        }
    }
}
