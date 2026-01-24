package com.tpipay.hrportal;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;


public class MyLeaveFragment extends Fragment {

    private String token;

    private Spinner spinnerLeaveType, spinnerHalfDayType;
    private EditText etFromDate, etToDate, etReason;
    private TextView btnSubmitLeave;
    private View layoutHalfDay;

    private LeaveViewModel viewModel;
    private RecyclerView rvMyLeaves;
    private View emptyStateView;
    private LeaveListViewModel leaveListViewModel;


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_submit_leave_request,
                container,
                false
        );

        if (getArguments() != null) {
            token = getArguments().getString("token");
        }

        spinnerLeaveType = view.findViewById(R.id.spinnerLeaveType);
        spinnerHalfDayType = view.findViewById(R.id.spinnerHalfDayType);
        etFromDate = view.findViewById(R.id.etFromDate);
        etToDate = view.findViewById(R.id.etToDate);
        etReason = view.findViewById(R.id.etReason);
        btnSubmitLeave = view.findViewById(R.id.btnSubmitLeave);
        layoutHalfDay = view.findViewById(R.id.layoutHalfDay);

        rvMyLeaves = view.findViewById(R.id.rvMyLeaves);
        emptyStateView = view.findViewById(R.id.emptyStateView);

        rvMyLeaves.setLayoutManager(
                new LinearLayoutManager(requireContext())
        );

        leaveListViewModel = new ViewModelProvider(this)
                .get(LeaveListViewModel.class);

// 🔥 Dynamic call
        fetchMyLeaves();


        etFromDate.setOnClickListener(v ->
                showDatePicker(etFromDate));

        etToDate.setOnClickListener(v ->
                showDatePicker(etToDate));

        viewModel = new ViewModelProvider(this)
                .get(LeaveViewModel.class);

        btnSubmitLeave.setOnClickListener(v -> submitLeave());
        setupLeaveTypeSpinner();
        setupHalfDaySpinner();
        handleLeaveTypeSelection();

        return view;
    }

    private void fetchMyLeaves() {

        String fromDate = getStartDate(); // auto
        String toDate = getEndDate();     // auto

        leaveListViewModel.getLeaves(
                token,
                fromDate,
                toDate
        ).observe(getViewLifecycleOwner(), list -> {

            // 🔥 Dynamic empty handling
            if (list == null || list.isEmpty()) {

                emptyStateView.setVisibility(View.VISIBLE);
                rvMyLeaves.setVisibility(View.GONE);

            } else {

                emptyStateView.setVisibility(View.GONE);
                rvMyLeaves.setVisibility(View.VISIBLE);

                MyLeaveAdapter adapter =
                        new MyLeaveAdapter(list);
                rvMyLeaves.setAdapter(adapter);
            }
        });
    }

    private String getStartDate() {
        Calendar c = Calendar.getInstance();
        c.set(Calendar.DAY_OF_MONTH, 1);
        return formatDate(c);
    }

    private String getEndDate() {
        Calendar c = Calendar.getInstance();
        return formatDate(c);
    }

    private String formatDate(Calendar c) {
        return String.format(
                Locale.US,
                "%04d-%02d-%02d",
                c.get(Calendar.YEAR),
                c.get(Calendar.MONTH) + 1,
                c.get(Calendar.DAY_OF_MONTH)
        );
    }



    private void showDatePicker(EditText editText) {

        Calendar calendar = Calendar.getInstance();

        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog dialog = new DatePickerDialog(
                requireContext(),
                (view, y, m, d) -> {

                    // API format → yyyy-MM-dd
                    String date = String.format(
                            Locale.US,
                            "%04d-%02d-%02d",
                            y, m + 1, d
                    );

                    editText.setText(date);
                },
                year, month, day
        );

        // ❌ Past dates disable (optional)
        dialog.getDatePicker()
                .setMinDate(System.currentTimeMillis() - 1000);

        dialog.show();
    }


    // ------------------ Leave Type Spinner ------------------
    private void setupLeaveTypeSpinner() {

        List<String> leaveTypeList = new ArrayList<>();
        leaveTypeList.add("Select Leave Type");
        leaveTypeList.add("Full Day Leave");
        leaveTypeList.add("Half Day Leave");
        leaveTypeList.add("Work From Home");

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_spinner_item,
                leaveTypeList
        );
        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item);

        spinnerLeaveType.setAdapter(adapter);
    }

    // ------------------ Half Day Spinner ------------------
    private void setupHalfDaySpinner() {

        List<String> halfDayList = new ArrayList<>();
        halfDayList.add("Select Half Day");
        halfDayList.add("Morning");
        halfDayList.add("Afternoon");

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_spinner_item,
                halfDayList
        );
        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item);

        spinnerHalfDayType.setAdapter(adapter);
    }

    // ------------------ Spinner Selection Logic ------------------
    private void handleLeaveTypeSelection() {

        spinnerLeaveType.setOnItemSelectedListener(
                new AdapterView.OnItemSelectedListener() {

                    @Override
                    public void onItemSelected(AdapterView<?> parent,
                                               View view,
                                               int position,
                                               long id) {

                        String selected =
                                parent.getItemAtPosition(position).toString();

                        if (selected.equals("Half Day Leave")) {
                            layoutHalfDay.setVisibility(View.VISIBLE);
                        } else {
                            layoutHalfDay.setVisibility(View.GONE);
                        }
                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> parent) {
                    }
                });
    }
    // ------------------ Dynamic Submit ------------------
    private void submitLeave() {

        String fromDate = etFromDate.getText().toString().trim();
        String toDate = etToDate.getText().toString().trim();
        String reason = etReason.getText().toString().trim();

        if (fromDate.isEmpty() || toDate.isEmpty() || reason.isEmpty()) {
            Toast.makeText(getContext(),
                    "All fields are required",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        String leaveTypeUI =
                spinnerLeaveType.getSelectedItem().toString();

        String leaveType = null;
        String halfDayPeriod = null;

        // 🔁 Map UI → API values
        switch (leaveTypeUI) {
            case "Full Day Leave":
                leaveType = "full_day";
                break;

            case "Half Day Leave":
                leaveType = "half_day";
                halfDayPeriod =
                        spinnerHalfDayType.getSelectedItem()
                                .toString()
                                .toLowerCase(); // morning / afternoon
                break;

            case "Work From Home":
                leaveType = "work_from_home";
                break;

            default:
                Toast.makeText(getContext(),
                        "Select valid leave type",
                        Toast.LENGTH_SHORT).show();
                return;
        }

        LeaveRequestBody body =
                new LeaveRequestBody(
                        fromDate,
                        toDate,
                        reason,
                        leaveType,
                        halfDayPeriod,
                        null
                );

        viewModel.submitLeave(token, body)
                .observe(getViewLifecycleOwner(), response -> {

                    if (response != null && response.status) {
                        Toast.makeText(getContext(),
                                response.message,
                                Toast.LENGTH_LONG).show();
                    } else {
                        Toast.makeText(getContext(),
                                response != null
                                        ? response.message
                                        : "Something went wrong",
                                Toast.LENGTH_LONG).show();
                    }
                });
    }
}


