package com.tpipay.hrportal;

import android.app.DownloadManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Environment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CompanyPoliciesAdapter
        extends RecyclerView.Adapter<CompanyPoliciesAdapter.ViewHolder> {

    private final Context context;
    private final List<PolicyItem> list;

    public CompanyPoliciesAdapter(Context context, List<PolicyItem> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context)
                .inflate(R.layout.row_policy, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder h, int position) {

        PolicyItem item = list.get(position);

        h.tvTitle.setText(item.title);
        h.tvCategory.setText(item.category_label);
        h.tvDesc.setText(item.description);
        h.tvDate.setText("Updated: " + item.updated_at);

        // VIEW PDF
        h.btnView.setOnClickListener(v -> {
            String url = item.pdf_url.replace(" ", "%20");
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            context.startActivity(intent);
        });

        // DOWNLOAD PDF
        h.btnDownload.setOnClickListener(v -> {

            String url = item.pdf_url.replace(" ", "%20");

            DownloadManager.Request request =
                    new DownloadManager.Request(Uri.parse(url));

            request.setTitle(item.title);
            request.setMimeType("application/pdf");
            request.setNotificationVisibility(
                    DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED
            );

            request.setDestinationInExternalPublicDir(
                    Environment.DIRECTORY_DOWNLOADS,
                    item.title.replace(" ", "_") + ".pdf"
            );

            DownloadManager dm =
                    (DownloadManager) context.getSystemService(Context.DOWNLOAD_SERVICE);
            dm.enqueue(request);

            Toast.makeText(context,
                    "Downloading started",
                    Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvTitle, tvCategory, tvDesc, tvDate, btnView, btnDownload;

        ViewHolder(View v) {
            super(v);
            tvTitle = v.findViewById(R.id.tvTitle);
            tvCategory = v.findViewById(R.id.tvCategory);
            tvDesc = v.findViewById(R.id.tvDesc);
            tvDate = v.findViewById(R.id.tvDate);
            btnView = v.findViewById(R.id.btnView);
            btnDownload = v.findViewById(R.id.btnDownload);
        }
    }
}

