package com.tpipay.hrportal;

import static android.content.Context.MODE_PRIVATE;

import androidx.fragment.app.Fragment;


import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class CheckInOutHistoryFragment extends Fragment {

    private RecyclerView rvHistory;
    private LinearLayout layoutEmpty;
    private CheckInOutHistoryViewModel viewModel;
    private String token;
    private ImageView btnBack;


    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_checkin_checkout_history,
                container,
                false
        );

        rvHistory = view.findViewById(R.id.rvCheckInOutHistory);
        layoutEmpty = view.findViewById(R.id.layoutEmptyState);
        btnBack = view.findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v ->
                requireActivity()
                        .getSupportFragmentManager()
                        .popBackStack()
        );

        rvHistory.setLayoutManager(
                new LinearLayoutManager(requireContext())
        );

        SharedPreferences prefs =
                requireContext().getSharedPreferences("APP_PREF", MODE_PRIVATE);
        token = prefs.getString("token", "");

        viewModel = new ViewModelProvider(this)
                .get(CheckInOutHistoryViewModel.class);

        observeHistory();

        return view;
    }

    private void observeHistory() {

        viewModel.getHistory(token)
                .observe(getViewLifecycleOwner(), list -> {

                    if (list == null || list.isEmpty()) {

                        layoutEmpty.setVisibility(View.VISIBLE);
                        rvHistory.setVisibility(View.GONE);

                    } else {

                        layoutEmpty.setVisibility(View.GONE);
                        rvHistory.setVisibility(View.VISIBLE);

                        rvHistory.setAdapter(
                                new CheckInOutHistoryAdapter(list)
                        );
                    }
                });
    }
}


