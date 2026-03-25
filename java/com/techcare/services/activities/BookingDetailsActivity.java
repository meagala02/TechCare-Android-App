package com.techcare.services.activities;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.techcare.services.R;
import com.techcare.services.database.DatabaseHelper;
import com.techcare.services.models.Booking;
import com.techcare.services.utils.Constants;
import com.techcare.services.utils.DateUtils;
import java.util.List;

public class BookingDetailsActivity extends AppCompatActivity {

    private TextView tvBookingNumber, tvDeviceName, tvStatus, tvIssueDesc,
            tvServiceMethod, tvDate, tvCost;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking_details);

        dbHelper = new DatabaseHelper(this);

        tvBookingNumber = findViewById(R.id.tvBookingNumber);
        tvDeviceName = findViewById(R.id.tvDeviceName);
        tvStatus = findViewById(R.id.tvStatus);
        tvIssueDesc = findViewById(R.id.tvIssueDesc);
        tvServiceMethod = findViewById(R.id.tvServiceMethod);
        tvDate = findViewById(R.id.tvDate);
        tvCost = findViewById(R.id.tvCost);

        int bookingId = getIntent().getIntExtra(Constants.EXTRA_BOOKING_ID, -1);

        if (bookingId != -1) {
            loadBookingDetails(bookingId);
        }

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
    }

    private void loadBookingDetails(int bookingId) {
        // Get booking from database
        // For simplicity, we'll get it from all bookings
        List<Booking> bookings = dbHelper.getUserBookings(
                getSharedPreferences("TechCarePrefs", MODE_PRIVATE).getInt("user_id", -1));

        Booking booking = null;
        for (Booking b : bookings) {
            if (b.getId() == bookingId) {
                booking = b;
                break;
            }
        }

        if (booking != null) {
            tvBookingNumber.setText(booking.getBookingNumber());
            tvDeviceName.setText(booking.getDeviceName());
            tvStatus.setText(booking.getStatusDisplay());
            tvStatus.setTextColor(booking.getStatusColor());
            tvIssueDesc.setText(booking.getIssueDescription());
            tvServiceMethod.setText(booking.getServiceMethod().equals(Constants.SERVICE_METHOD_PICKUP)
                    ? getString(R.string.home_pickup)
                    : getString(R.string.service_center_dropoff));
            tvDate.setText(DateUtils.formatDate(booking.getBookingDate()));
            tvCost.setText(booking.getCost() > 0 ? String.format("$%.2f", booking.getCost()) : "TBD");
        }
    }
}
