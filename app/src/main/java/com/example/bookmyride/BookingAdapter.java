package com.example.bookmyride;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.bookmyride.data.BookingEntity;

import java.util.ArrayList;
import java.util.List;

// Adapter: har booking ke liye ek card (item_booking.xml) banata hai
public class BookingAdapter extends RecyclerView.Adapter<BookingAdapter.ViewHolder> {

    public interface OnCancelClick {
        void onCancel(BookingEntity booking);
    }

    private final List<BookingEntity> items = new ArrayList<>();
    private final OnCancelClick listener;

    public BookingAdapter(OnCancelClick listener) {
        this.listener = listener;
    }

    // Nayi list aaye to purani hata kar naya data dikhao
    public void setItems(List<BookingEntity> newItems) {
        items.clear();
        items.addAll(newItems);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_booking, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        BookingEntity b = items.get(position);
        holder.title.setText(b.type + " | " + b.title);
        holder.route.setText(b.fromCity + " → " + b.toCity + " | " + b.travelDate + " " + b.departure);
        holder.details.setText("PNR: " + b.pnr + " | Seat: " + b.seatNo + " | Status: " + b.status);

        // Cancel button sirf BOOKED tickets par dikhega
        holder.btnCancel.setVisibility(b.status.equals("BOOKED") ? View.VISIBLE : View.GONE);
        holder.btnCancel.setOnClickListener(v -> listener.onCancel(b));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView title;
        TextView route;
        TextView details;
        Button btnCancel;

        ViewHolder(View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.txtTitle);
            route = itemView.findViewById(R.id.txtRoute);
            details = itemView.findViewById(R.id.txtDetails);
            btnCancel = itemView.findViewById(R.id.btnCancel);
        }
    }
}