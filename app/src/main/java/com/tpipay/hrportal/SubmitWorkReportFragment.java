package com.tpipay.hrportal;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

public class SubmitWorkReportFragment extends Fragment {

    private static final String ARG_TOKEN = "token";

    private SubmitWorkReportViewModel viewModel;
    private String token;

    private EditText etProjectName, etTasksDone, etIssues, etNextPlan;

    // ✅ Correct way to create fragment
    public static SubmitWorkReportFragment newInstance(String token) {
        SubmitWorkReportFragment fragment = new SubmitWorkReportFragment();
        Bundle args = new Bundle();
        args.putString(ARG_TOKEN, token);
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState
    ) {
        View view = inflater.inflate(R.layout.fragment_submit_work_report, container, false);

        if (getArguments() != null) {
            token = getArguments().getString(ARG_TOKEN);
        }

        viewModel = new ViewModelProvider(this)
                .get(SubmitWorkReportViewModel.class);

        etProjectName = view.findViewById(R.id.etProjectName);
        etTasksDone = view.findViewById(R.id.etTasksDone);
        etIssues = view.findViewById(R.id.etIssues);
        etNextPlan = view.findViewById(R.id.etNextPlan);

        view.findViewById(R.id.btnClose)
                .setOnClickListener(v -> getParentFragmentManager().popBackStack());

        view.findViewById(R.id.btnCancel)
                .setOnClickListener(v -> getParentFragmentManager().popBackStack());

        view.findViewById(R.id.btnSubmit)
                .setOnClickListener(v -> submitReport());

        return view;
    }

    private void submitReport() {

        String projectName = etProjectName.getText().toString().trim();
        String tasksDone = etTasksDone.getText().toString().trim();
        String issues = etIssues.getText().toString().trim();
        String nextPlan = etNextPlan.getText().toString().trim();

        if (tasksDone.isEmpty()) {
            Toast.makeText(getContext(), "Tasks Done is required", Toast.LENGTH_SHORT).show();
            return;
        }

        viewModel.submitReport(token, projectName, tasksDone, issues, nextPlan)
                .observe(getViewLifecycleOwner(), response -> {

                    if (response != null && response.isSuccess()) {

                        Toast.makeText(
                                getContext(),
                                response.getMessage(),
                                Toast.LENGTH_LONG
                        ).show();

                        getParentFragmentManager().popBackStack();

                    } else {
                        Toast.makeText(
                                getContext(),
                                "Submission failed",
                                Toast.LENGTH_LONG
                        ).show();
                    }
                });
    }
}


//package com.tpipay.hrportal;
//
//import android.os.Bundle;
//import android.view.LayoutInflater;
//import android.view.View;
//import android.view.ViewGroup;
//import android.widget.EditText;
//import android.widget.Toast;
//
//import androidx.fragment.app.Fragment;
//import androidx.lifecycle.ViewModelProvider;
//
//public class SubmitWorkReportFragment extends Fragment {
//
//    private SubmitWorkReportViewModel viewModel;
//    private String token;
//
//    private EditText etProjectName, etTasksDone, etIssues, etNextPlan;
//
//    @Override
//    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
//        View view = inflater.inflate(R.layout.fragment_submit_work_report, container, false);
//
//        token = getArguments().getString("token");
//        viewModel = new ViewModelProvider(this).get(SubmitWorkReportViewModel.class);
//
//        etProjectName = view.findViewById(R.id.etProjectName);
//        etTasksDone = view.findViewById(R.id.etTasksDone);
//        etIssues = view.findViewById(R.id.etIssues);
//        etNextPlan = view.findViewById(R.id.etNextPlan);
//
//        view.findViewById(R.id.btnClose).setOnClickListener(v ->
//                getParentFragmentManager().popBackStack());
//
//        view.findViewById(R.id.btnCancel).setOnClickListener(v ->
//                getParentFragmentManager().popBackStack());
//
//        view.findViewById(R.id.btnSubmit).setOnClickListener(v -> submitReport());
//
//        return view;
//    }
//
//    private void submitReport() {
//        String projectName = etProjectName.getText().toString().trim();
//        String tasksDone = etTasksDone.getText().toString().trim();
//        String issues = etIssues.getText().toString().trim();
//        String nextPlan = etNextPlan.getText().toString().trim();
//
//        if (tasksDone.isEmpty()) {
//            Toast.makeText(getContext(), "Tasks Done is required", Toast.LENGTH_SHORT).show();
//            return;
//        }
//
//        viewModel.submitReport(token, projectName, tasksDone, issues, nextPlan)
//                .observe(getViewLifecycleOwner(), response -> {
//
//                    if (response != null && response.isSuccess()) {
//
//                        Toast.makeText(
//                                getContext(),
//                                response.getMessage(),
//                                Toast.LENGTH_LONG
//                        ).show();
//
//                        getParentFragmentManager().popBackStack();
//
//                    } else {
//                        Toast.makeText(
//                                getContext(),
//                                response != null ? response.getMessage() : "Something went wrong",
//                                Toast.LENGTH_LONG
//                        ).show();
//                    }
//                });
//
//    }
//}
