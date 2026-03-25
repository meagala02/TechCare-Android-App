package com.techcare.services.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.techcare.services.R;
import com.techcare.services.activities.ServiceBrowsingActivity;
import com.techcare.services.activities.ServiceRequestActivity;
import com.techcare.services.adapters.ActiveBookingAdapter;
import com.techcare.services.adapters.ServiceAdapter;
import com.techcare.services.database.DatabaseHelper;
import com.techcare.services.models.Booking;
import com.techcare.services.models.Service;
import com.techcare.services.utils.SharedPreferencesManager;
import java.util.List;

public class HomeFragment extends Fragment {

    private TextView tvUserName;
    private Button btnBookRepair;
    private RecyclerView rvActiveBookings, rvServices;
    private DatabaseHelper dbHelper;
    private SharedPreferencesManager prefsManager;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        dbHelper = new DatabaseHelper(getContext());
        prefsManager = SharedPreferencesManager.getInstance(getContext());

        tvUserName = view.findViewById(R.id.tvUserName);
        btnBookRepair = view.findViewById(R.id.btnBookRepair);
        rvActiveBookings = view.findViewById(R.id.rvActiveBookings);
        rvServices = view.findViewById(R.id.rvServices);

        setupUI();
        loadData();

        return view;
    }

    private void setupUI() {
        // Set user name
        String userName = prefsManager.getUserName();
        if (userName.isEmpty()) {
            userName = "Guest";
        }
        tvUserName.setText(userName);

        // Book repair button
        btnBookRepair.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), ServiceRequestActivity.class);
            startActivity(intent);
        });

        // Setup RecyclerViews
        rvActiveBookings.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        rvServices.setLayoutManager(new LinearLayoutManager(getContext()));
    }

    private void loadData() {
        int userId = prefsManager.getUserId();

        // Load active bookings
        List<Booking> activeBookings = dbHelper.getCurrentBookings(userId);
        ActiveBookingAdapter bookingAdapter = new ActiveBookingAdapter(activeBookings);
        rvActiveBookings.setAdapter(bookingAdapter);

        // Load services
        List<Service> services = dbHelper.getAllServices();
        ServiceAdapter serviceAdapter = new ServiceAdapter(services, service -> {
            Intent intent = new Intent(getActivity(), ServiceRequestActivity.class);
            intent.putExtra("service_id", service.getId());
            startActivity(intent);
        });
        rvServices.setAdapter(serviceAdapter);
    }

    @Override
    public void onResume() {
        super.onResume();
        loadData(); // Refresh data when returning to fragment
    }
}
