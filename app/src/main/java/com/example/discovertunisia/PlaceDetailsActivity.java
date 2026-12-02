 package com.example.discovertunisia;

import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.TextView;
import android.widget.ImageView;
import android.content.Intent;
import android.net.Uri;
public class PlaceDetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_place_details);
        String place = getIntent().getStringExtra("place");
        TextView txtDetailTitle = findViewById(R.id.txtDetailTitle);
        TextView txtDetailDescription = findViewById(R.id.txtDetailDescription);
        TextView txtDetailLocation = findViewById(R.id.txtDetailLocation);
        TextView txtDetailHistory = findViewById(R.id.txtDetailHistory);
        TextView txtDetailImportance = findViewById(R.id.txtDetailImportance);
        ImageView imgDetailPlace = findViewById(R.id.imgDetailPlace);

        if ("Djerba".equals(place)) {
            txtDetailTitle.setText("Djerba Island");

            txtDetailDescription.setText("Djerba is a beautiful island in southern Tunisia, famous for its beaches and traditional villages.");

            txtDetailLocation.setText("Location: Djerba, Medenine Governorate, Tunisia");

            txtDetailHistory.setText("History: Djerba has a rich history influenced by different Mediterranean civilizations.");

            txtDetailImportance.setText("Tourist Importance: Djerba is famous for its beaches, traditional architecture and cultural heritage.");

            imgDetailPlace.setImageResource(R.drawable.djerba);

        } else if ("El Jem".equals(place)) {
            txtDetailTitle.setText("El Jem Amphitheatre");

            txtDetailDescription.setText("El Jem is famous for its magnificent Roman amphitheatre, one of the largest in the world.");

            txtDetailLocation.setText("Location: El Jem, Mahdia Governorate, Tunisia");

            txtDetailHistory.setText("History: The El Jem Amphitheatre was built during the 3rd century AD. It became a UNESCO World Heritage Site in 1979.");

            txtDetailImportance.setText("Tourist Importance: El Jem attracts visitors interested in Roman history and architecture.");

            imgDetailPlace.setImageResource(R.drawable.eljem);
        } else if ("Kairouan".equals(place)) {
            txtDetailTitle.setText("Kairouan");
            txtDetailDescription.setText("Kairouan is a historic city famous for the Great Mosque and its rich Islamic heritage.");
            txtDetailLocation.setText("Location: Kairouan, Kairouan Governorate, Tunisia");
            txtDetailHistory.setText("History: Kairouan was founded in the 7th century and became an important center of Islamic learning.");
            txtDetailImportance.setText("Tourist Importance: Kairouan is famous for its Great Mosque, Aghlabid Basins and traditional handicrafts.");
            imgDetailPlace.setImageResource(R.drawable.kairouan);
        } else if ("Hammamet".equals(place)) {
            txtDetailTitle.setText("Hammamet");
            txtDetailDescription.setText("Hammamet is a popular tourist city famous for its beautiful beaches and historic Medina.");
            txtDetailLocation.setText("Location: Hammamet, Nabeul Governorate, Tunisia");
            txtDetailHistory.setText("History: Hammamet has a long history as a coastal town, known for its historic Medina and fortress.");
            txtDetailImportance.setText("Tourist Importance: Hammamet attracts visitors with its beaches, hotels and cultural heritage.");
            imgDetailPlace.setImageResource(R.drawable.hammamet);
        } else {
            txtDetailImportance.setText("Tourist Importance: Sidi Bou Said is a popular destination known for its traditional architecture, artistic atmosphere and Mediterranean views.");
            txtDetailLocation.setText("Location: Sidi Bou Said, Tunis Governorate, Tunisia");

            txtDetailHistory.setText("History: Sidi Bou Said is a historic village known for its blue and white architecture, traditional doors and beautiful views overlooking the Mediterranean Sea.");
            imgDetailPlace.setImageResource(R.drawable.sidi_bou_said);
            txtDetailTitle.setText("Sidi Bou Said");
            txtDetailDescription.setText("Sidi Bou Said is a beautiful tourist village in Tunisia, famous for its blue and white houses.");
        }

        Button btnBackPlaces = findViewById(R.id.btnBackPlaces);

        btnBackPlaces.setOnClickListener(v -> {
            finish();
        });
        Button btnViewMap = findViewById(R.id.btnViewMap);

        btnViewMap.setOnClickListener(v -> {

            String location;

            if ("Djerba".equals(place)) {
                location = "Djerba, Medenine, Tunisia";
            } else if ("El Jem".equals(place)) {
                location = "El Jem Amphitheatre, Mahdia, Tunisia";
            } else if ("Kairouan".equals(place)) {
                location = "Kairouan, Tunisia";
            } else if ("Hammamet".equals(place)) {
                location = "Hammamet, Nabeul, Tunisia";
            } else {
                location = "Sidi Bou Said, Tunis, Tunisia";
            }

            Uri mapUri = Uri.parse(
                    "https://www.google.com/maps/search/?api=1&query="
                            + Uri.encode(location)
            );

            Intent mapIntent = new Intent(Intent.ACTION_VIEW, mapUri);
            startActivity(mapIntent);
        });
    }

}

