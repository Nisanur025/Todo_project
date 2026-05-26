package com.example.todo_project;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import java.util.List;

public class ComplatedTaskFragment extends Fragment {

    // TANIMLAMALAR
    private static final String TAG = "ComplatedTaskFragment";

    private RecyclerView rvTamamlananlar;
    private TextView emptyView;
    private VTHelper vtHelper;
    private String currentUserEmail;

    public ComplatedTaskFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_complated_task, container, false);

        rvTamamlananlar = view.findViewById(R.id.rvTamamlananlar);
        emptyView = view.findViewById(R.id.emptyView);

        if (rvTamamlananlar == null) {
            return view;
        }

        vtHelper = new VTHelper(requireContext());

        SharedPreferences sp = requireContext().getSharedPreferences("Giris", Context.MODE_PRIVATE);
        currentUserEmail = sp.getString("email", "");

        // EMAİL BOŞSA UYAR
        if (currentUserEmail.isEmpty()) {
            if (emptyView != null) {
                emptyView.setVisibility(View.VISIBLE);
                emptyView.setText("Kullanıcı girişi yapılmamış");
            }
            return view;
        }

        // Tamamlanan görevleri yükle
        loadCompletedTasks();

        return view;
    }


    // TAMAMLANAN GÖREVLERİ YÜKLE
    private void loadCompletedTasks() {

        List<TaskModel> tamamlananGorevler = vtHelper.tamamlananGorevleriGetir(currentUserEmail);

        if (tamamlananGorevler != null && !tamamlananGorevler.isEmpty()) {
            rvTamamlananlar.setVisibility(View.VISIBLE);
            if (emptyView != null) {
                emptyView.setVisibility(View.GONE);
            }
            if (rvTamamlananlar.getLayoutManager() == null) {
                rvTamamlananlar.setLayoutManager(new LinearLayoutManager(requireContext()));
            }

            ComplatedTaskAdapter adapter = new ComplatedTaskAdapter(tamamlananGorevler, requireContext());
            rvTamamlananlar.setAdapter(adapter);

        }
        else {
            rvTamamlananlar.setVisibility(View.GONE);
            if (emptyView != null) {
                emptyView.setVisibility(View.VISIBLE);
                emptyView.setText("Henüz tamamlanan görev yok");
            }
        }
    }

    // FRAGMENT HER GÖSTERİLDİĞİNDE GÖREVLERİ YÜKLE
    @Override
    public void onResume() {
        super.onResume();
        loadCompletedTasks();
    }

}