package com.tpipay.hrportal;


import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class HolidayAdapter extends RecyclerView.Adapter<HolidayAdapter.HolidayViewHolder> {

    private List<HolidayModel> holidayList;

    public HolidayAdapter(List<HolidayModel> holidayList) {
        this.holidayList = holidayList;
    }

    @NonNull
    @Override
    public HolidayViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_holiday, parent, false);
        return new HolidayViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HolidayViewHolder holder, int position) {
        HolidayModel holiday = holidayList.get(position);

        holder.tvDate.setText(holiday.getDate());
        holder.tvDay.setText(holiday.getDay());
        holder.tvHolidayName.setText(holiday.getHolidayName());
        holder.tvType.setText(holiday.getHolidayType());
    }

    @Override
    public int getItemCount() {
        return holidayList.size();
    }

    public void updateList(List<HolidayModel> list) {
        this.holidayList = list;
        notifyDataSetChanged();
    }


    public static class HolidayViewHolder extends RecyclerView.ViewHolder {
        TextView tvDate, tvDay, tvHolidayName, tvType;

        public HolidayViewHolder(@NonNull View itemView) {
            super(itemView);
            tvDate = itemView.findViewById(R.id.tvDate);
            tvDay = itemView.findViewById(R.id.tvDay);
            tvHolidayName = itemView.findViewById(R.id.tvHolidayName);
            // Assuming the 'Company' badge has the ID tvType
            tvType = itemView.findViewById(R.id.tvType);
        }
    }
}
