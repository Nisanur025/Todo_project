package com.example.todo_project;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.Fragment;

public class ProfileFragment extends Fragment {

    // DEĞİŞKEN TANIMLAMA
    private EditText etAdSoyad,  etEmail, etAltKullaniciAdi;
    private TextView tvKullaniciAdi;
    private VTHelper vtHelper;
    private SharedPreferences sp;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);


        etAdSoyad = view.findViewById(R.id.Profile_user_name_surname);
        tvKullaniciAdi = view.findViewById(R.id.user_Name_ProfileFragment);
        etEmail = view.findViewById(R.id.etEmail_ProfileFragment);
        etAltKullaniciAdi = view.findViewById(R.id.Profile_userName);
        ImageView updateIcon = view.findViewById(R.id.UpdateProfile);
        Button btnComplete = view.findViewById(R.id.btn_complete_update);


        vtHelper = new VTHelper(requireContext());
        sp = requireContext().getSharedPreferences("Giris", Context.MODE_PRIVATE);

        verileriYukle();


        // KALEM ICONUNA BASINCA
        updateIcon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                etAdSoyad.setEnabled(true);
                etEmail.setEnabled(true);
                etAltKullaniciAdi.setEnabled(true);
                etAdSoyad.requestFocus();
                btnComplete.setVisibility(View.VISIBLE);
            }
        });


        // TAMAMLA BUTONUNA BASINCA
        btnComplete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String currentEmail = sp.getString("email", "");
                String fullName = etAdSoyad.getText().toString();
                String newEmail = etEmail.getText().toString();
                String newUsername = etAltKullaniciAdi.getText().toString();

                boolean isSuccess = vtHelper.updateUserData(currentEmail, fullName, newUsername, newEmail);

                if (isSuccess) {
                    SharedPreferences.Editor editor = sp.edit();
                    editor.putString("email", newEmail);
                    editor.apply();

                    etAdSoyad.setEnabled(false);
                    etEmail.setEnabled(false);
                    etAltKullaniciAdi.setEnabled(false);
                    btnComplete.setVisibility(View.GONE);

                    tvKullaniciAdi.setText(newUsername);
                    Toast.makeText(getContext(), "Profil başarıyla güncellendi!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        return view;
    }

    private void verileriYukle() {
        String email = sp.getString("email", "");
        if (email.isEmpty()) return;

        String[] info = vtHelper.getKullaniciInfo(email);

        if (info != null && info.length >= 4) {
            String ad = info[0];
            String soyad = info[1];
            String kAdi = info[2];
            String mail = info[3];

            // ARAYÜZÜ GÜNCELLE
            etAdSoyad.setText(ad + " " + soyad);
            tvKullaniciAdi.setText(kAdi);
            etEmail.setText(mail);
            etAltKullaniciAdi.setText(kAdi);
        }
    }


}