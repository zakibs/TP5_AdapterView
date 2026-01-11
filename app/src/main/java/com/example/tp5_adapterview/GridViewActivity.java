package com.example.tp5_adapterview;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.GridView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class GridViewActivity extends AppCompatActivity {

    private GridView gridView;
    private Button btnShow;
    private CountryAdapter adapter;
    private ArrayList<Country> countries;
    private Country selectedCountry;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gridview);

        gridView = findViewById(R.id.gridView);
        btnShow = findViewById(R.id.btnShow);

        // Récupérer la sélection de l'activité précédente
        Intent receivedIntent = getIntent();
        if (receivedIntent != null) {
            String previousSelection = receivedIntent.getStringExtra("SELECTED_FROM_LIST");
            if (previousSelection != null) {
                Toast.makeText(this,
                        "Reçu de ListView : " + previousSelection,
                        Toast.LENGTH_SHORT).show();
            }
        }

        // Initialisation des données
        initializeCountries();

        // Configuration du GridView avec adaptateur personnalisé
        adapter = new CountryAdapter(this, R.layout.item_country_grid, countries);
        gridView.setAdapter(adapter);

        // Gestion du clic sur un élément
        gridView.setOnItemClickListener((parent, view, position, id) -> {
            selectedCountry = countries.get(position);
            Toast.makeText(GridViewActivity.this,
                    "Sélection : " + selectedCountry.getName(),
                    Toast.LENGTH_SHORT).show();
        });

        // Bouton pour afficher la sélection
        btnShow.setOnClickListener(v -> {
            if (selectedCountry != null) {
                Intent intent = new Intent(GridViewActivity.this, SelectedItemActivity.class);
                intent.putExtra("COUNTRY_NAME", selectedCountry.getName());
                intent.putExtra("FLAG_RES_ID", selectedCountry.getFlagResId());
                startActivity(intent);
            } else {
                Toast.makeText(this, "Veuillez sélectionner un pays", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void initializeCountries() {
        countries = new ArrayList<>();
        countries.add(new Country(R.drawable.algeria, "Algerie"));
        countries.add(new Country(R.drawable.egypt, "Egypt"));
        countries.add(new Country(R.drawable.morocco, "Morocco"));
    }
}
