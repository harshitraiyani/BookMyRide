package com.example.bookmyride;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.bookmyride.data.PassengerEntity;

// Passenger details screen
public class PassengerActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_passenger);

        TextView txtTripInfo = findViewById(R.id.txtTripInfo);
        EditText inputName = findViewById(R.id.inputName);
        EditText inputAge = findViewById(R.id.inputAge);
        RadioGroup genderGroup = findViewById(R.id.genderGroup);
        EditText inputPhone = findViewById(R.id.inputPhone);
        EditText inputEmail = findViewById(R.id.inputEmail);
        Button btnProceed = findViewById(R.id.btnProceed);
        Button btnBack = findViewById(R.id.btnBack);

        DummyData.Trip trip = AppState.selectedTrip;
        if (trip != null) {
            txtTripInfo.setText(trip.name + " | " + trip.departure);
        }

        btnProceed.setOnClickListener(v -> {
            String name = inputName.getText().toString().trim();
            String ageText = inputAge.getText().toString().trim();
            String phone = inputPhone.getText().toString().trim();
            String email = inputEmail.getText().toString().trim();

            // Kaun sa gender select hai
            RadioButton selected = findViewById(genderGroup.getCheckedRadioButtonId());
            String gender = selected != null ? selected.getText().toString() : "Male";

            if (name.isEmpty() || !ageText.matches("\\d{1,3}") || phone.length() < 10) {
                Utils.toast(this, "Name, age aur 10 digit ka phone number bharo");
                return;
            }

            PassengerEntity passenger = new PassengerEntity();
            passenger.name = name;
            passenger.age = Integer.parseInt(ageText);
            passenger.gender = gender;
            passenger.phone = phone;
            passenger.email = email;
            AppState.passenger = passenger;

            startActivity(new Intent(this, PaymentActivity.class));
        });

        btnBack.setOnClickListener(v -> finish());
    }
}