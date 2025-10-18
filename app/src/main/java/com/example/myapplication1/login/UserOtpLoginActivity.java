package com.example.myapplication1.login;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication1.R;
import com.example.myapplication1.user.UserHomeActivity;
import com.google.firebase.FirebaseException;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.PhoneAuthCredential;
import com.google.firebase.auth.PhoneAuthOptions;
import com.google.firebase.auth.PhoneAuthProvider;
import java.util.concurrent.TimeUnit;

public class UserOtpLoginActivity extends AppCompatActivity {

    private EditText etPhone;
    private Button btnSendOtp, btnResendOtp;
    private FirebaseAuth mAuth;
    private PhoneAuthProvider.ForceResendingToken resendingToken;
    private String verificationId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_otp_login);

        etPhone = findViewById(R.id.etPhone);
        btnSendOtp = findViewById(R.id.btnSendOtp);
        btnResendOtp = findViewById(R.id.btnResendOtp); // new button
        mAuth = FirebaseAuth.getInstance();

        btnSendOtp.setOnClickListener(v -> {
            String phone = etPhone.getText().toString().trim();
            if (phone.isEmpty() || phone.length() < 10) {
                Toast.makeText(this, "Enter valid phone", Toast.LENGTH_SHORT).show();
                return;
            }
            sendOtp("+91" + phone, null); // first send has no token
        });

        btnResendOtp.setOnClickListener(v -> {
            String phone = etPhone.getText().toString().trim();
            if (phone.isEmpty() || phone.length() < 10) {
                Toast.makeText(this, "Enter valid phone", Toast.LENGTH_SHORT).show();
                return;
            }
            if (resendingToken != null) {
                sendOtp("+91" + phone, resendingToken); // resend with token
            } else {
                Toast.makeText(this, "Please request OTP first", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void sendOtp(String phoneNumber, PhoneAuthProvider.ForceResendingToken token) {
        PhoneAuthOptions.Builder builder = PhoneAuthOptions.newBuilder(mAuth)
                .setPhoneNumber(phoneNumber)
                .setTimeout(60L, TimeUnit.SECONDS)
                .setActivity(this)
                .setCallbacks(new PhoneAuthProvider.OnVerificationStateChangedCallbacks() {
                    @Override
                    public void onVerificationCompleted(@NonNull PhoneAuthCredential credential) {
                        // Auto verification
                        signInWithCredential(credential);
                    }

                    @Override
                    public void onVerificationFailed(@NonNull FirebaseException e) {
                        Toast.makeText(UserOtpLoginActivity.this, "OTP send failed: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    }

                    @Override
                    public void onCodeSent(@NonNull String verId,
                                           @NonNull PhoneAuthProvider.ForceResendingToken token) {
                        super.onCodeSent(verId, token);
                        verificationId = verId;
                        resendingToken = token;
                        Toast.makeText(UserOtpLoginActivity.this, "OTP sent", Toast.LENGTH_SHORT).show();
                        Intent intent = new Intent(UserOtpLoginActivity.this, OtpVerifyActivity.class);
                        intent.putExtra("verificationId", verificationId);
                        startActivity(intent);
                    }
                });

        if (token != null) builder.setForceResendingToken(token);

        PhoneAuthProvider.verifyPhoneNumber(builder.build());
    }

    private void signInWithCredential(PhoneAuthCredential credential) {
        mAuth.signInWithCredential(credential).addOnCompleteListener(task -> {
            if (task.isSuccessful()) {
                startActivity(new Intent(this, UserHomeActivity.class));
                finish();
            } else {
                Toast.makeText(this, "Login failed", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
