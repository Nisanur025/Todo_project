package com.example.todo_project;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

public class SettingsFragment extends Fragment {

    private TextView tvDeleteAccount;
    private VTHelper vtHelper;
    private String currentUserEmail;

    public SettingsFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_settings, container, false);

        tvDeleteAccount = view.findViewById(R.id.tvDeleteAccount);
        vtHelper = new VTHelper(requireContext());
        currentUserEmail = getCurrentUserEmail();

        // Hesap Silme Tıklaması
        tvDeleteAccount.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDeleteConfirmationDialog();
            }
        });

        return view;
    }

    // Onay Dialog'u Göster
    private void showDeleteConfirmationDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        builder.setTitle("Hesabı Sil")
                .setMessage("Hesabınızı ve tüm verilerinizi silmek istediğinize emin misiniz?\nBu işlem geri alınamaz.")
                .setPositiveButton("Evet, Sil", new android.content.DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(android.content.DialogInterface dialog, int which) {
                        deleteAccount();
                    }
                })
                .setNegativeButton("İptal", new android.content.DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(android.content.DialogInterface dialog, int which) {
                        dialog.dismiss();
                    }
                })
                .setCancelable(false)
                .show();
    }

    // Hesabı Sil
    private void deleteAccount() {
        if (currentUserEmail.isEmpty()) {
            Toast.makeText(requireContext(), "Kullanıcı bilgisi bulunamadı", Toast.LENGTH_SHORT).show();
            return;
        }

        // Veritabanından kullanıcıyı ve tüm verilerini sil
        boolean isDeleted = vtHelper.kullaniciSil(currentUserEmail);

        if (isDeleted) {
            // SharedPreferences'i temizle
            clearAllSharedPreferences();

            Toast.makeText(requireContext(), "Hesap başarıyla silindi", Toast.LENGTH_LONG).show();

            // Login ekranına yönlendir
            redirectToLoginScreen();
        } else {
            Toast.makeText(requireContext(), "Hesap silinemedi. Lütfen tekrar deneyiniz", Toast.LENGTH_SHORT).show();
        }
    }

    private void clearAllSharedPreferences() {
        try {
            SharedPreferences sp = requireContext().getSharedPreferences("Giris", Context.MODE_PRIVATE);
            SharedPreferences.Editor editor = sp.edit();
            editor.clear();
            editor.commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Login Ekranına Yönlendir
    private void redirectToLoginScreen() {
        Intent intent = new Intent(requireContext(), MainActivity2.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK
                | Intent.FLAG_ACTIVITY_CLEAR_TASK
                | Intent.FLAG_ACTIVITY_CLEAR_TOP);
        startActivity(intent);

        // App'i tamamen kapat
        System.exit(0);
    }


    private String getCurrentUserEmail() {
        SharedPreferences sp = requireContext().getSharedPreferences("Giris", Context.MODE_PRIVATE);
        return sp.getString("email", "");
    }
}