package com.project.m2_l2relativ;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Layout containers
    private LinearLayout profileLayout, jadwalLayout, akademikLayout;

    // Buttons
    private Button btnJadwal, btnAkademik, btnBackHomeFromJadwal, btnBackHomeFromAkademik;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Init layouts
        profileLayout = findViewById(R.id.profileLayout);
        jadwalLayout = findViewById(R.id.jadwalLayout);
        akademikLayout = findViewById(R.id.akademikLayout);

        // Init buttons
        btnJadwal = findViewById(R.id.btnJadwal);
        btnAkademik = findViewById(R.id.btnAkademik);
        btnBackHomeFromJadwal = findViewById(R.id.btnBackHomeFromJadwal);
        btnBackHomeFromAkademik = findViewById(R.id.btnBackHomeFromAkademik);

        // Tombol ke Jadwal
        btnJadwal.setOnClickListener(v -> {
            showLayout(jadwalLayout);
        });

        // Tombol ke Data Akademik
        btnAkademik.setOnClickListener(v -> {
            showLayout(akademikLayout);
        });

        // Tombol balik ke Home dari Jadwal
        btnBackHomeFromJadwal.setOnClickListener(v -> {
            showLayout(profileLayout);
        });

        // Tombol balik ke Home dari Akademik
        btnBackHomeFromAkademik.setOnClickListener(v -> {
            showLayout(profileLayout);
        });

        // Default tampilin Profile
        showLayout(profileLayout);
    }

    // Helper method untuk switch antar layout
    private void showLayout(LinearLayout targetLayout) {
        profileLayout.setVisibility(View.GONE);
        jadwalLayout.setVisibility(View.GONE);
        akademikLayout.setVisibility(View.GONE);

        targetLayout.setVisibility(View.VISIBLE);
    }
}
