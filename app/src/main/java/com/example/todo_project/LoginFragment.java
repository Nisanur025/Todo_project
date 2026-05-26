package com.example.todo_project;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class LoginFragment extends Fragment {
    // TANIMLAMALAR
    EditText etEmail, etPassword;
    Button loginBtn;
    CheckBox cbBeniHatirla;
    TextView goToRegister, forgotPassword;

    public LoginFragment() {
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_login, container, false);

        etEmail = view.findViewById(R.id.etEmail);
        etPassword = view.findViewById(R.id.etPassword);
        loginBtn = view.findViewById(R.id.btnLogin);
        cbBeniHatirla = view.findViewById(R.id.cbRememberMe);
        goToRegister = view.findViewById(R.id.GoToRegister);
        forgotPassword = view.findViewById(R.id.tvForgotPassword);

        // ÖNCEDEN KULLANICI GİRİŞ YAPMIŞ MI KONTORLÜ
         kontrolSavedCredentials();

        // GİRİŞ YAP BUTONU
        loginBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = etEmail.getText().toString();
                String sifre = etPassword.getText().toString();
               boolean hatirla = cbBeniHatirla.isChecked();

                // BOŞ GEÇİLEMEZ KONTORLÜ
                if(email.isEmpty()){
                    etEmail.setError("Boş Bırakmayınız");
                    etEmail.requestFocus();
                }
                else if(sifre.isEmpty()){
                    etPassword.setError(("Boş Bırakmayınız"));
                    etPassword.requestFocus();
                }
                // GİRİŞ KONTORLÜ
                else {
                    VTHelper vtHelper = new VTHelper(requireContext());
                    boolean girisSonuc = vtHelper.GirisKontrol(email, sifre);

                    if(girisSonuc) {
                        Toast.makeText(getContext(), "Giriş Başarılı", Toast.LENGTH_SHORT).show();

                        SharedPreferences sp = requireContext().getSharedPreferences("Giris", Context.MODE_PRIVATE);
                        SharedPreferences.Editor editor = sp.edit();

                        editor.putString("email", email);
                        editor.putBoolean("cvp", true);

                        // BENİ HATIRLA KONTROLÜ
                        if(hatirla) {
                            editor.putString("password", sifre);
                            editor.putBoolean("hatirla", true);
                        } else {
                            editor.remove("password");
                            editor.putBoolean("hatirla", false);
                        }

                        editor.apply();
                        startActivity(new Intent(requireActivity(), MainActivity.class));
                        requireActivity().finish();
                    }
                    else {
                        Toast.makeText(getContext(), "Hatalı Email veya Şifre", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });


        // ÜYE OLMAYA GİT BUTONU
        goToRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                getParentFragmentManager().beginTransaction()
                        .setCustomAnimations(
                                android.R.anim.slide_in_left,
                                android.R.anim.slide_out_right,
                                android.R.anim.fade_in,
                                android.R.anim.fade_out
                        )
                        .replace(R.id.CerceveMain2, new ResigterFragment())
                        .addToBackStack(null)
                        .commit();
            }
        });

        // ŞİFREMİ UNUTTUM BUTONU
        forgotPassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                getParentFragmentManager().beginTransaction()
                        .replace(R.id.CerceveMain2, new ForgotPasswordFragment())
                        .addToBackStack(null)
                        .commit();
            }
        });

        return view;
    }

    // KULLANICI DAHA ÖNCE GİRİŞ YAPMIŞ MI
    private void kontrolSavedCredentials() {
        SharedPreferences pref = requireContext().getSharedPreferences("Giris", Context.MODE_PRIVATE);
        boolean cvp = pref.getBoolean("cvp", false);
        boolean hatirla = pref.getBoolean("hatirla", false);

        if(cvp && hatirla) {
            startActivity(new Intent(requireActivity(), MainActivity.class));
            requireActivity().finish();
        }
    }
}