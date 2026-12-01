package com.example.discovertunisia;

import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;

public class PlacesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_places);
        Button btnDetails = findViewById(R.id.btnDetails);
        Button btnDetailsElJem = findViewById(R.id.btnDetailsElJem);
        Button btnDetailsDjerba = findViewById(R.id.btnDetailsDjerba);
        Button btnDetailsKairouan = findViewById(R.id.btnDetailsKairouan);
        Button btnDetailsHammamet = findViewById(R.id.btnDetailsHammamet);

        btnDetailsHammamet.setOnClickListener(v -> {
            Intent intent = new Intent(PlacesActivity.this, PlaceDetailsActivity.class);
            intent.putExtra("place", "Hammamet");
            startActivity(intent);
        });
        btnDetailsKairouan.setOnClickListener(v -> {
            Intent intent = new Intent(PlacesActivity.this, PlaceDetailsActivity.class);
            intent.putExtra("place", "Kairouan");
            startActivity(intent);
        });

        btnDetailsElJem.setOnClickListener(v -> {
            Intent intent = new Intent(PlacesActivity.this, PlaceDetailsActivity.class);
            intent.putExtra("place", "El Jem");
            startActivity(intent);
        });
        btnDetailsDjerba.setOnClickListener(v -> {
            Intent intent = new Intent(PlacesActivity.this, PlaceDetailsActivity.class);
            intent.putExtra("place", "Djerba");
            startActivity(intent);
        });

        btnDetails.setOnClickListener(v -> {
            Intent intent = new Intent(PlacesActivity.this, PlaceDetailsActivity.class);
            intent.putExtra("place", "Sidi Bou Said");
            startActivity(intent);
        });
        Button btnBackHome = findViewById(R.id.btnBackHome);

        btnBackHome.setOnClickListener(v -> {
            finish();
        });
    }
}