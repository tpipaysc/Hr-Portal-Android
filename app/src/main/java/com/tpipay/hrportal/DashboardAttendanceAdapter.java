//package com.tpipay.hrportal;
//
//import android.view.LayoutInflater;
//import android.view.View;
//import android.view.ViewGroup;
//import android.widget.TextView;
package com.tpipay.hrportal;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class DashboardAttendanceAdapter
        extends RecyclerView.Adapter<DashboardAttendanceAdapter.ViewHolder> {

    private final List<AttendanceDayModel> list;

    // 🔹 Date formatters
    private final SimpleDateFormat apiFormat =
            new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());

    private final SimpleDateFormat displayFormat =
            new SimpleDateFormat("d MMM", Locale.getDefault());

    public DashboardAttendanceAdapter(List<AttendanceDayModel> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_last7days_attendance, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder, int position) {

        AttendanceDayModel model = list.get(position);

        // 🔹 Format date → "1 Dec"
        holder.tvDate.setText(formatDate(model.getDate()));

        holder.tvStatus.setText(model.getStatus());

        if ("Present".equalsIgnoreCase(model.getStatus())) {
            holder.tvStatus.setBackgroundResource(R.drawable.bg_status_success);
        } else {
            holder.tvStatus.setBackgroundResource(R.drawable.bg_status_failure);
        }
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    // ==========================
    // 🔹 Date formatter function
    // ==========================
    private String formatDate(String apiDate) {
        try {
            Date date = apiFormat.parse(apiDate);
            return displayFormat.format(date);
        } catch (ParseException e) {
            return apiDate; // fallback
        }
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvDate, tvStatus;

        ViewHolder(View itemView) {
            super(itemView);
            tvDate = itemView.findViewById(R.id.tvDate);
            tvStatus = itemView.findViewById(R.id.tvStatus);
        }
    }
}


//
//import androidx.annotation.NonNull;
//import androidx.recyclerview.widget.RecyclerView;
//
//import java.util.List;
//
//public class DashboardAttendanceAdapter
//        extends RecyclerView.Adapter<DashboardAttendanceAdapter.ViewHolder> {
//
//    private final List<AttendanceDayModel> list;
//
//    public DashboardAttendanceAdapter(List<AttendanceDayModel> list) {
//        this.list = list;
//    }
//
//    @NonNull
//    @Override
//    public ViewHolder onCreateViewHolder(
//            @NonNull ViewGroup parent, int viewType) {
//
//        View view = LayoutInflater.from(parent.getContext())
//                .inflate(R.layout.item_last7days_attendance, parent, false);
//
//        return new ViewHolder(view);
//    }
//
//    @Override
//    public void onBindViewHolder(
//            @NonNull ViewHolder holder, int position) {
//
//        AttendanceDayModel model = list.get(position);
//
//        holder.tvDate.setText(model.getDate());
//        holder.tvStatus.setText(model.getStatus());
//
//        if ("Present".equalsIgnoreCase(model.getStatus())) {
//            holder.tvStatus.setBackgroundResource(R.drawable.bg_status_success);
//        } else {
//            holder.tvStatus.setBackgroundResource(R.drawable.bg_status_failure);
//        }
//    }
//
//    @Override
//    public int getItemCount() {
//        return list.size();
//    }
//
//    static class ViewHolder extends RecyclerView.ViewHolder {
//
//        TextView tvDate, tvStatus;
//
//        ViewHolder(View itemView) {
//            super(itemView);
//            tvDate = itemView.findViewById(R.id.tvDate);
//            tvStatus = itemView.findViewById(R.id.tvStatus);
//        }
//    }
//}
//
//
//
