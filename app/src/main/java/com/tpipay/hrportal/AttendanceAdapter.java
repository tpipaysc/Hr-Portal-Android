package com.tpipay.hrportal;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class AttendanceAdapter
        extends RecyclerView.Adapter<AttendanceAdapter.ViewHolder> {

    private List<AttendanceItem> list;

    public AttendanceAdapter(List<AttendanceItem> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_attendance_row, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder h, int position) {

        AttendanceItem item = list.get(position);

        h.tvDate.setText("Date : " + item.getAttendance_date());
        h.tvStatus.setText("Status : " + item.getStatus());
        h.tvInTime.setText("In Time : " + item.getIn_time());
        h.tvOutTime.setText("Out Time : " + item.getOut_time());

        // 🔹 Calculate working hours
        String workingHours = calculateHours(
                item.getIn_time(),
                item.getOut_time()
        );

        h.tvWorkingHours.setText("Working Hours : " + workingHours);

        // 🔹 Status color
        if ("Present".equalsIgnoreCase(item.getStatus())) {
            h.tvStatus.setTextColor(Color.parseColor("#198754")); // green
        } else {
            h.tvStatus.setTextColor(Color.parseColor("#DC3545")); // red
        }
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvDate, tvStatus, tvInTime, tvOutTime, tvWorkingHours;

        ViewHolder(View v) {
            super(v);
            tvDate = v.findViewById(R.id.tvDate);
            tvStatus = v.findViewById(R.id.tvStatus);
            tvInTime = v.findViewById(R.id.tvInTime);
            tvOutTime = v.findViewById(R.id.tvOutTime);
            tvWorkingHours = v.findViewById(R.id.tvWorkingHours);
        }
    }

    // 🔹 Working hours calculation
    private String calculateHours(String in, String out) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss", Locale.getDefault());
            Date inTime = sdf.parse(in);
            Date outTime = sdf.parse(out);

            long diff = outTime.getTime() - inTime.getTime();
            long hours = diff / (1000 * 60 * 60);
            long minutes = (diff / (1000 * 60)) % 60;

            return String.format(Locale.getDefault(),
                    "%02d:%02d hrs", hours, minutes);

        } catch (Exception e) {
            return "-";
        }
    }
}

//
//public class AttendanceAdapter
//        extends RecyclerView.Adapter<AttendanceAdapter.ViewHolder> {
//
//    private List<AttendanceItem> list;
//
//    public AttendanceAdapter(List<AttendanceItem> list) {
//        this.list = list;
//    }
//
//    @NonNull
//    @Override
//    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
//        View view = LayoutInflater.from(parent.getContext())
//                .inflate(R.layout.item_attendance_row, parent, false);
//
//        return new ViewHolder(view);
//    }
//
//    @Override
//    public void onBindViewHolder(@NonNull ViewHolder h, int position) {
//
//        AttendanceItem item = list.get(position);
//
//        h.tvDate.setText(item.getAttendance_date());
//        h.tvStatus.setText(item.getStatus());
//        h.tvInOut.setText(
//                item.getIn_time() + " - " + item.getOut_time()
//        );
//    }
//
//    @Override
//    public int getItemCount() {
//        return list.size();
//    }
//
//    static class ViewHolder extends RecyclerView.ViewHolder {
//
//        TextView tvDate, tvStatus, tvInOut;
//
//        ViewHolder(View v) {
//            super(v);
//            tvDate = v.findViewById(R.id.tvDate);
//            tvStatus = v.findViewById(R.id.tvStatus);
//            tvInOut = v.findViewById(R.id.tvInOut);
//        }
//    }
//}
//
