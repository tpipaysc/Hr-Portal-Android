package com.tpipay.hrportal;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class HoildayCalenderFragment extends Fragment {

    private RecyclerView rvHolidays;
    private HolidayAdapter adapter;
    private HolidayViewModel viewModel;
    private TextView et_holiday_type;
    private EditText et_year;
    private String token;
    private View layoutEmptyState;
    private TextView btnFilter;
    private List<HolidayModel> fullHolidayList = new ArrayList<>();



    // 🔥 Data lists
    private final String[] yearList = {"2025", "2026", "2027"};
    private final String[] holidayTypeList = {
            "All Type",
            "National holiday",
            "Religious holiday",
            "Company holiday",
            "Optional holiday"
    };

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_hoilday_calender,
                container,
                false);

        // ✅ Token from previous screen
        if (getArguments() != null) {
            token = getArguments().getString("token");
        }

        rvHolidays = view.findViewById(R.id.rvHolidays);
        et_holiday_type = view.findViewById(R.id.et_holiday_type);
        et_year = view.findViewById(R.id.et_year);
        layoutEmptyState = view.findViewById(R.id.layoutEmptyState);
        btnFilter = view.findViewById(R.id.btnFilter);

        btnFilter.setOnClickListener(v -> applyFilter());


        rvHolidays.setLayoutManager(new LinearLayoutManager(getContext()));

        // 🔹 Default values
        et_year.setText("2026");
        et_holiday_type.setText("All Type");

        // 🔹 Year picker
        et_year.setOnClickListener(v ->
                showDialog("Select Year", yearList, et_year)
        );

        // 🔹 Holiday type picker
        et_holiday_type.setOnClickListener(v ->
                showDialog("Holiday Type", holidayTypeList, et_holiday_type)
        );

        // 🔥 ViewModel
        viewModel = new ViewModelProvider(this)
                .get(HolidayViewModel.class);

        // 🔥 API Call
        fetchHolidays();

        return view;
    }

    private void applyFilter() {

        fetchHolidays();
    }


    // ================= API CALL =================
//    private void fetchHolidays() {
//
//        if (token == null || token.isEmpty()) return;
//
//        String year = et_year.getText().toString().trim();
//        String type = et_holiday_type.getText().toString().trim();
//        viewModel.getHolidays(token, year, type)
//                .observe(getViewLifecycleOwner(), response -> {
//
//                    if (response == null || response.getData() == null
//                            || response.getData().isEmpty()) {
//
//                        rvHolidays.setVisibility(View.GONE);
//                        layoutEmptyState.setVisibility(View.VISIBLE);
//                        return;
//                    }
//
//                    layoutEmptyState.setVisibility(View.GONE);
//                    rvHolidays.setVisibility(View.VISIBLE);
//
//                    adapter = new HolidayAdapter(response.getData());
//                    rvHolidays.setAdapter(adapter);
//                });
//    }
    private void fetchHolidays() {

        if (token == null || token.isEmpty()) return;

        String year = et_year.getText().toString().trim();
        String type = et_holiday_type.getText().toString().trim();

        // Convert "All Type" → empty for API
        if (type.equalsIgnoreCase("All Type")) {
            type = "";
        }

        viewModel.getHolidays(token, year, type)
                .observe(getViewLifecycleOwner(), response -> {

                    if (response == null || response.getData() == null || response.getData().isEmpty()) {
                        rvHolidays.setVisibility(View.GONE);
                        layoutEmptyState.setVisibility(View.VISIBLE);
                        return;
                    }

                    layoutEmptyState.setVisibility(View.GONE);
                    rvHolidays.setVisibility(View.VISIBLE);

                    if (adapter == null) {
                        adapter = new HolidayAdapter(response.getData());
                        rvHolidays.setAdapter(adapter);
                    } else {
                        adapter.updateList(response.getData());
                    }
                });
    }



    // ================= Dialogs =================
    private void showDialog(String title, String[] items, TextView target) {
        new AlertDialog.Builder(requireContext())
                .setTitle(title)
                .setItems(items, (dialog, which) ->
                        target.setText(items[which])
                )
                .show();
    }

    private void showDialog(String title, String[] items, EditText target) {
        new AlertDialog.Builder(requireContext())
                .setTitle(title)
                .setItems(items, (dialog, which) -> {
                    target.setText(items[which]);
                    fetchHolidays(); // 🔥 reload on year change
                })
                .show();
    }

}



//package com.tpipay.hrportal;
//
//import android.os.Bundle;
//import android.view.LayoutInflater;
//import android.view.View;
//import android.view.ViewGroup;
//import android.widget.EditText;
//import android.widget.TextView;
//
//import androidx.annotation.NonNull;
//import androidx.annotation.Nullable;
//import androidx.appcompat.app.AlertDialog;
//import androidx.fragment.app.Fragment;
//import androidx.recyclerview.widget.LinearLayoutManager;
//import androidx.recyclerview.widget.RecyclerView;
//
//import java.util.ArrayList;
//import java.util.List;
//
//public class HoildayCalenderFragment extends Fragment {
//
//    private RecyclerView rvHolidays;
//    private HolidayAdapter adapter;
//    private TextView et_holiday_type;
//    private EditText et_year;
//    private String token;
//
//
//    // 🔥 Data lists
//    private final String[] yearList = {"2025", "2026", "2027"};
//    private final String[] holidayTypeList = {
//            "All Type",
//            "National holiday",
//            "Religious holiday",
//            "Company holiday",
//            "Optional holiday"
//    };
//
//    @Nullable
//    @Override
//    public View onCreateView(
//            @NonNull LayoutInflater inflater,
//            @Nullable ViewGroup container,
//            @Nullable Bundle savedInstanceState) {
//
//        View view = inflater.inflate(
//                R.layout.fragment_hoilday_calender,
//                container,
//                false);
//
//        if (getArguments() != null) {
//            token = getArguments().getString("token");
//        }
//
//        rvHolidays = view.findViewById(R.id.rvHolidays);
//        et_holiday_type = view.findViewById(R.id.et_holiday_type);
//        et_year = view.findViewById(R.id.et_year);
//
//        rvHolidays.setLayoutManager(new LinearLayoutManager(getContext()));
//
//        // 🔹 Default values
//        et_year.setText("2026");
//        et_holiday_type.setText("All Type");
//
//        // 🔹 Year picker
//        et_year.setOnClickListener(v ->
//                showDialog("Select Year", yearList, et_year)
//        );
//
//        // 🔹 Holiday type picker
//        et_holiday_type.setOnClickListener(v ->
//                showDialog("Holiday Type", holidayTypeList, et_holiday_type)
//        );
//
//        // 🔹 Dummy data
//        List<HolidayModel> holidayList = new ArrayList<>();
//        holidayList.add(new HolidayModel("01-Jan-2026", "Thursday", "New Year", "Company"));
//        holidayList.add(new HolidayModel("14-Jan-2026", "Wednesday", "Makar Sankranti", "National"));
//        holidayList.add(new HolidayModel("26-Jan-2026", "Monday", "Republic Day", "National"));
//
//        adapter = new HolidayAdapter(holidayList);
//        rvHolidays.setAdapter(adapter);
//
//        return view;
//    }
//
//    // 🔥 Common dialog method
//    private void showDialog(String title, String[] items, TextView target) {
//        new AlertDialog.Builder(requireContext())
//                .setTitle(title)
//                .setItems(items, (dialog, which) ->
//                        target.setText(items[which])
//                )
//                .show();
//    }
//
//    private void showDialog(String title, String[] items, EditText target) {
//        new AlertDialog.Builder(requireContext())
//                .setTitle(title)
//                .setItems(items, (dialog, which) ->
//                        target.setText(items[which])
//                )
//                .show();
//    }
//}
