package com.tpipay.hrportal;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.Calendar;

public class MyAttendanceFragment extends Fragment {

    private Spinner spinnerMonth, spinnerYear;
    private RecyclerView rvAttendance;
    private TextView btnBackToDashboard;

    private AttendanceViewModel viewModel;
    private String token;

    private final String[] months = {"January", "February", "March", "April", "May", "June",
            "July", "August", "September", "October", "November", "December"};

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_my_attendance, container, false);

        spinnerMonth = view.findViewById(R.id.spinnerMonth);
        spinnerYear = view.findViewById(R.id.spinnerYear);
        rvAttendance = view.findViewById(R.id.rvAttendanceRecords);
        btnBackToDashboard = view.findViewById(R.id.btnBackToDashboard);

        viewModel = new ViewModelProvider(this).get(AttendanceViewModel.class);

        token = getArguments() != null ? getArguments().getString("token") : "";

        setupSpinners();
        setupRecyclerView();
        setupListeners(view);

        return view;
    }

    // ---------------- SPINNER SETUP ----------------
    private void setupSpinners() {

        // Month spinner
        ArrayAdapter<String> monthAdapter = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_spinner_dropdown_item,
                months
        );
        spinnerMonth.setAdapter(monthAdapter);

        // Year spinner
        String[] years = {"2023", "2024", "2025", "2026"};
        ArrayAdapter<String> yearAdapter = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_spinner_dropdown_item,
                years
        );
        spinnerYear.setAdapter(yearAdapter);

        // 🔹 Auto select current month & year
        Calendar calendar = Calendar.getInstance();
        int currentMonth = calendar.get(Calendar.MONTH); // 0–11
        int currentYear = calendar.get(Calendar.YEAR);

        spinnerMonth.setSelection(currentMonth);

        for (int i = 0; i < years.length; i++) {
            if (years[i].equals(String.valueOf(currentYear))) {
                spinnerYear.setSelection(i);
                break;
            }
        }

        // 🔹 Initial API call
        fetchAttendance();
    }

    // ---------------- LISTENERS ----------------
    private void setupListeners(View view) {

        spinnerMonth.setOnItemSelectedListener(new SimpleItemSelectedListener() {
            @Override
            public void onItemSelected() {
                fetchAttendance();
            }
        });

        spinnerYear.setOnItemSelectedListener(new SimpleItemSelectedListener() {
            @Override
            public void onItemSelected() {
                fetchAttendance();
            }
        });

        btnBackToDashboard.setOnClickListener(v ->
                requireActivity().getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.fragment_container, new DashboardFragment())
                        .commit()
        );
    }

    // ---------------- API CALL ----------------
    private void fetchAttendance() {

        if (token == null || token.isEmpty()) return;

        int month = spinnerMonth.getSelectedItemPosition() + 1;
        int year = Integer.parseInt(spinnerYear.getSelectedItem().toString());

        viewModel.fetchAttendance(token, month, year)
                .observe(getViewLifecycleOwner(), response -> {

                    if (response == null || !response.isStatus()) return;

                    Summary s = response.getSummary();

                    updateStatBox(getView().findViewById(R.id.statPresent),
                            String.valueOf(s.getPresent()), "Present", "#198754");

                    updateStatBox(getView().findViewById(R.id.statHalfDay),
                            String.valueOf(s.getHalf_day()), "Half Day", "#FFC107");

                    updateStatBox(getView().findViewById(R.id.statWFH),
                            String.valueOf(s.getWfh()), "WFH", "#0DCAF0");

                    updateStatBox(getView().findViewById(R.id.statAbsent),
                            String.valueOf(s.getAbsent()), "Absent", "#DC3545");

                    updateStatBox(getView().findViewById(R.id.statLeave),
                            String.valueOf(s.getOn_leave()), "On Leave", "#6C757D");

                    updateStatBox(getView().findViewById(R.id.statLate),
                            String.valueOf(s.getLate()), "Late", "#0D6EFD");

                    // 🔥 RecyclerView DATA
                    AttendanceAdapter adapter =
                            new AttendanceAdapter(response.getData());

                    rvAttendance.setAdapter(adapter);
                });
    }


    // ---------------- RECYCLER VIEW ----------------
    private void setupRecyclerView() {
        rvAttendance.setLayoutManager(new LinearLayoutManager(requireContext()));
    }

    // ---------------- STAT BOX ----------------
    private void updateStatBox(View boxView, String count, String label, String hexColor) {

        if (boxView == null) return;

        // 🔹 boxView itself IS llBorder
        View container = boxView;

        TextView tvCount = container.findViewById(R.id.tvStatCount);
        TextView tvLabel = container.findViewById(R.id.tvStatLabel);

        if (tvCount == null || tvLabel == null) return;

        tvCount.setText(count);
        tvCount.setTextColor(Color.parseColor(hexColor));
        tvLabel.setText(label);

        GradientDrawable drawable = new GradientDrawable();
        drawable.setCornerRadius(8f);
        drawable.setStroke(3, Color.parseColor(hexColor));
        drawable.setColor(Color.WHITE);

        container.setBackground(drawable);
    }

}

