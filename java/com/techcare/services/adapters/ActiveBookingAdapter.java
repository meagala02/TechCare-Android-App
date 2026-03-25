package com.techcare.services.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.techcare.services.R;
import com.techcare.services.models.Booking;
import java.util.List;

public class ActiveBookingAdapter extends RecyclerView.Adapter<ActiveBookingAdapter.ViewHolder> {

    private List<Booking> bookings;

    public ActiveBookingAdapter(List<Booking> bookings) {
        this.bookings = bookings;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_active_booking, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Booking booking = bookings.get(position);
        holder.tvDeviceName.setText(booking.getDeviceName());
        holder.tvStatus.setText(booking.getStatusDisplay());
        holder.tvStatus.setTextColor(booking.getStatusColor());
        holder.tvBookingNumber.setText(booking.getBookingNumber());
    }

    @Override
    public int getItemCount() {
        return Math.min(bookings.size(), 5); // Show max 5 items
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvDeviceName, tvStatus, tvBookingNumber;

        ViewHolder(View view) {
            super(view);
            tvDeviceName = view.findViewById(R.id.tvDeviceName);
            tvStatus = view.findViewById(R.id.tvStatus);
            tvBookingNumber = view.findViewById(R.id.tvBookingNumber);
        }
    }
}
