package com.example.myapplication1.login;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication1.R;
import com.example.myapplication1.admin.AdminDashboardActivity;
import com.example.myapplication1.user.UserHomeActivity;
import com.google.firebase.auth.FirebaseAuth;

public class LoginSelectionActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Check if user is already logged in
        if (FirebaseAuth.getInstance().getCurrentUser() != null) {
            // User is logged in, go to UserHomeActivity
            startActivity(new Intent(this, UserHomeActivity.class));
            finish();
            return;
        }

        // TODO: Check if admin is logged in (example using SharedPreferences)
        boolean isAdminLoggedIn = getSharedPreferences("APP_PREFS", MODE_PRIVATE)
                .getBoolean("ADMIN_LOGGED_IN", false);

        if (isAdminLoggedIn) {
            startActivity(new Intent(this, AdminDashboardActivity.class));
            finish();
            return;
        }
        setContentView(R.layout.activity_login_selection);

        findViewById(R.id.btnAdmin).setOnClickListener(v ->
                startActivity(new Intent(this, AdminLoginActivity.class)));

        findViewById(R.id.btnUser).setOnClickListener(v ->
                startActivity(new Intent(this, UserOtpLoginActivity.class)));
    }
}
