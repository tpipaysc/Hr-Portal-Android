package com.tpipay.hrportal;

import android.graphics.Color;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MyWorkReportAdapter
        extends RecyclerView.Adapter<MyWorkReportAdapter.ViewHolder> {

    private List<MyWorkReport> list = new ArrayList<>();

    public void setData(List<MyWorkReport> data) {
        list = data;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_work_report_row, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder h, int i) {
        MyWorkReport m = list.get(i);

        h.tvDate.setText(
                getStyledText("Date : ", m.report_date)
        );

        h.tvProject.setText(
                getStyledText("Project Name : ", m.project_name)
        );

        h.tvTask.setText(
                getStyledText("", m.tasks_done)
        );

        h.tvIssue.setText(
                getStyledText("Issue : ", m.issues == null ? "None" : m.issues)
        );

        h.tvNext.setText(
                getStyledText("", m.next_plan == null ? "-" : m.next_plan)
        );
    }

    private SpannableString getStyledText(String label, String value) {

        SpannableString spannable =
                new SpannableString(label + value);

        // Bold label
        spannable.setSpan(
                new StyleSpan(Typeface.BOLD),
                0,
                label.length(),
                Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
        );

        // Color label (Blue – change if needed)
        spannable.setSpan(
                new ForegroundColorSpan(Color.parseColor("#FF000000")),
                0,
                label.length(),
                Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
        );

        return spannable;
    }



    @Override
    public int getItemCount() {
        return list == null ? 0 : list.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvDate, tvProject, tvTask, tvIssue, tvNext;

        ViewHolder(View v) {
            super(v);
            tvDate = v.findViewById(R.id.tvDate);
            tvProject = v.findViewById(R.id.tvProject);
            tvTask = v.findViewById(R.id.tvTask);
            tvIssue = v.findViewById(R.id.tvIssue);
            tvNext = v.findViewById(R.id.tvNext);
        }
    }
}

