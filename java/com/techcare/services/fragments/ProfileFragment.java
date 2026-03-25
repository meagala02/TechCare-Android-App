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
import com.techcare.services.R;
import com.techcare.services.activities.WelcomeActivity;
import com.techcare.services.database.DatabaseHelper;
import com.techcare.services.models.User;
import com.techcare.services.utils.SharedPreferencesManager;

public class ProfileFragment extends Fragment {

    private TextView tvUserName, tvUserEmail, tvMemberSince;
    private Button btnLogout;
    private DatabaseHelper dbHelper;
    private SharedPreferencesManager prefsManager;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        dbHelper = new DatabaseHelper(getContext());
        prefsManager = SharedPreferencesManager.getInstance(getContext());

        tvUserName = view.findViewById(R.id.tvUserName);
        tvUserEmail = view.findViewById(R.id.tvUserEmail);
        tvMemberSince = view.findViewById(R.id.tvMemberSince);
        btnLogout = view.findViewById(R.id.btnLogout);

        loadUserData();

        btnLogout.setOnClickListener(v -> logout());

        return view;
    }

    private void loadUserData() {
        int userId = prefsManager.getUserId();
        User user = dbHelper.getUserById(userId);

        if (user != null) {
            tvUserName.setText(user.getName());
            tvUserEmail.setText(user.getEmail().isEmpty() ? user.getPhone() : user.getEmail());
            tvMemberSince.setText(getString(R.string.member_since, user.getMemberSince()));
        }
    }

    private void logout() {
        prefsManager.clearSession();
        Intent intent = new Intent(getActivity(), WelcomeActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        if (getActivity() != null) {
            getActivity().finish();
        }
    }
}
