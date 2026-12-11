package com.example.bookmyride;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

// Live train status: train number dalo, status dikhega (abhi dummy data)
public class LiveStatusActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_live_status);

        EditText inputTrainNo = findViewById(R.id.inputTrainNo);
        Button btnCheck = findViewById(R.id.btnCheck);
        TextView txtResult = findViewById(R.id.txtResult);
        Button btnBack = findViewById(R.id.btnBack);

        btnCheck.setOnClickListener(v -> {
            String trainNo = inputTrainNo.getText().toString().trim();
            DummyData.LiveStatus s = DummyData.findLiveStatus(trainNo);

            if (s == null) {
                txtResult.setText("Ye train number nahi mila");
            } else {
                String delay = s.delayMinutes == 0 ? "On time" : s.delayMinutes + " min late";
                txtResult.setText(
                        s.trainName + "\n"
                                + "Current station: " + s.currentStation + "\n"
                                + "Next station: " + s.nextStation + "\n"
                                + "Status: " + delay + "\n"
                                + "ETA at next station: " + s.eta);
            }
        });

        btnBack.setOnClickListener(v -> finish());
    }
}