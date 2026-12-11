package com.example.bookmyride;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

// Home screen: Train/Bus toggle, From, To, Date aur Search
public class HomeActivity extends AppCompatActivity {

    private Button btnTrain;
    private Button btnBus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        TextView txtHi = findViewById(R.id.txtHi);
        btnTrain = findViewById(R.id.btnTrain);
        btnBus = findViewById(R.id.btnBus);
        EditText inputFrom = findViewById(R.id.inputFrom);
        EditText inputTo = findViewById(R.id.inputTo);
        EditText inputDate = findViewById(R.id.inputDate);
        Button btnSearch = findViewById(R.id.btnSearch);
        Button btnMyBookings = findViewById(R.id.btnMyBookings);
        Button btnLive = findViewById(R.id.btnLive);
        Button btnLogout = findViewById(R.id.btnLogout);

        txtHi.setText("Hi " + AppState.currentUser.name);
        inputFrom.setText(AppState.fromCity);
        inputTo.setText(AppState.toCity);
        inputDate.setText(AppState.travelDate);
        updateTypeButtons();

        btnTrain.setOnClickListener(v -> {
            AppState.searchType = "TRAIN";
            updateTypeButtons();
        });

        btnBus.setOnClickListener(v -> {
            AppState.searchType = "BUS";
            updateTypeButtons();
        });

        btnSearch.setOnClickListener(v -> {
            String from = inputFrom.getText().toString().trim();
            String to = inputTo.getText().toString().trim();

            if (from.isEmpty() || to.isEmpty()) {
                Utils.toast(this, "From aur To dono bharo");
                return;
            }

            // Search values save karo, phir results screen kholo
            AppState.fromCity = from;
            AppState.toCity = to;
            AppState.travelDate = inputDate.getText().toString().trim();
            startActivity(new Intent(this, ResultsActivity.class));
        });

        btnMyBookings.setOnClickListener(v ->
                startActivity(new Intent(this, MyBookingsActivity.class)));

        btnLive.setOnClickListener(v ->
                startActivity(new Intent(this, LiveStatusActivity.class)));

        btnLogout.setOnClickListener(v -> {
            AppState.logout();
            Utils.openScreen(this, LoginActivity.class);
        });
    }

    // Jo type selected hai uske button par ✔ lagao
    private void updateTypeButtons() {
        boolean isTrain = AppState.searchType.equals("TRAIN");
        btnTrain.setText(isTrain ? "✔ Train" : "Train");
        btnBus.setText(isTrain ? "Bus" : "✔ Bus");
    }
}