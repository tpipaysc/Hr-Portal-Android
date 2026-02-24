package com.tpipay.hrportal;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CheckInOutHistoryAdapter
        extends RecyclerView.Adapter<CheckInOutHistoryAdapter.ViewHolder> {

    private final List<CheckInOutItem> list;

    public CheckInOutHistoryAdapter(List<CheckInOutItem> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_checkin_checkout, parent, false);
        return new ViewHolder(view);
    }


    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        CheckInOutItem item = list.get(position);

        holder.tvCheckIn.setText(
                "Check-In: " +
                        DateTimeUtils.onlyDate(item.getCheckin()) +
                        " " +
                        DateTimeUtils.onlyTime12Hr(item.getCheckin())
        );

        holder.tvCheckOut.setText(
                "Check-Out: " +
                        DateTimeUtils.onlyTime24Hr(item.getCheckout())
        );

        holder.tvTotalTime.setText(
                "Total Time: " +
                        (item.getTotaltime() == null || item.getTotaltime().isEmpty()
                                ? "-"
                                : item.getTotaltime())
        );
    }




    @Override
    public int getItemCount() {
        return list.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvCheckIn, tvCheckOut, tvTotalTime;

        ViewHolder(View itemView) {
            super(itemView);
            tvCheckIn = itemView.findViewById(R.id.tvCheckIn);
            tvCheckOut = itemView.findViewById(R.id.tvCheckOut);
            tvTotalTime = itemView.findViewById(R.id.tvTotalTime);
        }
    }
}

