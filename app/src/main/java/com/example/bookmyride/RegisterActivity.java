package com.example.bookmyride;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import com.example.bookmyride.data.AppRepository;

import java.util.Locale;

// Register screen: naya account banao
public class RegisterActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        EditText inputName = findViewById(R.id.inputName);
        EditText inputEmail = findViewById(R.id.inputEmail);
        EditText inputMobile = findViewById(R.id.inputMobile);
        EditText inputPassword = findViewById(R.id.inputPassword);
        EditText inputConfirm = findViewById(R.id.inputConfirm);
        Button btnRegister = findViewById(R.id.btnRegister);
        Button btnBackToLogin = findViewById(R.id.btnBackToLogin);

        AppRepository repo = new AppRepository(this);

        btnRegister.setOnClickListener(v -> {
            String name = inputName.getText().toString().trim();
            String email = inputEmail.getText().toString().trim().toLowerCase(Locale.getDefault());
            String mobile = inputMobile.getText().toString().trim();
            String password = inputPassword.getText().toString();
            String confirm = inputConfirm.getText().toString();

            if (name.isEmpty() || email.isEmpty() || password.length() < 4) {
                Utils.toast(this, "Name, email aur 4+ character ka password bharo");
            } else if (!password.equals(confirm)) {
                Utils.toast(this, "Password aur Confirm Password same nahi hain");
            } else {
                repo.register(name, email, mobile, password, user -> {
                    if (user == null) {
                        Utils.toast(this, "Ye email pehle se registered hai");
                    } else {
                        AppState.currentUser = user;
                        Utils.openScreen(this, HomeActivity.class);
                    }
                });
            }
        });

        btnBackToLogin.setOnClickListener(v -> finish());
    }
}