package com.example.discovertunisia;

import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.view.View;
import android.text.TextWatcher;
import android.text.Editable;
import android.widget.Spinner;
import android.widget.AdapterView;
import android.content.SharedPreferences;
import android.widget.Toast;

public class PlacesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_places);
        Button btnFavoriteSidi = findViewById(R.id.btnFavoriteSidi);

        btnFavoriteSidi.setOnClickListener(v -> {
            saveFavorite("Sidi Bou Said");
        });
        Button btnFavoriteElJem = findViewById(R.id.btnFavoriteElJem);
        Button btnFavoriteDjerba = findViewById(R.id.btnFavoriteDjerba);
        Button btnFavoriteKairouan = findViewById(R.id.btnFavoriteKairouan);
        Button btnFavoriteHammamet = findViewById(R.id.btnFavoriteHammamet);
        btnFavoriteElJem.setOnClickListener(v -> saveFavorite("El Jem"));
        btnFavoriteDjerba.setOnClickListener(v -> saveFavorite("Djerba"));
        btnFavoriteKairouan.setOnClickListener(v -> saveFavorite("Kairouan"));
        btnFavoriteHammamet.setOnClickListener(v -> saveFavorite("Hammamet"));
        Spinner spinnerGovernorate = findViewById(R.id.spinnerGovernorate);
        Spinner spinnerCategory = findViewById(R.id.spinnerCategory);
        EditText edtSearchPlace = findViewById(R.id.edtSearchPlace);
        LinearLayout placeSidi = findViewById(R.id.placeSidi);
        LinearLayout placeElJem = findViewById(R.id.placeElJem);
        LinearLayout placeDjerba = findViewById(R.id.placeDjerba);
        LinearLayout placeKairouan = findViewById(R.id.placeKairouan);
        LinearLayout placeHammamet = findViewById(R.id.placeHammamet);
        Runnable filterPlaces = () -> {
            String search = edtSearchPlace.getText().toString().toLowerCase().trim();
            String governorate = spinnerGovernorate.getSelectedItem().toString();
            String category = spinnerCategory.getSelectedItem().toString();
            boolean allCategories = category.equals("All Categories");

            placeSidi.setVisibility(
                            ("sidi bou said".contains(search) &&
                                    (governorate.equals("All Governorates") || governorate.equals("Tunis")) &&
                                    (allCategories || category.equals("Cultural")))
                                    ? View.VISIBLE : View.GONE);

            placeElJem.setVisibility(
                    ("el jem".contains(search) &&
                            (governorate.equals("All Governorates") || governorate.equals("Mahdia")) &&
                            (allCategories || category.equals("Historical")))
                            ? View.VISIBLE : View.GONE);

            placeDjerba.setVisibility(
                    ("djerba".contains(search) &&
                            (governorate.equals("All Governorates") || governorate.equals("Medenine")) &&
                            (allCategories || category.equals("Beach")))
                            ? View.VISIBLE : View.GONE);
            placeKairouan.setVisibility(
                    ("kairouan".contains(search) &&
                            (governorate.equals("All Governorates") || governorate.equals("Kairouan")) &&
                            (allCategories || category.equals("Historical")))
                            ? View.VISIBLE : View.GONE);

            placeHammamet.setVisibility(
                    ("hammamet".contains(search) &&
                            (governorate.equals("All Governorates") || governorate.equals("Nabeul")) &&
                            (allCategories || category.equals("Beach")))
                            ? View.VISIBLE : View.GONE);
        };

        edtSearchPlace.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterPlaces.run();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        spinnerGovernorate.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                filterPlaces.run();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
        spinnerCategory.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                filterPlaces.run();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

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
    private void saveFavorite(String placeName) {
        SharedPreferences prefs = getSharedPreferences(
                "DiscoverTunisiaPrefs", MODE_PRIVATE);

        java.util.Set<String> favorites = new java.util.HashSet<>(
                prefs.getStringSet("favorites", new java.util.HashSet<>())
        );

        favorites.add(placeName);

        prefs.edit().putStringSet("favorites", favorites).apply();

        Toast.makeText(this, "Added to Favorites!", Toast.LENGTH_SHORT).show();
    }
}