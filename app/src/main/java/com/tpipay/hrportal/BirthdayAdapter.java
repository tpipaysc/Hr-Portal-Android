package com.tpipay.hrportal;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class BirthdayAdapter
        extends RecyclerView.Adapter<BirthdayAdapter.BirthdayVH> {

    private final List<BirthdayModel> list;

    public BirthdayAdapter(List<BirthdayModel> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public BirthdayVH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_birthday, parent, false);
        return new BirthdayVH(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BirthdayVH holder, int position) {
        BirthdayModel model = list.get(position);
        holder.tvName.setText(model.getName());
        holder.tvdate.setText(model.getFormattedDate());
    }


    @Override
    public int getItemCount() {
        return list.size();
    }

    static class BirthdayVH extends RecyclerView.ViewHolder {

        TextView tvName, tvdate;

        BirthdayVH(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvName);
            tvdate = itemView.findViewById(R.id.tvdate);
        }
    }
}

