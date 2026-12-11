package com.example.bookmyride;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.bookmyride.data.BookingEntity;

// Booking confirmation screen: PNR, route, date, seat
public class ConfirmActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_confirm);

        TextView txtPnr = findViewById(R.id.txtPnr);
        TextView txtRoute = findViewById(R.id.txtRoute);
        TextView txtDate = findViewById(R.id.txtDate);
        TextView txtSeat = findViewById(R.id.txtSeat);
        TextView txtAmount = findViewById(R.id.txtAmount);
        Button btnHome = findViewById(R.id.btnHome);

        BookingEntity booking = AppState.lastBooking;
        if (booking != null) {
            txtPnr.setText("PNR: " + booking.pnr);
            txtRoute.setText(booking.fromCity + " → " + booking.toCity);
            txtDate.setText("Date: " + booking.travelDate + " | Departure: " + booking.departure);
            txtSeat.setText("Seat: " + booking.seatNo);
            txtAmount.setText("Amount paid: Rs " + booking.amount);
        }

        btnHome.setOnClickListener(v -> Utils.openScreen(this, HomeActivity.class));
    }
}