package com.example.discovertunisia;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import android.widget.Button;
import android.widget.Toast;
import java.util.ArrayList;

public class ItineraryActivity extends AppCompatActivity {
    private EditText edtItineraryName;
    private Spinner spinnerItineraryPlace;
    private TextView txtItineraryPlaces;
    private ArrayList<String> selectedPlaces = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_itinerary);
        edtItineraryName = findViewById(R.id.edtItineraryName);
        spinnerItineraryPlace = findViewById(R.id.spinnerItineraryPlace);
        txtItineraryPlaces = findViewById(R.id.txtItineraryPlaces);
        android.content.SharedPreferences prefs =
                getSharedPreferences("DiscoverTunisiaPrefs", MODE_PRIVATE);

        String savedItinerary = prefs.getString("savedItinerary", null);

        if (savedItinerary != null) {
            String[] parts = savedItinerary.split(": ", 2);

            if (parts.length == 2) {
                edtItineraryName.setText(parts[0]);

                String[] savedPlaces = parts[1].split(", ");

                selectedPlaces.clear();

                for (String place : savedPlaces) {
                    selectedPlaces.add(place);
                }

                StringBuilder result = new StringBuilder("Selected Places:\n\n");

                for (String place : selectedPlaces) {
                    result.append("• ").append(place).append("\n");
                }

                txtItineraryPlaces.setText(result.toString());
            }
        }

        Button btnAddPlace = findViewById(R.id.btnAddPlace);
        Button btnRemovePlace = findViewById(R.id.btnRemovePlace);
        Button btnSaveItinerary = findViewById(R.id.btnSaveItinerary);
        String[] places = {
                "Sidi Bou Said",
                "El Jem",
                "Djerba",
                "Kairouan",
                "Hammamet"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                places
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spinnerItineraryPlace.setAdapter(adapter);
        btnAddPlace.setOnClickListener(v -> {
            String place = spinnerItineraryPlace.getSelectedItem().toString();

            if (!selectedPlaces.contains(place)) {
                selectedPlaces.add(place);

                StringBuilder result = new StringBuilder("Selected Places:\n\n");

                for (String item : selectedPlaces) {
                    result.append("• ").append(item).append("\n");
                }

                txtItineraryPlaces.setText(result.toString());
            } else {
                Toast.makeText(this, "Place already added!", Toast.LENGTH_SHORT).show();
            }
        });
        btnRemovePlace.setOnClickListener(v -> {
            String place = spinnerItineraryPlace.getSelectedItem().toString();

            if (selectedPlaces.contains(place)) {
                selectedPlaces.remove(place);

                StringBuilder result = new StringBuilder("Selected Places:\n\n");

                for (String item : selectedPlaces) {
                    result.append("• ").append(item).append("\n");
                }

                txtItineraryPlaces.setText(result.toString());

            } else {
                Toast.makeText(this, "Place not found in itinerary!", Toast.LENGTH_SHORT).show();
            }
        });
        btnSaveItinerary.setOnClickListener(v -> {

            String name = edtItineraryName.getText().toString().trim();

            if (name.isEmpty()) {
                edtItineraryName.setError("Enter itinerary name");
                return;
            }

            if (selectedPlaces.isEmpty()) {
                Toast.makeText(this, "Add at least one place!", Toast.LENGTH_SHORT).show();
                return;
            }

            String itinerary = name + ": " + android.text.TextUtils.join(", ", selectedPlaces);


            prefs.edit().putString("savedItinerary", itinerary).apply();

            Toast.makeText(this, "Itinerary saved successfully!", Toast.LENGTH_LONG).show();
        });

    }
}