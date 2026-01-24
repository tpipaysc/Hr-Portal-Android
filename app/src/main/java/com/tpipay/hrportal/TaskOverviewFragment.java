package com.tpipay.hrportal;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class TaskOverviewFragment extends Fragment {

    private RecyclerView rvTaskOverview;
    private ImageView btnBack;
    private TaskOverviewAdapter adapter;


    private TextView tabAll, tabCompleted, tabProcessing, tabPending;

    private List<TaskModel> allTasks = new ArrayList<>();

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_task_overview, container, false);

        initViews(view);
        setupRecycler();
        loadDummyData();
        setupTabClicks();

        return view;
    }

    // ---------------- INIT ----------------

    private void initViews(View view) {
        rvTaskOverview = view.findViewById(R.id.rvTaskOverview);

        tabAll = view.findViewById(R.id.tabAll);
        tabCompleted = view.findViewById(R.id.tabCompleted);
        tabProcessing = view.findViewById(R.id.tabProcessing);
        tabPending = view.findViewById(R.id.tabPending);
        btnBack = view.findViewById(R.id.btnBack);

//        btnBack.setOnClickListener(v ->
//                requireActivity().getSupportFragmentManager()
//                        .beginTransaction()
//                        .replace(R.id.fragment_container, new DashboardFragment())
//                        .commit()
//        );
    }

    private void setupRecycler() {
        rvTaskOverview.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new TaskOverviewAdapter();
        rvTaskOverview.setAdapter(adapter);
    }

    // ---------------- DATA ----------------

    private void loadDummyData() {
        allTasks.clear();

        allTasks.add(new TaskModel(
                "Hr Portal UI Design",
                "12-03-2025",
                "12-30-2025",
                100,
                "Completed"
        ));

        allTasks.add(new TaskModel(
                "Hr Portal UI Design",
                "12-03-2025",
                "12-30-2025",
                80,
                "Processing"
        ));

        allTasks.add(new TaskModel(
                "Hr Portal UI Design",
                "12-03-2025",
                "12-30-2025",
                0,
                "Pending"
        ));

        allTasks.add(new TaskModel(
                "Hr Portal UI Design",
                "12-03-2025",
                "12-30-2025",
                0,
                "Pending"
        ));

        adapter.setData(allTasks);
    }

    // ---------------- FILTER ----------------

    private void setupTabClicks() {

        tabAll.setOnClickListener(v -> {
            setActiveTab(tabAll);
            adapter.setData(allTasks);
        });

        tabCompleted.setOnClickListener(v -> {
            setActiveTab(tabCompleted);
            filterByStatus("Completed");
        });

        tabProcessing.setOnClickListener(v -> {
            setActiveTab(tabProcessing);
            filterByStatus("Processing");
        });

        tabPending.setOnClickListener(v -> {
            setActiveTab(tabPending);
            filterByStatus("Pending");
        });
    }

    private void filterByStatus(String status) {
        List<TaskModel> filtered = new ArrayList<>();

        for (TaskModel task : allTasks) {
            if (task.getStatus().equalsIgnoreCase(status)) {
                filtered.add(task);
            }
        }

        adapter.setData(filtered);
    }

    private void setActiveTab(TextView active) {
        tabAll.setBackgroundResource(R.drawable.bg_tab);
        tabCompleted.setBackgroundResource(R.drawable.bg_tab);
        tabProcessing.setBackgroundResource(R.drawable.bg_tab);
        tabPending.setBackgroundResource(R.drawable.bg_tab);

        tabAll.setTextColor(requireContext().getColor(R.color.gray));
        tabCompleted.setTextColor(requireContext().getColor(R.color.gray));
        tabProcessing.setTextColor(requireContext().getColor(R.color.gray));
        tabPending.setTextColor(requireContext().getColor(R.color.gray));

        active.setBackgroundResource(R.drawable.bg_tab_active);
        active.setTextColor(requireContext().getColor(R.color.white));
    }



}




