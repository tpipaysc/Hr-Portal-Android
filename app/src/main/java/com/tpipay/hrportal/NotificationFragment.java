package com.tpipay.hrportal;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class NotificationFragment extends Fragment {

    private RecyclerView rvNotifications;
    private NotificationAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_notification, container, false);

        rvNotifications = view.findViewById(R.id.rvNotifications);
        rvNotifications.setLayoutManager(new LinearLayoutManager(getContext()));

        setupDummyData();

        return view;
    }

    private void setupDummyData() {
        List<NotificationModel> list = new ArrayList<>();

        // Matching the UI examples you provided
        list.add(new NotificationModel("Reminder for your meetings",
                "Learn more about managing account info and activity",
                "9min ago", "2", R.drawable.ic_bell));

        list.add(new NotificationModel("Robert mentioned you!",
                "Check the latest comments on the HR Portal project",
                "14min ago", "1", R.drawable.ic_box));

        list.add(new NotificationModel("Reminder for your serial",
                "Looking forward to it",
                "9min ago", "2", R.drawable.ic_user));

        adapter = new NotificationAdapter(list);
        rvNotifications.setAdapter(adapter);
    }
}