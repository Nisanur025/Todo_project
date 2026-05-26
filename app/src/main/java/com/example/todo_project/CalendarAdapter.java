package com.example.todo_project;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class CalendarAdapter extends RecyclerView.Adapter<CalendarAdapter.CalendarViewHolder> {

    private final ArrayList<GunModeli> gunListesi;

    public CalendarAdapter(ArrayList<GunModeli> gunListesi) {
        this.gunListesi = gunListesi;
    }

    @NonNull
    @Override
    public CalendarViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.calendar_cell, parent, false);
        return new CalendarViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CalendarViewHolder holder, int position) {
        GunModeli gun = gunListesi.get(position);
        holder.tvGunAdi.setText(gun.getGunAdi());
        holder.tvGunNo.setText(gun.getGunNo());
    }

    @Override
    public int getItemCount() {
        return gunListesi.size();
    }

    public static class CalendarViewHolder extends RecyclerView.ViewHolder {
        TextView tvGunAdi, tvGunNo;

        public CalendarViewHolder(@NonNull View itemView) {
            super(itemView);
            tvGunAdi = itemView.findViewById(R.id.cellDateText);
            tvGunNo = itemView.findViewById(R.id.cellDayText);
        }
    }
}