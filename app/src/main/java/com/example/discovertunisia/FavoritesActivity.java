package com.example.discovertunisia;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.Button;

public class FavoritesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favorites);
        Button btnBackFavorites = findViewById(R.id.btnBackFavorites);

        btnBackFavorites.setOnClickListener(v -> {
            finish();
        });
    }
}
