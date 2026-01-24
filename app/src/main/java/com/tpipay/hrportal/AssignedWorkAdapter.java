package com.tpipay.hrportal;

import android.graphics.Color;
import android.graphics.Typeface;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.PopupMenu;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class AssignedWorkAdapter
        extends RecyclerView.Adapter<AssignedWorkAdapter.ViewHolder> {
    private OnUpdateClickListener listener;

    public AssignedWorkAdapter(OnUpdateClickListener listener) {
        this.listener = listener;
    }

    public interface OnUpdateClickListener {
        void onUpdate(AssignedWork work, String status, String note);
    }


    private final List<AssignedWork> list = new ArrayList<>();

    public void setData(List<AssignedWork> data) {
        list.clear();
        if (data != null) list.addAll(data);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_assigned_work_row, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder h, int i) {
        AssignedWork w = list.get(i);

        h.tvDate.setText(boldLabel("Date : ", w.work_date));
        h.tvProject.setText(boldLabel("Project Name : ", w.project_name));
        h.tvDetails.setText(boldLabel("", w.work_details));
        h.tvNotes.setText(boldLabel("", w.notes == null ? "-" : w.notes));

        // Status text + color
        h.tvStatus.setText(boldLabel("Status : ", w.status));

        if (w.status != null) {
            switch (w.status.toLowerCase()) {
                case "completed":
                    h.tvStatus.setTextColor(Color.parseColor("#198754")); // green
                    break;

                case "pending":
                    h.tvStatus.setTextColor(Color.parseColor("#DC3545")); // red
                    break;

                case "in progress":
                    h.tvStatus.setTextColor(Color.parseColor("#FFC107")); // yellow
                    break;

                default:
                    h.tvStatus.setTextColor(Color.BLACK);
            }


        }

        h.tvStatusSelect.setText(w.status); // default value

        h.tvStatusSelect.setOnClickListener(v -> {
            PopupMenu popup = new PopupMenu(v.getContext(), v);
            popup.getMenu().add("Pending");
            popup.getMenu().add("In Progress");
            popup.getMenu().add("Completed");

            popup.setOnMenuItemClickListener(item -> {
                String selectedStatus = item.getTitle().toString();
                h.tvStatusSelect.setText(selectedStatus);

                // Change color
                switch (selectedStatus.toLowerCase()) {
                    case "completed":
                        h.tvStatusSelect.setTextColor(Color.parseColor("#198754"));
                        break;
                    case "pending":
                        h.tvStatusSelect.setTextColor(Color.parseColor("#DC3545"));
                        break;
                    case "in progress":
                        h.tvStatusSelect.setTextColor(Color.parseColor("#FFC107"));
                        break;
                }
                return true;
            });

            popup.show();
        });

        h.btnUpdate.setOnClickListener(v -> {

            Log.d("BTN_UPDATE", "Update clicked for workId = " + w.id);

            String selectedStatus = h.tvStatusSelect.getText().toString();
            String note = h.etNote.getText().toString().trim();

//            if (note.isEmpty()) {
//                h.etNote.setError("Enter note");
//                return;
//            }

            if (listener != null) {
                listener.onUpdate(w, selectedStatus, note);
            }
        });



    }

    private SpannableString boldLabel(String label, String value) {
        String fullText = label + value;
        SpannableString ss = new SpannableString(fullText);
        ss.setSpan(
                new StyleSpan(Typeface.BOLD),
                0,
                label.length(),
                Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
        );
        return ss;
    }


    @Override
    public int getItemCount() {
        return list.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvDate, tvProject, tvDetails, tvStatus, tvNotes;
        TextView tvStatusSelect;
        EditText etNote;
        TextView btnUpdate;


        ViewHolder(View v) {
            super(v);
            tvDate = v.findViewById(R.id.tvDate);
            tvProject = v.findViewById(R.id.tvProject);
            tvDetails = v.findViewById(R.id.tvDetails);
            tvStatus = v.findViewById(R.id.tvStatus);
            tvNotes = v.findViewById(R.id.tvNotes);
            tvStatusSelect = v.findViewById(R.id.tvStatusSelect);
            etNote = v.findViewById(R.id.etNote);
            btnUpdate = v.findViewById(R.id.btnUpdate);

        }
    }
}

