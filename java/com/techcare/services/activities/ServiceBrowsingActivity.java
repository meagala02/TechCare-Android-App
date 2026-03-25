package com.techcare.services.activities;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.techcare.services.R;
import com.techcare.services.adapters.ServiceAdapter;
import com.techcare.services.database.DatabaseHelper;
import com.techcare.services.models.Service;
import java.util.List;

public class ServiceBrowsingActivity extends AppCompatActivity {

    private RecyclerView rvServices;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_service_browsing);

        dbHelper = new DatabaseHelper(this);
        rvServices = findViewById(R.id.rvServices);

        rvServices.setLayoutManager(new LinearLayoutManager(this));

        loadServices();

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
    }

    private void loadServices() {
        List<Service> services = dbHelper.getAllServices();
        ServiceAdapter adapter = new ServiceAdapter(services, service -> {
            // Handle service selection
        });
        rvServices.setAdapter(adapter);
    }
}
