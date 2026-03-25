package com.techcare.services.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.techcare.services.R;
import com.techcare.services.database.DatabaseHelper;
import com.techcare.services.models.Booking;
import com.techcare.services.models.Device;
import com.techcare.services.utils.Constants;
import com.techcare.services.utils.DateUtils;
import com.techcare.services.utils.SharedPreferencesManager;
import java.util.List;

public class ServiceRequestActivity extends AppCompatActivity {

    private RadioGroup rgDeviceType, rgServiceMethod;
    private EditText etIssueDescription;
    private Button btnSubmit;
    private DatabaseHelper dbHelper;
    private SharedPreferencesManager prefsManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_service_request);

        dbHelper = new DatabaseHelper(this);
        prefsManager = SharedPreferencesManager.getInstance(this);

        rgDeviceType = findViewById(R.id.rgDeviceType);
        rgServiceMethod = findViewById(R.id.rgServiceMethod);
        etIssueDescription = findViewById(R.id.etIssueDescription);
        btnSubmit = findViewById(R.id.btnSubmit);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        btnSubmit.setOnClickListener(v -> submitRequest());
    }

    private void submitRequest() {
        int userId = prefsManager.getUserId();

        // Get selected device type
        int selectedDeviceId = rgDeviceType.getCheckedRadioButtonId();
        if (selectedDeviceId == -1) {
            Toast.makeText(this, "Please select a device category", Toast.LENGTH_SHORT).show();
            return;
        }

        RadioButton rbDevice = findViewById(selectedDeviceId);
        String deviceType = rbDevice.getText().toString();

        // Get issue description
        String issue = etIssueDescription.getText().toString().trim();
        if (issue.isEmpty()) {
            etIssueDescription.setError("Please describe the issue");
            return;
        }

        // Get service method
        int selectedMethodId = rgServiceMethod.getCheckedRadioButtonId();
        if (selectedMethodId == -1) {
            Toast.makeText(this, "Please select service method", Toast.LENGTH_SHORT).show();
            return;
        }

        RadioButton rbMethod = findViewById(selectedMethodId);
        String serviceMethod = rbMethod.getId() == R.id.rbPickup ? Constants.SERVICE_METHOD_PICKUP
                : Constants.SERVICE_METHOD_DROPOFF;

        // Create or get user device
        List<Device> userDevices = dbHelper.getUserDevices(userId);
        int deviceId;
        if (userDevices.isEmpty()) {
            // Create a new device
            Device device = new Device();
            device.setUserId(userId);
            device.setDeviceName(deviceType);
            device.setDeviceType(deviceType.toLowerCase());
            device.setActive(true);
            deviceId = (int) dbHelper.addDevice(device);
        } else {
            deviceId = userDevices.get(0).getId();
        }

        // Create booking
        Booking booking = new Booking();
        booking.setUserId(userId);
        booking.setDeviceId(deviceId);
        booking.setServiceId(1); // Default service
        booking.setIssueDescription(issue);
        booking.setServiceMethod(serviceMethod);
        booking.setStatus(Constants.STATUS_RECEIVED);
        booking.setBookingDate(DateUtils.getCurrentDate());

        long bookingId = dbHelper.addBooking(booking);

        if (bookingId > 0) {
            Toast.makeText(this, "Booking created successfully!", Toast.LENGTH_LONG).show();

            // Navigate to MainActivity and show bookings
            Intent intent = new Intent(this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
            finish();
        } else {
            Toast.makeText(this, "Failed to create booking", Toast.LENGTH_SHORT).show();
        }
    }
}
