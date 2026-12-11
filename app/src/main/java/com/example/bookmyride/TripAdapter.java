package com.example.bookmyride;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

// Adapter: har trip ke liye ek card (item_trip.xml) banata hai
public class TripAdapter extends RecyclerView.Adapter<TripAdapter.ViewHolder> {

    public interface OnBookClick {
        void onBook(DummyData.Trip trip);
    }

    private final List<DummyData.Trip> trips;
    private final OnBookClick listener;

    public TripAdapter(List<DummyData.Trip> trips, OnBookClick listener) {
        this.trips = trips;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_trip, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        DummyData.Trip trip = trips.get(position);
        holder.name.setText(trip.name);
        holder.time.setText(trip.departure + " - " + trip.arrival);
        holder.fare.setText("Fare: Rs " + trip.fare);
        holder.btnBook.setOnClickListener(v -> listener.onBook(trip));
    }

    @Override
    public int getItemCount() {
        return trips.size();
    }

    // ViewHolder: ek item ke views ko yahan save karke rakhte hain
    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView name;
        TextView time;
        TextView fare;
        Button btnBook;

        ViewHolder(View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.txtTripName);
            time = itemView.findViewById(R.id.txtTime);
            fare = itemView.findViewById(R.id.txtFare);
            btnBook = itemView.findViewById(R.id.btnBook);
        }
    }
}