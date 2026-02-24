package com.tpipay.hrportal;

import static android.content.Context.MODE_PRIVATE;

import androidx.fragment.app.Fragment;


import android.app.DatePickerDialog;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.text.DateFormatSymbols;
import java.util.Calendar;

public class DashboardFragment extends Fragment {

    private RecyclerView rvLast7Days;
    private TextView tvPresentCount, tvLeaveCount;

    private DashboardAttendanceViewModel viewModel;
    CheckInOutViewModel checkInOutViewModel;
    private String token;
    private TextView  txtAttendance, txtView;
    private TextView etdate;

    private int selectedMonth;
    private int selectedYear;
    private RecyclerView rvBirthdayMonth;
    private TextView tvNoBirthday;
    private DashboardBirthdayViewModel birthdayViewModel;



    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_dashboard, container, false);

        rvLast7Days = view.findViewById(R.id.rvLast7DaysAttendance);
        tvPresentCount = view.findViewById(R.id.tvPresentCount);
        tvLeaveCount = view.findViewById(R.id.tvLeaveCount);

        etdate = view.findViewById(R.id.etdate);
        txtView = view.findViewById(R.id.txt_view);
        txtAttendance = view.findViewById(R.id.txtAttendance);


        rvBirthdayMonth = view.findViewById(R.id.rv_birthday_month);
        tvNoBirthday = view.findViewById(R.id.tv_no_birthday);

        checkInOutViewModel = new ViewModelProvider(this)
                .get(CheckInOutViewModel.class);
        TextView tvCheckIn = view.findViewById(R.id.tvCheckIn);
        TextView tvCheckOut = view.findViewById(R.id.tvCheckOut);

        tvCheckIn.setOnClickListener(v -> {
            callCheckInOutApi("checkin");
        });

        // ✅ CHECK-OUT
        tvCheckOut.setOnClickListener(v -> {
            callCheckInOutApi("checkout");
        });


        rvBirthdayMonth.setLayoutManager(
                new GridLayoutManager(requireContext(), 1)
        );

        // ✅ GET TOKEN FIRST
        SharedPreferences prefs =
                requireContext().getSharedPreferences("APP_PREF", MODE_PRIVATE);
        token = prefs.getString("token", "");

        // ✅ INIT VIEWMODEL AFTER TOKEN
        birthdayViewModel = new ViewModelProvider(this)
                .get(DashboardBirthdayViewModel.class);

        // ✅ CALL API SAFELY
        if (token != null && !token.isEmpty()) {
            observeBirthdays();
        } else {
            tvNoBirthday.setVisibility(View.VISIBLE);
            rvBirthdayMonth.setVisibility(View.GONE);
        }
        
        
        
        

// 📅 Default = Today
        Calendar calendar = Calendar.getInstance();
        selectedMonth = calendar.get(Calendar.MONTH) + 1; // Jan = 0
        selectedYear = calendar.get(Calendar.YEAR);

// Set default UI
        updateDateUI(selectedMonth, selectedYear);

// Load default data
        loadAttendance(selectedMonth, selectedYear);


        etdate.setOnClickListener(v -> {

            Calendar cal = Calendar.getInstance();

            DatePickerDialog dialog = new DatePickerDialog(
                    requireContext(),
                    (view1, year, month, dayOfMonth) -> {

                        selectedMonth = month + 1;
                        selectedYear = year;
                        updateDateUI(selectedMonth, selectedYear);
                    },
                    cal.get(Calendar.YEAR),
                    cal.get(Calendar.MONTH),
                    cal.get(Calendar.DAY_OF_MONTH)
            );

            dialog.show();
        });
        txtView.setOnClickListener(v -> {
            loadAttendance(selectedMonth, selectedYear);
        });


        rvLast7Days.setLayoutManager(
                new GridLayoutManager(requireContext(), 3)
        );

//        SharedPreferences prefs =
//                requireContext().getSharedPreferences("APP_PREF", MODE_PRIVATE);
//        token = prefs.getString("token", "");

        viewModel = new ViewModelProvider(this)
                .get(DashboardAttendanceViewModel.class);

        // 🔹 Attendance list
        viewModel.getLast7Days(token)
                .observe(getViewLifecycleOwner(), list ->
                        rvLast7Days.setAdapter(
                                new DashboardAttendanceAdapter(list)
                        )
                );

        // 🔹 Summary
        viewModel.getSummary()
                .observe(getViewLifecycleOwner(), summary -> {
                    if (summary != null) {
                        tvPresentCount.setText(
                                "Present: " + summary.getPresent()
                        );
                        tvLeaveCount.setText(
                                "Leave: " + summary.getOn_leave()
                        );
                    }
                });

        return view;
    }

    private void callCheckInOutApi(String type) {

        checkInOutViewModel.checkInOut(token, type)
                .observe(getViewLifecycleOwner(), response -> {

                    if (response != null) {
                        Toast.makeText(
                                requireContext(),
                                response.getMessage(),
                                Toast.LENGTH_SHORT
                        ).show();
                    } else {
                        Toast.makeText(
                                requireContext(),
                                "Something went wrong",
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                });
    }


    private void observeBirthdays() {

        birthdayViewModel.getBirthdays(token)
                .observe(getViewLifecycleOwner(), list -> {

                    if (list == null || list.isEmpty()) {
                        rvBirthdayMonth.setVisibility(View.GONE);
                        tvNoBirthday.setVisibility(View.VISIBLE);
                    } else {
                        tvNoBirthday.setVisibility(View.GONE);
                        rvBirthdayMonth.setVisibility(View.VISIBLE);
                        rvBirthdayMonth.setAdapter(
                                new BirthdayAdapter(list)
                        );
                    }
                });
    }


    private void loadAttendance(int selectedMonth, int selectedYear) {
    }


    private void updateDateUI(int month, int year) {

        String monthName = new DateFormatSymbols().getMonths()[month - 1];

        etdate.setText(monthName + " " + year);
        txtAttendance.setText(monthName + "-Attendance");
    }

}

