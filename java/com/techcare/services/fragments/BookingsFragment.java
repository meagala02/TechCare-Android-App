package com.techcare.services.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.tabs.TabLayout;
import com.techcare.services.R;
import com.techcare.services.activities.BookingDetailsActivity;
import com.techcare.services.adapters.BookingAdapter;
import com.techcare.services.database.DatabaseHelper;
import com.techcare.services.models.Booking;
import com.techcare.services.utils.Constants;
import com.techcare.services.utils.SharedPreferencesManager;
import java.util.List;

public class BookingsFragment extends Fragment {

    private TabLayout tabLayout;
    private RecyclerView rvBookings;
    private DatabaseHelper dbHelper;
    private SharedPreferencesManager prefsManager;
    private BookingAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_bookings, container, false);

        dbHelper = new DatabaseHelper(getContext());
        prefsManager = SharedPreferencesManager.getInstance(getContext());

        tabLayout = view.findViewById(R.id.tabLayout);
        rvBookings = view.findViewById(R.id.rvBookings);

        rvBookings.setLayoutManager(new LinearLayoutManager(getContext()));

        // Setup tabs
        tabLayout.addTab(tabLayout.newTab().setText(R.string.current));
        tabLayout.addTab(tabLayout.newTab().setText(R.string.history));

        loadBookings(true); // Load current bookings by default

        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                loadBookings(tab.getPosition() == 0);
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {
            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {
            }
        });

        return view;
    }

    private void loadBookings(boolean showCurrent) {
        int userId = prefsManager.getUserId();
        List<Booking> bookings;

        if (showCurrent) {
            bookings = dbHelper.getCurrentBookings(userId);
        } else {
            bookings = dbHelper.getBookingHistory(userId);
        }

        adapter = new BookingAdapter(bookings, booking -> {
            Intent intent = new Intent(getActivity(), BookingDetailsActivity.class);
            intent.putExtra(Constants.EXTRA_BOOKING_ID, booking.getId());
            startActivity(intent);
        });
        rvBookings.setAdapter(adapter);
    }

    @Override
    public void onResume() {
        super.onResume();
        loadBookings(tabLayout.getSelectedTabPosition() == 0);
    }
}
