package com.example.todo_project;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class KarsilamaActivity extends AppCompatActivity {

    // TANIMLAR
    TextView tvTODO;
    ImageView loading;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_karsilama);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), new androidx.core.view.OnApplyWindowInsetsListener() {
            @Override
            public WindowInsetsCompat onApplyWindowInsets(@NonNull View v, @NonNull WindowInsetsCompat insets) {
                // Sistem barlarının ölçülerini al
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());

                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);

                return insets;
            }
        });


        tvTODO = findViewById(R.id.tvTODO);
        loading = findViewById(R.id.loading);

        Animation cevir = AnimationUtils.loadAnimation(this, R.anim.cevir);
        loading.startAnimation(cevir);

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                SharedPreferences pref = getSharedPreferences("GirisBilgileri", MODE_PRIVATE);
                boolean isLoggedIn = pref.getBoolean("isLoggedIn", false);

                if(isLoggedIn) {
                    Intent intent = new Intent(KarsilamaActivity.this, MainActivity.class);
                    startActivity(intent);
                } else {
                    Intent intent = new Intent(KarsilamaActivity.this, MainActivity2.class);
                    intent.putExtra("sayfa", "login");
                    startActivity(intent);
                }
                finish();
            }
        }, 3000);
    }
}