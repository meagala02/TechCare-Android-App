package com.techcare.services.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.techcare.services.R;
import com.techcare.services.models.Booking;
import com.techcare.services.utils.DateUtils;
import java.util.List;

public class BookingAdapter extends RecyclerView.Adapter<BookingAdapter.ViewHolder> {

    private List<Booking> bookings;
    private OnBookingClickListener listener;

    public interface OnBookingClickListener {
        void onBookingClick(Booking booking);
    }

    public BookingAdapter(List<Booking> bookings, OnBookingClickListener listener) {
        this.bookings = bookings;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_booking, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Booking booking = bookings.get(position);

        holder.tvDeviceName.setText(booking.getDeviceName());
        holder.tvBookingNumber.setText(booking.getBookingNumber());
        holder.tvDate.setText(DateUtils.formatDate(booking.getCreatedAt()));
        holder.tvStatus.setText(booking.getStatusDisplay());
        holder.tvStatus.setTextColor(booking.getStatusColor());

        holder.cardView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onBookingClick(booking);
            }
        });
    }

    @Override
    public int getItemCount() {
        return bookings.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        CardView cardView;
        TextView tvDeviceName, tvBookingNumber, tvDate, tvStatus;

        ViewHolder(View view) {
            super(view);
            cardView = view.findViewById(R.id.cardBooking);
            tvDeviceName = view.findViewById(R.id.tvDeviceName);
            tvBookingNumber = view.findViewById(R.id.tvBookingNumber);
            tvDate = view.findViewById(R.id.tvDate);
            tvStatus = view.findViewById(R.id.tvStatus);
        }
    }
}
