package com.example.todo_project;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

public class NewTask extends DialogFragment {

    // TANIMLAMALAR
    private EditText etTaskTitle, etTaskDetail;
    private Button btnEkle, btnIptal;
    private VTHelper vtHelper;
    private String userEmail;
    private OnTaskAddedListener onTaskAddedListener;

    public interface OnTaskAddedListener {
        void onTaskAdded();
    }

    public void setOnTaskAddedListener(OnTaskAddedListener listener) {
        this.onTaskAddedListener = listener;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_new_task, container, false);

        etTaskTitle = view.findViewById(R.id.et_gorev_baslik);
        etTaskDetail = view.findViewById(R.id.et_gorev_detay);
        btnEkle = view.findViewById(R.id.btn_kaydet);
        btnIptal = view.findViewById(R.id.btn_iptal);


        vtHelper = new VTHelper(requireContext());

        // AKTİF KULLANICINI EMAİLİNİ AL
        SharedPreferences sp = requireContext().getSharedPreferences("Giris", Context.MODE_PRIVATE);
        userEmail = sp.getString("email", "");

        // EKLE BUTONU BASILDIĞINDA
        btnEkle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String title = etTaskTitle.getText().toString().trim();
                String detail = etTaskDetail.getText().toString().trim();

                if (title.isEmpty()) {
                    Toast.makeText(requireContext(), "Başlık boş olamaz", Toast.LENGTH_SHORT).show();
                    return;
                }

                TaskModel newTask = new TaskModel(userEmail, title, detail, 0);
                long result = vtHelper.taskEkle(newTask);
                if (result != -1) {
                    Toast.makeText(requireContext(), "Görev eklendi!", Toast.LENGTH_SHORT).show();

                    if (onTaskAddedListener != null) {
                        onTaskAddedListener.onTaskAdded();
                    }
                    dismiss();
                } else {
                    Toast.makeText(requireContext(), "Görev eklenemedi", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // İPTAL BUTONUNA BASILINCA
        btnIptal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
            }
        });

        return view;
    }

    // BOYUTUNU AYARLA
    @Override
    public void onStart() {
        super.onStart();
        if (getDialog() != null && getDialog().getWindow() != null) {
            getDialog().getWindow().setLayout(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
            );
        }
    }
}