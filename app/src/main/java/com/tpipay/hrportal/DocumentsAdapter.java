package com.tpipay.hrportal;

import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;


import android.app.DownloadManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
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

public class DocumentsAdapter extends RecyclerView.Adapter<DocumentsAdapter.ViewHolder> {

    private final Context context;
    private final List<DocumentItem> list;
    private long downloadId = -1;


    public DocumentsAdapter(Context context, List<DocumentItem> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context)
                .inflate(R.layout.row_document, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder h, int position) {

        DocumentItem item = list.get(position);

        h.tvTitle.setText(item.title);
        h.tvType.setText(item.type_label);
        h.tvDate.setText(item.date);
        h.tvDesc.setText(item.description);

        // VIEW PDF
        h.btnView.setOnClickListener(v -> {

            String pdfUrl = item.pdf_url.replace(" ", "%20");
            Uri uri = Uri.parse(pdfUrl);

            try {
                if (isPdfViewerAvailable(context)) {
                    // ✅ PDF viewer exists
                    Intent intent = new Intent(Intent.ACTION_VIEW);
                    intent.setDataAndType(uri, "application/pdf");
                    intent.setFlags(Intent.FLAG_ACTIVITY_NO_HISTORY);
                    context.startActivity(intent);

                } else {
                    // 🌐 No PDF app → open in Chrome
                    Intent intent = new Intent(Intent.ACTION_VIEW, uri);
                    intent.setPackage("com.android.chrome");
                    context.startActivity(intent);
                }

            } catch (Exception e) {
                // 🔁 final fallback
                Intent intent = new Intent(Intent.ACTION_VIEW, uri);
                context.startActivity(intent);
            }
        });

        // DOWNLOAD PDF
        h.btnDownload.setOnClickListener(v -> {

            String pdfUrl = item.pdf_url.replace(" ", "%20");

            DownloadManager.Request request =
                    new DownloadManager.Request(Uri.parse(pdfUrl));

            request.setTitle(item.title);
            request.setDescription("Downloading PDF...");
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

            downloadId = dm.enqueue(request);
        });


    }

    private boolean isPdfViewerAvailable(Context context) {
        Intent intent = new Intent(Intent.ACTION_VIEW);
        intent.setType("application/pdf");
        return intent.resolveActivity(context.getPackageManager()) != null;
    }
    private void registerDownloadReceiver(Context context) {

        BroadcastReceiver receiver = new BroadcastReceiver() {
            @Override
            public void onReceive(Context ctx, Intent intent) {

                long id = intent.getLongExtra(
                        DownloadManager.EXTRA_DOWNLOAD_ID, -1);

                if (id == downloadId) {

                    // ✅ Toast
                    Toast.makeText(ctx,
                            "Download completed",
                            Toast.LENGTH_SHORT).show();

                    // ✅ Auto-open PDF
                    DownloadManager dm =
                            (DownloadManager) ctx.getSystemService(Context.DOWNLOAD_SERVICE);

                    Uri pdfUri = dm.getUriForDownloadedFile(downloadId);

                    Intent openIntent = new Intent(Intent.ACTION_VIEW);
                    openIntent.setDataAndType(pdfUri, "application/pdf");
                    openIntent.setFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);

                    ctx.startActivity(openIntent);
                }
            }
        };

        ContextCompat.registerReceiver(context, receiver, new IntentFilter(DownloadManager.ACTION_DOWNLOAD_COMPLETE), ContextCompat.RECEIVER_EXPORTED);
    }



    @Override
    public int getItemCount() {
        return list.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvTitle, tvType, tvDate, tvDesc, btnView, btnDownload;

        ViewHolder(View v) {
            super(v);
            tvTitle = v.findViewById(R.id.tvTitle);
            tvType = v.findViewById(R.id.tvType);
            tvDate = v.findViewById(R.id.tvDate);
            tvDesc = v.findViewById(R.id.tvDesc);
            btnView = v.findViewById(R.id.btnView);
            btnDownload = v.findViewById(R.id.btnDownload);
        }

    }
}
