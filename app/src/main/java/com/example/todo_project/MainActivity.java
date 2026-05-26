package com.example.todo_project;
import androidx.core.view.GravityCompat;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.drawerlayout.widget.DrawerLayout;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.annotation.NonNull;
import android.view.MenuItem;
import android.widget.TextView;
import com.google.android.material.navigation.NavigationView;


public class MainActivity extends AppCompatActivity {
    //TANIMLAMALAR
    private DrawerLayout drawerLayout;
    private ImageView imgHamburger;
    private NavigationView navigationView;
    private TextView tvMenuKullanici;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        drawerLayout = findViewById(R.id.drawer_layout);
        imgHamburger = findViewById(R.id.btn_menu);
        navigationView = findViewById(R.id.nav_view);


        //MENU BAŞLIĞINA KULLANICI ADI YAZDIR
        updateMenuUsername(navigationView);

        // SEÇİLİ GÖZÜKME
        if (savedInstanceState == null) {
            fragmentYukle(new HomeFragment(), 0);
            navigationView.setCheckedItem(R.id.nav_home);
        }

        imgHamburger.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                drawerLayout.openDrawer(GravityCompat.START);
            }
        });

        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int id = item.getItemId();

                if (id == R.id.nav_home) {
                    fragmentYukle(new HomeFragment(), 1);
                } else if (id == R.id.nav_profile) {
                    fragmentYukle(new ProfileFragment(), 1);
                } else if (id == R.id.nav_settings) {
                    fragmentYukle(new SettingsFragment(), 1);
                } else if (id == R.id.nav_completed) {
                    fragmentYukle(new ComplatedTaskFragment(), 1);
                }
                else if (id == R.id.nav_logout) {
                    cikisYap();
                    drawerLayout.closeDrawers();
                    return true;
                }
                drawerLayout.closeDrawers();
                return true;
            }
        });
    }

    // MENU ADINI GÜNCELLEME
    private void updateMenuUsername(NavigationView navigationView) {
        View headerView = navigationView.getHeaderView(0);
        tvMenuKullanici = headerView.findViewById(R.id.kullanici_Adi_nv);

        // EMAİL AL
        SharedPreferences sp = getSharedPreferences("Giris", MODE_PRIVATE);
        String email = sp.getString("email", "");


        VTHelper vtHelper = new VTHelper(this);

        String[] kullaniciInfo = vtHelper.getKullaniciInfo(email);
        String kullaniciAdi = kullaniciInfo[2].isEmpty() ? "KullanıcıAdı" : kullaniciInfo[2];

        // GÖSTER
        tvMenuKullanici.setText(kullaniciAdi);
    }

    // ÇIKIŞ YAP METODU
    private void cikisYap() {
        SharedPreferences pref = getSharedPreferences("Giris", MODE_PRIVATE);
        SharedPreferences.Editor editor = pref.edit();
        editor.clear(); // Tüm verileri temizle
        editor.apply();

        // GİRİŞE YÖNLENDİR
        Intent intent = new Intent(MainActivity.this, MainActivity2.class);
        // HAFIZAYI SİL
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);

        finish();
    }


    // FRAGMENT YÜKLEME METODU
    public void fragmentYukle(Fragment frag, int fragTipi) {
        FragmentManager fm = getSupportFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();

        ft.setTransition(FragmentTransaction.TRANSIT_FRAGMENT_FADE);

        if (fragTipi == 0) {
            ft.add(R.id.Cerceve, frag);
        } else {
            ft.replace(R.id.Cerceve, frag);
        }
        ft.commit();
    }







}