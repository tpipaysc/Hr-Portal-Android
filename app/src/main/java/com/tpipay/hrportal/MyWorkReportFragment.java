package com.tpipay.hrportal;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.time.LocalDate;
import java.util.List;

public class MyWorkReportFragment extends Fragment {

    private MyWorkReportViewModel viewModel;
    private MyWorkReportAdapter adapter;
    private String token;

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState
    ) {

        View view = inflater.inflate(R.layout.fragment_my_work_report, container, false);

        // ✅ Get token safely
        if (getArguments() != null) {
            token = getArguments().getString("token");
        }

        if (token == null) {
            Toast.makeText(getContext(), "Token missing", Toast.LENGTH_SHORT).show();
            return view;
        }

        RecyclerView rv = view.findViewById(R.id.rvWorkReports);
        rv.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new MyWorkReportAdapter();
        rv.setAdapter(adapter);

        // ✅ Submit button → open SubmitWorkReportFragment with token
        TextView btnSubmit = view.findViewById(R.id.btnSubmitReport);
        btnSubmit.setOnClickListener(v -> {
            getParentFragmentManager().beginTransaction()
                    .replace(
                            R.id.fragment_container,
                            SubmitWorkReportFragment.newInstance(token)
                    )
                    .addToBackStack(null)
                    .commit();
        });

        viewModel = new ViewModelProvider(this)
                .get(MyWorkReportViewModel.class);

        // ✅ Fetch reports
        viewModel.fetchReports(token)
                .observe(getViewLifecycleOwner(), reports -> {

                    if (reports != null && !reports.isEmpty()) {

                        adapter.setData(reports);

                        // ✅ Update stat boxes using API data
                        updateStatsFromApi(view, reports);

                    } else {
                        Toast.makeText(getContext(),
                                "No reports found", Toast.LENGTH_SHORT).show();
                    }
                });

        return view;
    }

    // --------------------------------------------------
    // ✅ STAT BOX CALCULATION FROM API DATA
    // --------------------------------------------------
    @RequiresApi(api = Build.VERSION_CODES.O)
    private void updateStatsFromApi(View view, List<MyWorkReport> reports) {

        int total = reports.size();
        int today = 0;
        int week = 0;
        int month = 0;

        LocalDate now = LocalDate.now();

        for (MyWorkReport report : reports) {

            LocalDate reportDate =
                    LocalDate.parse(report.getReport_date()); // yyyy-MM-dd

            if (reportDate.equals(now)) {
                today++;
            }

            if (!reportDate.isBefore(now.minusDays(7))) {
                week++;
            }

            if (reportDate.getMonth() == now.getMonth()
                    && reportDate.getYear() == now.getYear()) {
                month++;
            }
        }

        updateStatBox(view.findViewById(R.id.statTotal),
                String.valueOf(total), "Total Reports", "#0D6EFD");

        updateStatBox(view.findViewById(R.id.statToday),
                String.valueOf(today), "Today Reports", "#198754");

        updateStatBox(view.findViewById(R.id.statWeek),
                String.valueOf(week), "This Week", "#0DCAF0");

        updateStatBox(view.findViewById(R.id.statMonth),
                String.valueOf(month), "This Month", "#FFC107");
    }

    // --------------------------------------------------
    // ✅ REUSABLE STAT BOX UI METHOD
    // --------------------------------------------------
    private void updateStatBox(View boxView, String count, String label, String hexColor) {

        if (boxView == null) return;

        TextView tvCount = boxView.findViewById(R.id.tvStatCount);
        TextView tvLabel = boxView.findViewById(R.id.tvStatLabel);

        tvCount.setText(count);
        tvCount.setTextColor(Color.parseColor(hexColor));
        tvLabel.setText(label);

        GradientDrawable drawable = new GradientDrawable();
        drawable.setShape(GradientDrawable.RECTANGLE);
        drawable.setCornerRadius(16f);
        drawable.setStroke(3, Color.parseColor(hexColor));
        drawable.setColor(Color.WHITE);

        boxView.setBackground(drawable);
    }
}


//package com.tpipay.hrportal;
//
//import android.graphics.Color;
//import android.graphics.drawable.GradientDrawable;
//import android.os.Bundle;
//import android.view.LayoutInflater;
//import android.view.View;
//import android.view.ViewGroup;
//import android.widget.TextView;
//import android.widget.Toast;
//
//import androidx.annotation.NonNull;
//import androidx.annotation.Nullable;
//import androidx.fragment.app.Fragment;
//import androidx.lifecycle.ViewModelProvider;
//import androidx.recyclerview.widget.LinearLayoutManager;
//import androidx.recyclerview.widget.RecyclerView;
//
//
//public class MyWorkReportFragment extends Fragment {
//
//    private MyWorkReportViewModel viewModel;
//
//    private MyWorkReportAdapter adapter;
//    private String token;
//
//    @Override
//    public View onCreateView(LayoutInflater inflater, ViewGroup container,
//                             Bundle savedInstanceState) {
//
//        View view = inflater.inflate(R.layout.fragment_my_work_report, container, false);
//
//        token = getArguments().getString("token");
//
//        RecyclerView rv = view.findViewById(R.id.rvWorkReports);
//
//        // Inside onCreateView, after initializing views:
//        TextView btnSubmit = view.findViewById(R.id.btnSubmitReport);
//
//        btnSubmit.setOnClickListener(v -> {
//            getParentFragmentManager().beginTransaction()
//                    .replace(
//                            R.id.fragment_container,
//                            SubmitWorkReportFragment.newInstance(token) // ✅ PASS TOKEN
//                    )
//                    .addToBackStack(null)
//                    .commit();
//        });
//
//
//        rv.setLayoutManager(new LinearLayoutManager(getContext()));
//        setupStatBoxes(view);
//
//        adapter = new MyWorkReportAdapter();
//        rv.setAdapter(adapter);
//
//        viewModel = new ViewModelProvider(this)
//                .get(MyWorkReportViewModel.class);
//
//        viewModel.fetchReports(token)
//                .observe(getViewLifecycleOwner(), reports -> {
//
//                    if (reports != null) {
//                        adapter.setData(reports);
//                    } else {
//                        Toast.makeText(getContext(),
//                                "Failed to load reports", Toast.LENGTH_SHORT).show();
//                    }
//                });
//
//        return view;
//    }
//
//
//
//
//    private void setupStatBoxes(View v) {
//        // Hex colors matched from your screenshot
//        updateStatBox(v.findViewById(R.id.statTotal), "6", "Total Reports", "#0D6EFD");
//        updateStatBox(v.findViewById(R.id.statToday), "0", "Today Reports", "#198754");
//        updateStatBox(v.findViewById(R.id.statWeek), "3", "This Week", "#0DCAF0");
//        updateStatBox(v.findViewById(R.id.statMonth), "6", "This Month", "#FFC107");
//    }
//
//    private void updateStatBox(View boxView, String count, String label, String hexColor) {
//
//        if (boxView == null) return;
//
//        TextView tvCount = boxView.findViewById(R.id.tvStatCount);
//        TextView tvLabel = boxView.findViewById(R.id.tvStatLabel);
//
//        tvCount.setText(count);
//        tvCount.setTextColor(Color.parseColor(hexColor));
//        tvLabel.setText(label);
//
//        GradientDrawable drawable = new GradientDrawable();
//        drawable.setShape(GradientDrawable.RECTANGLE);
//        drawable.setCornerRadius(16f);
//        drawable.setStroke(3, Color.parseColor(hexColor));
//        drawable.setColor(Color.WHITE);
//
//        boxView.setBackground(drawable); // ✅ SAFE
//    }
//
//}