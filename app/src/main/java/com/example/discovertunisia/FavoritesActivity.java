package com.example.discovertunisia;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.Button;
import android.content.SharedPreferences;
import android.widget.TextView;
import java.util.Set;
import android.widget.Spinner;
import android.widget.ArrayAdapter;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.HashSet;

public class FavoritesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favorites);
        SharedPreferences prefs = getSharedPreferences(
                "DiscoverTunisiaPrefs", MODE_PRIVATE);

        Set<String> favorites = prefs.getStringSet("favorites", null);
        Spinner spinnerFavoritePlace = findViewById(R.id.spinnerFavoritePlace);
        Button btnRemoveFavorite = findViewById(R.id.btnRemoveFavorite);

        ArrayList<String> favoriteList = new ArrayList<>();

        if (favorites != null) {
            favoriteList.addAll(favorites);
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                favoriteList
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spinnerFavoritePlace.setAdapter(adapter);

        TextView txtEmptyFavorites = findViewById(R.id.txtEmptyFavorites);

        if (favorites == null || favorites.isEmpty()) {
            txtEmptyFavorites.setText("You have no favorites yet");
        } else {
            StringBuilder result = new StringBuilder("My Saved Places:\n\n");

            for (String place : favorites) {
                result.append("• ").append(place).append("\n");
            }

            txtEmptyFavorites.setText(result.toString());
        }
        Button btnBackFavorites = findViewById(R.id.btnBackFavorites);

        btnBackFavorites.setOnClickListener(v -> {
            finish();
        });
        btnRemoveFavorite.setOnClickListener(v -> {

            if (favoriteList.isEmpty()) {
                Toast.makeText(this, "No favorites to remove!", Toast.LENGTH_SHORT).show();
                return;
            }

            String place = spinnerFavoritePlace.getSelectedItem().toString();

            HashSet<String> updatedFavorites = new HashSet<>(favoriteList);
            updatedFavorites.remove(place);

            prefs.edit().putStringSet("favorites", updatedFavorites).apply();

            favoriteList.remove(place);
            adapter.notifyDataSetChanged();

            StringBuilder result = new StringBuilder("My Saved Places:\n\n");

            for (String item : favoriteList) {
                result.append("• ").append(item).append("\n");
            }

            if (favoriteList.isEmpty()) {
                txtEmptyFavorites.setText("You have no favorites yet");
            } else {
                txtEmptyFavorites.setText(result.toString());
            }

            Toast.makeText(this, "Removed from Favorites!", Toast.LENGTH_SHORT).show();
        });
    }
}
