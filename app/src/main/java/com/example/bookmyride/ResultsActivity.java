package com.example.bookmyride;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

// Results screen: search ke result list mein dikhata hai
public class ResultsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_results);

        TextView txtRoute = findViewById(R.id.txtRoute);
        TextView txtDate = findViewById(R.id.txtDate);
        TextView txtEmpty = findViewById(R.id.txtEmpty);
        RecyclerView rvTrips = findViewById(R.id.rvTrips);
        Button btnBack = findViewById(R.id.btnBack);

        txtRoute.setText(AppState.fromCity + " → " + AppState.toCity);
        txtDate.setText("Date: " + AppState.travelDate);

        List<DummyData.Trip> trips =
                DummyData.searchTrips(AppState.searchType, AppState.fromCity, AppState.toCity);
        txtEmpty.setVisibility(trips.isEmpty() ? View.VISIBLE : View.GONE);

        // RecyclerView ko list dikhane ke liye LayoutManager aur Adapter chahiye
        rvTrips.setLayoutManager(new LinearLayoutManager(this));
        rvTrips.setAdapter(new TripAdapter(trips, trip -> {
            AppState.selectedTrip = trip;
            startActivity(new Intent(this, PassengerActivity.class));
        }));

        btnBack.setOnClickListener(v -> finish());
    }
}