package com.example.bookmyride;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import com.example.bookmyride.data.AppRepository;

import java.util.Locale;

// Login screen: app ki pehli screen
public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // findViewById: XML se views (buttons, text boxes) ko Java mein lete hain
        EditText inputEmail = findViewById(R.id.inputEmail);
        EditText inputPassword = findViewById(R.id.inputPassword);
        Button btnLogin = findViewById(R.id.btnLogin);
        Button btnGoRegister = findViewById(R.id.btnGoRegister);

        AppRepository repo = new AppRepository(this);

        btnLogin.setOnClickListener(v -> {
            String email = inputEmail.getText().toString().trim().toLowerCase(Locale.getDefault());
            String password = inputPassword.getText().toString();

            if (email.isEmpty() || password.isEmpty()) {
                Utils.toast(this, "Email aur password dono bharo");
                return;
            }

            repo.login(email, password, user -> {
                if (user == null) {
                    Utils.toast(this, "Email ya password galat hai");
                } else {
                    AppState.currentUser = user;
                    Utils.openScreen(this, HomeActivity.class);
                }
            });
        });

        btnGoRegister.setOnClickListener(v ->
                startActivity(new Intent(this, RegisterActivity.class)));
    }
}