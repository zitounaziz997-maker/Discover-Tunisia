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

        btnDetails.setOnClickListener(v -> {
            Intent intent = new Intent(PlacesActivity.this, PlaceDetailsActivity.class);
            startActivity(intent);
        });
        Button btnBackHome = findViewById(R.id.btnBackHome);

        btnBackHome.setOnClickListener(v -> {
            finish();
        });
    }
}