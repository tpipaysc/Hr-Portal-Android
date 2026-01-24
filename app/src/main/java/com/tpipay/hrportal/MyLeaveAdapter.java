package com.tpipay.hrportal;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MyLeaveAdapter
        extends RecyclerView.Adapter<MyLeaveAdapter.ViewHolder> {

    private final List<LeaveItem> list;

    public MyLeaveAdapter(List<LeaveItem> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_my_leave, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder, int position) {

        LeaveItem item = list.get(position);

        // Request Date (created_at → yyyy-MM-dd)
        if (item.created_at != null && item.created_at.length() >= 10) {
            holder.tvRequestDate.setText(
                    item.created_at.substring(0, 10));
        }

        // Leave Type (API → UI)
        holder.tvLeaveType.setText(
                formatLeaveType(item.leave_type));

        // Date Range
        holder.tvDateRange.setText(
                item.from_date + " → " + item.to_date);

        // Reason
        holder.tvReason.setText(item.reason);

        // Status
        holder.tvStatus.setText(item.status);

        // Status background
        switch (item.status.toLowerCase()) {
            case "approved":
                holder.tvStatus.setBackgroundResource(
                        R.drawable.bg_status_approved);
                break;

            case "rejected":
                holder.tvStatus.setBackgroundResource(
                        R.drawable.bg_status_rejected);
                break;

            default:
                holder.tvStatus.setBackgroundResource(
                        R.drawable.bg_status_pending_);
                break;
        }
    }

    @Override
    public int getItemCount() {
        return list == null ? 0 : list.size();
    }

    // ---------- Helper ----------
    private String formatLeaveType(String type) {
        if (type == null) return "";

        switch (type) {
            case "full_day":
                return "Full Day Leave";
            case "half_day":
                return "Half Day Leave";
            case "work_from_home":
                return "Work From Home";
            default:
                return type.replace("_", " ");
        }
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvRequestDate,
                tvLeaveType,
                tvDateRange,
                tvReason,
                tvStatus;

        ViewHolder(View itemView) {
            super(itemView);

            tvRequestDate = itemView.findViewById(R.id.tvRequestDate);
            tvLeaveType = itemView.findViewById(R.id.tvLeaveType);
            tvDateRange = itemView.findViewById(R.id.tvDateRange);
            tvReason = itemView.findViewById(R.id.tvReason);
            tvStatus = itemView.findViewById(R.id.tvStatus);
        }
    }
}
