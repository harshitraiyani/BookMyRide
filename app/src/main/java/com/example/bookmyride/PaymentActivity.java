package com.example.bookmyride;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.bookmyride.data.AppRepository;
import com.example.bookmyride.data.BookingEntity;

// Payment screen: dummy payment (asli paisa nahi katega)
public class PaymentActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment);

        TextView txtFare = findViewById(R.id.txtFare);
        TextView txtTax = findViewById(R.id.txtTax);
        TextView txtTotal = findViewById(R.id.txtTotal);
        Button btnPay = findViewById(R.id.btnPay);
        Button btnBack = findViewById(R.id.btnBack);

        DummyData.Trip trip = AppState.selectedTrip;
        if (trip == null || AppState.passenger == null) {
            Utils.toast(this, "Pehle trip aur passenger details select karo");
            finish();
            return;
        }

        txtFare.setText("Fare: Rs " + trip.fare);
        txtTax.setText("Tax (5%): Rs " + trip.getTax());
        txtTotal.setText("Total: Rs " + trip.getTotal());

        AppRepository repo = new AppRepository(this);

        btnPay.setOnClickListener(v -> {
            // Booking ka data banao
            BookingEntity booking = new BookingEntity();
            booking.userId = AppState.currentUser.id;
            booking.type = trip.type;
            booking.title = trip.name;
            booking.fromCity = trip.fromCity;
            booking.toCity = trip.toCity;
            booking.travelDate = AppState.travelDate;
            booking.departure = trip.departure;
            booking.seatNo = Utils.randomSeat();
            booking.amount = trip.getTotal();
            booking.pnr = Utils.randomPnr();
            booking.status = "BOOKED";

            // Database mein save karo, phir confirm screen kholo
            repo.saveBooking(booking, AppState.passenger, saved -> {
                AppState.lastBooking = saved;
                Utils.openScreen(this, ConfirmActivity.class);
            });
        });

        btnBack.setOnClickListener(v -> finish());
    }
}