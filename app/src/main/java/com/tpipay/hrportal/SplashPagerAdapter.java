package com.tpipay.hrportal;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class SplashPagerAdapter extends RecyclerView.Adapter<SplashPagerAdapter.VH> {

    int[] layouts = {
            R.layout.splash_1,
            R.layout.splash_2,
            R.layout.splash_3,
            R.layout.splash_4
    };

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(layouts[viewType], parent, false);
        return new VH(view);
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {}

    @Override
    public int getItemCount() {
        return layouts.length;
    }

    @Override
    public int getItemViewType(int position) {
        return position;
    }

    static class VH extends RecyclerView.ViewHolder {
        VH(View itemView) {
            super(itemView);
        }
    }
}

