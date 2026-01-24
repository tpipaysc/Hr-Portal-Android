package com.tpipay.hrportal;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.Calendar;

public class MyAssignedWorkFragment extends Fragment {

    private EditText etDatePicker;
    private Spinner spinnerStatus, spinnerSort;
    private TextView btnFilter,btnBackToDashboard;
    private RecyclerView rv;
    private TextView tvEmpty;
    private AssignedWorkAdapter adapter;
    private MyAssignedWorkViewModel viewModel;


    private String token;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_my_assigned_work, container, false);

        etDatePicker = view.findViewById(R.id.etDatePicker);
        spinnerStatus = view.findViewById(R.id.spinnerStatus);
        spinnerSort = view.findViewById(R.id.spinnerSort);
        btnFilter = view.findViewById(R.id.btnFilter);
        btnBackToDashboard = view.findViewById(R.id.btnBackToDashboard);

        rv = view.findViewById(R.id.rvWorkReports);
        tvEmpty = view.findViewById(R.id.tvEmpty);

        rv.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new AssignedWorkAdapter((work, status, note) -> {

            viewModel.updateAssignedWork(
                    token,
                    Integer.parseInt(work.id),

                    status,
                    note
            ).observe(getViewLifecycleOwner(), success -> {

                if (success) {
                    android.util.Log.d("UPDATE_API", "Work updated successfully");

                    loadData(); // refresh list
                } else {
                    android.util.Log.e("UPDATE_API", "Work update failed");
                }
            });
        });




        rv.setAdapter(adapter);


        token = requireActivity()
                .getSharedPreferences("APP_PREF", getContext().MODE_PRIVATE)
                .getString("token", "");

        viewModel = new ViewModelProvider(this)
                .get(MyAssignedWorkViewModel.class);

        loadData();


        setupDatePiker();
        setupSpinners();

        btnFilter.setOnClickListener(v -> {
            // Logic to filter data based on selections
        });
        btnBackToDashboard.setOnClickListener(v -> {
            requireActivity().getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, new DashboardFragment())
                    .commit();
        });


        return view;
    }

    private void loadData() {
        viewModel.loadAssignedWork(token)
                .observe(getViewLifecycleOwner(), list -> {

                    if (list == null || list.isEmpty()) {
                        tvEmpty.setVisibility(View.VISIBLE);
                        rv.setVisibility(View.GONE);
                    } else {
                        tvEmpty.setVisibility(View.GONE);
                        rv.setVisibility(View.VISIBLE);
                        adapter.setData(list);
                    }
                });
    }


    private void setupDatePiker() {
        etDatePicker.setOnClickListener(v -> {
            final Calendar c = Calendar.getInstance();
            int year = c.get(Calendar.YEAR);
            int month = c.get(Calendar.MONTH);
            int day = c.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePickerDialog = new DatePickerDialog(requireContext(),
                    (view, year1, monthOfYear, dayOfMonth) -> {
                        String selectedDate = dayOfMonth + "-" + (monthOfYear + 1) + "-" + year1;
                        etDatePicker.setText(selectedDate);
                    }, year, month, day);
            datePickerDialog.show();
        });
    }

    private void setupSpinners() {
        // All Status List
        String[] statusList = {"All Status", "Pending", "In Progress", "Completed"};
        ArrayAdapter<String> statusAdapter = new ArrayAdapter<>(requireContext(),
                android.R.layout.simple_spinner_dropdown_item, statusList);
        spinnerStatus.setAdapter(statusAdapter);

        // Sort List
        String[] sortList = {"Latest First", "Oldest First"};
        ArrayAdapter<String> sortAdapter = new ArrayAdapter<>(requireContext(),
                android.R.layout.simple_spinner_dropdown_item, sortList);
        spinnerSort.setAdapter(sortAdapter);
    }
}