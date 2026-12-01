 package com.example.discovertunisia;

import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class PlaceDetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_place_details);

        Button btnBackPlaces = findViewById(R.id.btnBackPlaces);

        btnBackPlaces.setOnClickListener(v -> {
            finish();
        });
    }
}

