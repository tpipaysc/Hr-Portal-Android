package com.tpipay.hrportal;


import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class TaskOverviewAdapter
        extends RecyclerView.Adapter<TaskOverviewAdapter.TaskViewHolder> {

    private List<TaskModel> taskList = new ArrayList<>();

    public void setData(List<TaskModel> list) {
        taskList.clear();
        taskList.addAll(list);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_task_overview, parent, false);
        return new TaskViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull TaskViewHolder holder,
            int position) {

        TaskModel task = taskList.get(position);

        holder.tvTitle.setText(task.getTitle());
        holder.tvStartDate.setText(task.getStartDate());
        holder.tvEndDate.setText(task.getEndDate());

        holder.tvProgress.setText(task.getProgress() + "%");
        holder.progressBar.setProgress(task.getProgress());

        setStatusUI(holder, task.getStatus());
    }

    private void setStatusUI(TaskViewHolder holder, String status) {

        switch (status) {

            case "Completed":
                holder.tvStatus.setText("Completed");
                holder.tvStatus.setBackgroundResource(R.drawable.bg_status_completed);
                holder.progressBar.setProgressTintList(
                        android.content.res.ColorStateList.valueOf(
                                Color.parseColor("#7C5CFC")));
                break;

            case "Processing":
                holder.tvStatus.setText("Processing");
                holder.tvStatus.setBackgroundResource(R.drawable.bg_status_processing);
                holder.progressBar.setProgressTintList(
                        android.content.res.ColorStateList.valueOf(
                                Color.parseColor("#4F46E5")));
                break;

            case "Pending":
                holder.tvStatus.setText("Pending");
                holder.tvStatus.setBackgroundResource(R.drawable.bg_status_pending);
                holder.progressBar.setProgressTintList(
                        android.content.res.ColorStateList.valueOf(
                                Color.parseColor("#64748B")));
                break;
        }
    }


    @Override
    public int getItemCount() {
        return taskList.size();
    }

    // ---------------- VIEW HOLDER ----------------

    static class TaskViewHolder extends RecyclerView.ViewHolder {

        TextView tvTitle, tvStartDate, tvEndDate;
        TextView tvStatus, tvProgress;
        ProgressBar progressBar;

        TaskViewHolder(@NonNull View itemView) {
            super(itemView);

            tvTitle = itemView.findViewById(R.id.tvTaskTitle);
            tvStartDate = itemView.findViewById(R.id.tvStartDate);
            tvEndDate = itemView.findViewById(R.id.tvEndDate);
            tvStatus = itemView.findViewById(R.id.tvStatus);
            tvProgress = itemView.findViewById(R.id.tvProgress);
            progressBar = itemView.findViewById(R.id.progressCircular);
        }
    }
}

