package com.example.todo_project;

import android.os.Bundle;
import android.util.Patterns;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class ResigterFragment extends Fragment {

    public ResigterFragment() {

    }

    // Arayüz elemanları
    private EditText etName, etSurname, etEmail, etKulAdi, etPassword;
    private Button btnSignUpSubmit;
    private TextView tvGoToLogin;

    private VTHelper vtHelper;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        vtHelper = new VTHelper(requireContext());

        return inflater.inflate(R.layout.fragment_resigter, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        etName = view.findViewById(R.id.etResigterName);
        etSurname = view.findViewById(R.id.etResigterSurname);
        etEmail = view.findViewById(R.id.etRegisterEmail);
        etKulAdi = view.findViewById(R.id.etRegisterKulAdi);
        etPassword = view.findViewById(R.id.etRegisterPassword);
        btnSignUpSubmit = view.findViewById(R.id.btnSignUpSubmit);
        tvGoToLogin = view.findViewById(R.id.GoToLogin);

        // KAYIT OL BUTONU
        btnSignUpSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                veriEkle();
            }
        });

        // GİRİŞ YAP BUTONU
        tvGoToLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                yonlendirLoginFragment();
            }
        });
    }

    private void veriEkle() {
        String ad = etName.getText().toString().trim();
        String soyad = etSurname.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String kulAdi = etKulAdi.getText().toString().trim();
        String sifre = etPassword.getText().toString().trim();

        // BOŞ GEÇİLEMEZ KONTROLÜ
        if (ad.isEmpty()) {
            etName.setError("Boş Bırakılmaz");
            etName.requestFocus();
        } else if (soyad.isEmpty()) {
            etSurname.setError("Boş Bırakılmaz");
            etSurname.requestFocus();
        } else if (email.isEmpty()) {
            etEmail.setError("Boş Bırakılmaz");
            etEmail.requestFocus();
        } else if (kulAdi.isEmpty()) {
            etKulAdi.setError("Boş Bırakılmaz");
            etKulAdi.requestFocus();
        } else if (sifre.isEmpty()) {
            etPassword.setError("Boş Bırakılmaz");
            etPassword.requestFocus();
        }
        // ŞİFRE UZUNLUK KONTROLÜ
        else if (sifre.length() < 5) {
            etPassword.setError("Şifre en az 5 karakter olmalıdır");
            etPassword.requestFocus();
        }
        // VERİ DOĞRULAMASI KONTROLÜ
        else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches() || (!email.endsWith("@gmail.com") && !email.endsWith("@hotmail.com"))) {
            etEmail.setError("Geçerli bir @gmail.com veya @hotmail.com adresi girin.");
            etEmail.requestFocus();
        }
        // VERİ TABANINA KAYIT
        else {
            boolean kontrol = vtHelper.KullaniciEkle(ad, soyad, email, kulAdi, sifre);
            if (kontrol) {
                Toast.makeText(requireContext(), "Veri Eklenmiştir", Toast.LENGTH_SHORT).show();
                yonlendirLoginFragment();
            } else {
                Toast.makeText(requireContext(), "Veri Ekleme işlemi başarisiz..", Toast.LENGTH_SHORT).show();
            }
        }
    }

    // SAYFA YÖNLENDİRME
    private void yonlendirLoginFragment() {
        getParentFragmentManager().beginTransaction()
                .setCustomAnimations(
                        android.R.anim.fade_in,
                        android.R.anim.fade_out,
                        android.R.anim.slide_in_left,
                        android.R.anim.slide_out_right
                )
                .replace(R.id.CerceveMain2, new LoginFragment())
                .addToBackStack(null)
                .commit();
    }
}