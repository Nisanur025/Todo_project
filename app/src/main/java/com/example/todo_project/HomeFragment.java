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
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {

    // TANIMLAMALAR
    private RecyclerView calendarRecyclerView;
    private RecyclerView rvTasks;
    private TaskAdapter taskAdapter;
    private VTHelper vtHelper;
    private TextView emptyView;
    private List<TaskModel> taskList;
    private CalendarAdapter calendarAdapter;
    private String currentUserEmail;


    public HomeFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        // KİM GİRDİYSE ONUN ADI GÖZÜKSÜN
        TextView tvHomeKullanici = view.findViewById(R.id.tv_userName_Home);

        SharedPreferences sp = requireContext().getSharedPreferences("Giris", Context.MODE_PRIVATE);
        currentUserEmail = sp.getString("email", "");

        vtHelper = new VTHelper(requireContext());
        String[] kullaniciInfo = vtHelper.getKullaniciInfo(currentUserEmail);

        String kullaniciAdi = kullaniciInfo[2].isEmpty() ? "Kullanıcı" : kullaniciInfo[2];
        tvHomeKullanici.setText(kullaniciAdi);



        // TAKVİM BÖLÜMÜ
        calendarRecyclerView = view.findViewById(R.id.calendarRecyclerView);
        ArrayList<GunModeli> gunListesi = new ArrayList<>();

        String[] gunIsimleri = {"Pzt", "Sal", "Çar", "Per", "Cum", "Cmt", "Paz"};
        for (int i = 1; i <= 30; i++) {
            String gunAd = gunIsimleri[(i - 1) % 7];
            gunListesi.add(new GunModeli(gunAd, String.valueOf(i)));
        }

        calendarAdapter = new CalendarAdapter(gunListesi);
        calendarRecyclerView.setAdapter(calendarAdapter);
        calendarRecyclerView.setLayoutManager(new LinearLayoutManager(requireContext(),
                LinearLayoutManager.HORIZONTAL, false));



        // GÖREVLER BÖLÜMÜ
        rvTasks = view.findViewById(R.id.rv_tasks);
        emptyView = view.findViewById(R.id.emptyView);

        loadTasks();



        // MOTİVASYON CÜMLESİ BÖLÜMÜ
        EditText etMotivation = view.findViewById(R.id.etMotivation);
        Button btnSaveMotivation = view.findViewById(R.id.btnSaveMotivation);

        if (currentUserEmail != null && !currentUserEmail.isEmpty()) {
            String mevcutMotivasyon = vtHelper.getMotivation(currentUserEmail);
            etMotivation.setText(mevcutMotivasyon);
        }


        // KAYDET BUTONU
        btnSaveMotivation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String mesaj = etMotivation.getText().toString();

                if (currentUserEmail != null && !currentUserEmail.isEmpty()) {
                    vtHelper.saveOrUpdateMotivation(currentUserEmail, mesaj);
                    Toast.makeText(requireContext(), "Motivasyon güncellendi!", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(requireContext(), "Kullanıcı hatası: Giriş yapılmış e-posta bulunamadı!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // FAB
        View btnAc = view.findViewById(R.id.extended_fab);
        if (btnAc != null) {
            btnAc.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    ShowDialog(v);
                }
            });
        }

        return view;
    }


    // GÖREVLERİ YÜKLEME METODU
    private void loadTasks() {
        taskList = vtHelper.aktifGorevleriGetir(currentUserEmail);

        if (taskList != null && !taskList.isEmpty()) {
            rvTasks.setVisibility(View.VISIBLE);
            emptyView.setVisibility(View.GONE);

            if (taskAdapter == null) {
                // İlk kez yükleniyorsa adapter'ı sıfırdan oluştur
                taskAdapter = new TaskAdapter(taskList, requireContext());
                rvTasks.setLayoutManager(new LinearLayoutManager(requireContext()));
                rvTasks.setAdapter(taskAdapter);
            } else {
                taskAdapter.setGorevler(taskList);
            }

        } else {
            rvTasks.setVisibility(View.GONE);
            emptyView.setVisibility(View.VISIBLE);
        }
    }

    //FRAGMENT HER GÖSTERİLDİĞİNDE GÖREVLERİ GÜNCELLE
    @Override
    public void onResume() {
        super.onResume();
        loadTasks();
    }

    // DİYALOG GÖSTER
    public void ShowDialog(View view) {
        NewTask new_task = new NewTask();
        new_task.setOnTaskAddedListener(this::loadTasks);
        new_task.show(getParentFragmentManager(), "NewTask");
    }


}