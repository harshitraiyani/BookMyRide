package com.example.bookmyride;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.bookmyride.data.AppRepository;

// My Bookings screen: user ki saari bookings, aur cancel button
public class MyBookingsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_bookings);

        TextView txtEmpty = findViewById(R.id.txtEmpty);
        RecyclerView rvBookings = findViewById(R.id.rvBookings);
        Button btnBack = findViewById(R.id.btnBack);

        AppRepository repo = new AppRepository(this);

        BookingAdapter adapter = new BookingAdapter(booking -> repo.cancel(booking.id));
        rvBookings.setLayoutManager(new LinearLayoutManager(this));
        rvBookings.setAdapter(adapter);

        // observe: database mein data badle to list apne aap refresh ho jaati hai
        repo.bookingsFor(AppState.currentUser.id).observe(this, list -> {
            adapter.setItems(list);
            txtEmpty.setVisibility(list.isEmpty() ? View.VISIBLE : View.GONE);
        });

        btnBack.setOnClickListener(v -> finish());
    }
}