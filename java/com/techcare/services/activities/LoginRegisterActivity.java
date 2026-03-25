package com.techcare.services.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.techcare.services.R;
import com.techcare.services.database.DatabaseHelper;
import com.techcare.services.models.User;
import com.techcare.services.utils.SharedPreferencesManager;
import com.techcare.services.utils.ValidationUtils;
import java.util.Calendar;

public class LoginRegisterActivity extends AppCompatActivity {

    private RadioGroup toggleGroup;
    private EditText etEmailPhone, etPassword;
    private Button btnSubmit;
    private DatabaseHelper dbHelper;
    private SharedPreferencesManager prefsManager;
    private boolean isLoginMode = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login_register);

        dbHelper = new DatabaseHelper(this);
        prefsManager = SharedPreferencesManager.getInstance(this);

        toggleGroup = findViewById(R.id.toggleGroup);
        etEmailPhone = findViewById(R.id.etEmailPhone);
        etPassword = findViewById(R.id.etPassword);
        btnSubmit = findViewById(R.id.btnSubmit);

        // Check if we should show register tab
        boolean showRegister = getIntent().getBooleanExtra("show_register", false);
        if (showRegister) {
            toggleGroup.check(R.id.rbRegister);
            isLoginMode = false;
            btnSubmit.setText(R.string.create_account);
        }

        toggleGroup.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.rbLogin) {
                isLoginMode = true;
                btnSubmit.setText(R.string.log_in);
            } else {
                isLoginMode = false;
                btnSubmit.setText(R.string.create_account);
            }
        });

        btnSubmit.setOnClickListener(v -> {
            if (isLoginMode) {
                handleLogin();
            } else {
                handleRegister();
            }
        });

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
    }

    private void handleLogin() {
        String emailPhone = etEmailPhone.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if (emailPhone.isEmpty()) {
            etEmailPhone.setError("Email or phone required");
            return;
        }

        if (password.isEmpty()) {
            etPassword.setError("Password required");
            return;
        }

        User user = dbHelper.getUserByEmailOrPhone(emailPhone);
        if (user != null && user.getPassword().equals(password)) {
            // Login successful
            prefsManager.saveUserSession(user.getId(), user.getName(), user.getEmail());

            Intent intent = new Intent(this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        } else {
            Toast.makeText(this, "Invalid credentials", Toast.LENGTH_SHORT).show();
        }
    }

    private void handleRegister() {
        String emailPhone = etEmailPhone.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if (!ValidationUtils.isValidEmailOrPhone(emailPhone)) {
            etEmailPhone.setError("Enter valid email or phone");
            return;
        }

        if (!ValidationUtils.isValidPassword(password)) {
            etPassword.setError("Password must be at least 6 characters");
            return;
        }

        // Check if user already exists
        User existingUser = dbHelper.getUserByEmailOrPhone(emailPhone);
        if (existingUser != null) {
            Toast.makeText(this, "User already exists. Please login.", Toast.LENGTH_SHORT).show();
            return;
        }

        // Create new user
        User newUser = new User();
        newUser.setEmail(ValidationUtils.isValidEmail(emailPhone) ? emailPhone : "");
        newUser.setPhone(ValidationUtils.isValidPhone(emailPhone) ? emailPhone : "");
        newUser.setPassword(password);
        newUser.setName("User"); // Default name
        newUser.setMemberSince(String.valueOf(Calendar.getInstance().get(Calendar.YEAR)));
        newUser.setPremium(false);

        long userId = dbHelper.addUser(newUser);
        if (userId > 0) {
            prefsManager.saveUserSession((int) userId, newUser.getName(), newUser.getEmail());

            Toast.makeText(this, "Account created successfully!", Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        } else {
            Toast.makeText(this, "Registration failed. Try again.", Toast.LENGTH_SHORT).show();
        }
    }
}
