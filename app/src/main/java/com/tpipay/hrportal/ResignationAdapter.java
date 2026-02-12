package com.tpipay.hrportal;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ResignationAdapter
        extends RecyclerView.Adapter<ResignationAdapter.ViewHolder> {

    private final List<ResignationItem> list;

    public ResignationAdapter(List<ResignationItem> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.row_resignation, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder h, int pos) {

        ResignationItem item = list.get(pos);

        h.tvStatus.setText("Status : " + item.status);
        h.tvDates.setText(
                "Resignation: " + item.resignation_date +
                        " | Last Day: " + item.last_working_date
        );
        h.tvReason.setText("Reason: " + item.reason);
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvStatus, tvDates, tvReason;

        ViewHolder(View v) {
            super(v);
            tvStatus = v.findViewById(R.id.tvStatus);
            tvDates = v.findViewById(R.id.tvDates);
            tvReason = v.findViewById(R.id.tvReason);
        }
    }
}

