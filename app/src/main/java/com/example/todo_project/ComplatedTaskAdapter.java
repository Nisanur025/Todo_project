package com.example.todo_project;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;


public class ComplatedTaskAdapter extends RecyclerView.Adapter<ComplatedTaskAdapter.ComplatedTaskViewHolder> {

    private List<TaskModel> tamamlananGorevler;
    private Context context;
    private VTHelper vtHelper;

    public ComplatedTaskAdapter(List<TaskModel> tamamlananGorevler, Context context) {
        this.tamamlananGorevler = tamamlananGorevler;
        this.context = context;
        this.vtHelper = new VTHelper(context);
    }

    @NonNull
    @Override
    public ComplatedTaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_complated_task, parent, false);
        return new ComplatedTaskViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ComplatedTaskViewHolder holder, int position) {
        TaskModel task = tamamlananGorevler.get(position);

        holder.tvTitle.setText(task.getTitle());
        holder.tvDetail.setText(task.getDetail());

        // CHECKMARK İCONU GÖSTER
        holder.ivCheckbox.setImageResource(R.drawable.outline_check_box_24);

        // Silme butonuna tıklandığında
        holder.btnSil.setOnClickListener(v -> {
            int id = task.getId();

            // Veri tabanından sil
            boolean silindi = vtHelper.goreviSil(id);

            if (silindi) {
                // Listeden kaldır
                tamamlananGorevler.remove(position);
                // UI'yi güncelle
                notifyItemRemoved(position);
                notifyItemRangeChanged(position, tamamlananGorevler.size());

                // Toast ile bildir
                Toast.makeText(context, "Görev silindi ", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(context, "Silme işlemi başarısız", Toast.LENGTH_SHORT).show();
            }
        });

        // Geri al butonuna tıklandığında (Tamamlandı -> Yapılacak)
        holder.btnGeriAl.setOnClickListener(v -> {
            int taskId = task.getId();

            // Görevin durumunu 0'a güncelle (Yapılacak)
            boolean basarili = vtHelper.gorevDurumGuncelle(taskId, 0);

            if (basarili) {
                Toast.makeText(context, "Görev yapılacak olarak işaretlendi", Toast.LENGTH_SHORT).show();

                // Listeden kaldır
                tamamlananGorevler.remove(position);
                notifyItemRemoved(position);
                notifyItemRangeChanged(position, tamamlananGorevler.size());
            } else {
                Toast.makeText(context, "İşlem başarısız", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return tamamlananGorevler.size();
    }

    public static class ComplatedTaskViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvDetail, tvDate;
        ImageView ivCheckbox;
        ImageButton btnSil, btnGeriAl;

        public ComplatedTaskViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tv_task_title);
            tvDetail = itemView.findViewById(R.id.tv_task_detail);
            tvDate = itemView.findViewById(R.id.tv_task_Date);
            ivCheckbox = itemView.findViewById(R.id.ivCheckbox);
            btnSil = itemView.findViewById(R.id.btn_delete_task);
            btnGeriAl = itemView.findViewById(R.id.btn_revert_task);
        }
    }
}