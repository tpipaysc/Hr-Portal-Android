package com.tpipay.hrportal;

import android.app.DownloadManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Environment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CertificatesAdapter
        extends RecyclerView.Adapter<CertificatesAdapter.VH> {

    // 🔔 Callback interface
    public interface OnCertificateActionListener {
        void onDelete(int id, int position);
    }

    private final Context context;
    private final List<CertificateItem> list;
    private final OnCertificateActionListener listener;

    public CertificatesAdapter(Context context,
                               List<CertificateItem> list,
                               OnCertificateActionListener listener) {
        this.context = context;
        this.list = list;
        this.listener = listener;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context)
                .inflate(R.layout.row_certificate, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        CertificateItem item = list.get(position);

        h.tvName.setText(item.document_name);
        h.tvDate.setText(item.uploaded_at);

        // 👁 View (PDF / Image)
        h.btnView.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setData(Uri.parse(item.file_url));
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            context.startActivity(intent);
        });

        // ⬇ Download
        h.btnDownload.setOnClickListener(v -> {
            DownloadManager.Request request =
                    new DownloadManager.Request(Uri.parse(item.file_url));
            request.setTitle(item.document_name);
            request.setDescription("Downloading certificate...");
            request.setNotificationVisibility(
                    DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED);
            request.setDestinationInExternalPublicDir(
                    Environment.DIRECTORY_DOWNLOADS,
                    item.document_name + getExtension(item.file_url));

            DownloadManager dm =
                    (DownloadManager) context.getSystemService(Context.DOWNLOAD_SERVICE);
            dm.enqueue(request);

            Toast.makeText(context,
                    "Download started", Toast.LENGTH_SHORT).show();
        });

        // 🗑 Delete
        h.btnDelete.setOnClickListener(v -> {
            new AlertDialog.Builder(context)
                    .setTitle("Delete Certificate")
                    .setMessage("Are you sure you want to delete this certificate?")
                    .setPositiveButton("Yes", (dialog, which) -> {
                        if (listener != null) {
                            listener.onDelete(item.id, position);
                        }
                    })
                    .setNegativeButton("No", null)
                    .show();
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    // 📁 File extension helper
    private String getExtension(String url) {
        if (url.contains(".")) {
            return url.substring(url.lastIndexOf("."));
        }
        return ".pdf";
    }

    static class VH extends RecyclerView.ViewHolder {
        TextView tvName, tvDate;
        ImageView btnView, btnDownload, btnDelete;

        VH(@NonNull View v) {
            super(v);
            tvName = v.findViewById(R.id.tvName);
            tvDate = v.findViewById(R.id.tvDate);
            btnView = v.findViewById(R.id.btnView);
            btnDownload = v.findViewById(R.id.btnDownload);
            btnDelete = v.findViewById(R.id.btnDelete);
        }
    }
}


//package com.tpipay.hrportal;
//
//import android.app.DownloadManager;
//import android.content.Context;
//import android.content.Intent;
//import android.net.Uri;
//import android.os.Environment;
//import android.view.LayoutInflater;
//import android.view.View;
//import android.view.ViewGroup;
//import android.widget.ImageView;
//import android.widget.TextView;
//import android.widget.Toast;
//
//import androidx.annotation.NonNull;
//import androidx.recyclerview.widget.RecyclerView;
//
//import java.util.List;
//
//public class CertificatesAdapter
//        extends RecyclerView.Adapter<CertificatesAdapter.VH> {
//
//    private final Context context;
//    private final List<CertificateItem> list;
//
//    public CertificatesAdapter(Context context, List<CertificateItem> list) {
//        this.context = context;
//        this.list = list;
//    }
//
//    @NonNull
//    @Override
//    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
//        View v = LayoutInflater.from(context)
//                .inflate(R.layout.row_certificate, parent, false);
//        return new VH(v);
//    }
//
//    @Override
//    public void onBindViewHolder(@NonNull VH h, int i) {
//        CertificateItem item = list.get(i);
//
//        h.tvName.setText(item.document_name);
//        h.tvDate.setText(item.uploaded_at);
//
//        // 👁 View PDF
//        h.btnView.setOnClickListener(v -> {
//            Intent intent = new Intent(Intent.ACTION_VIEW);
//            intent.setDataAndType(Uri.parse(item.file_url), "application/pdf");
//            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
//            context.startActivity(intent);
//        });
//
//        // ⬇ Download PDF
//        h.btnDownload.setOnClickListener(v -> {
//            DownloadManager.Request request =
//                    new DownloadManager.Request(Uri.parse(item.file_url));
//            request.setTitle("Downloading Certificate");
//            request.setNotificationVisibility(
//                    DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED);
//            request.setDestinationInExternalPublicDir(
//                    Environment.DIRECTORY_DOWNLOADS,
//                    item.document_name + ".pdf");
//
//            DownloadManager dm =
//                    (DownloadManager) context.getSystemService(Context.DOWNLOAD_SERVICE);
//            dm.enqueue(request);
//
//            Toast.makeText(context,
//                    "Download started", Toast.LENGTH_SHORT).show();
//        });
//
//
//
//    }
//
//    @Override
//    public int getItemCount() {
//        return list.size();
//    }
//
//    static class VH extends RecyclerView.ViewHolder {
//        TextView tvName, tvDate;
//        ImageView btnView, btnDownload,btnDelete;;
//
//        VH(View v) {
//            super(v);
//            tvName = v.findViewById(R.id.tvName);
//            tvDate = v.findViewById(R.id.tvDate);
//            btnView = v.findViewById(R.id.btnView);
//            btnDownload = v.findViewById(R.id.btnDownload);
//            btnDelete = v.findViewById(R.id.btnDelete);
//
//        }
//    }
//}
