package com.example.todo_project;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.TaskViewHolder> {

    private List<TaskModel> gorevler;
    private Context context;
    private VTHelper vtHelper;

    public TaskAdapter(List<TaskModel> gorevler, Context context) {
        this.gorevler = gorevler;
        this.context = context;
        this.vtHelper = new VTHelper(context);
    }

    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_task, parent, false);
        return new TaskViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull final TaskViewHolder holder, int position) {
        final TaskModel task = gorevler.get(position);

        holder.tvTitle.setText(task.getTitle());
        holder.tvDetail.setText(task.getDetail());

        holder.checkbox.setOnCheckedChangeListener(null);
        holder.checkbox.setChecked(false);

        // CHECKBOX DEĞİŞİKLİĞİ KONTROLÜ
        holder.checkbox.setOnCheckedChangeListener(new android.widget.CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(android.widget.CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    // Tıklanma anındaki GÜNCEL pozisyonu alıyoruz
                    int currentPosition = holder.getAdapterPosition();
                    if (currentPosition == androidx.recyclerview.widget.RecyclerView.NO_POSITION) return;

                    TaskModel currentTask = gorevler.get(currentPosition);
                    int taskId = currentTask.getId();
                    boolean basarili = vtHelper.gorevDurumGuncelle(taskId, 1);

                    if (basarili) {
                        Toast.makeText(context, "Görev tamamlandı!", Toast.LENGTH_SHORT).show();

                        // Güncel pozisyondan kaldır
                        gorevler.remove(currentPosition);
                        notifyItemRemoved(currentPosition);
                        notifyItemRangeChanged(currentPosition, gorevler.size());
                    } else {
                        Toast.makeText(context, "İşlem başarısız", Toast.LENGTH_SHORT).show();

                        holder.checkbox.setOnCheckedChangeListener(null);
                        holder.checkbox.setChecked(false);
                        holder.checkbox.setOnCheckedChangeListener(this);
                    }
                }
            }
        });

        // SİLME BUTONU
        holder.btnSil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Tıklanma anındaki GÜNCEL pozisyonu alıyoruz
                int currentPosition = holder.getAdapterPosition();
                if (currentPosition == androidx.recyclerview.widget.RecyclerView.NO_POSITION) return;

                TaskModel currentTask = gorevler.get(currentPosition);
                int id = currentTask.getId();

                // Veri tabanından sil
                boolean silindi = vtHelper.goreviSil(id);

                if (silindi) {
                    // Güncel pozisyondan kaldır
                    gorevler.remove(currentPosition);
                    notifyItemRemoved(currentPosition);
                    notifyItemRangeChanged(currentPosition, gorevler.size());

                    Toast.makeText(context, "Görev silindi", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(context, "Silme işlemi başarısız", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }


    @Override
    public int getItemCount() {
        return gorevler.size();
    }


    // LİSTEYİ YENİ VERİLERLE GÜNCELLE
    public void setGorevler(List<TaskModel> yeniGorevler) {
        this.gorevler = yeniGorevler;
        notifyDataSetChanged();
    }



    public static class TaskViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvDetail;
        ImageButton btnSil;
        CheckBox checkbox;

        public TaskViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tv_task_title);
            tvDetail = itemView.findViewById(R.id.tv_task_detail);
            btnSil = itemView.findViewById(R.id.btn_delete_task);
            checkbox = itemView.findViewById(R.id.check_task);
        }
    }
}