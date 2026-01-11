package com.example.tp5_adapterview;

import android.content.Intent;
import android.os.Bundle;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class ListViewActivity extends AppCompatActivity {

    private ListView listView;
    private Button btnNext;
    private CountryAdapter adapter;
    private ArrayList<Country> countries;
    private String selectedCountry;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_listview);

        listView = findViewById(R.id.listView);
        btnNext = findViewById(R.id.btnNext);

        // Récupérer la sélection de l'activité précédente
        Intent receivedIntent = getIntent();
        if (receivedIntent != null) {
            String previousSelection = receivedIntent.getStringExtra("SELECTED_FROM_SPINNER");
            if (previousSelection != null) {
                Toast.makeText(this,
                        "Reçu du Spinner : " + previousSelection,
                        Toast.LENGTH_SHORT).show();
            }
        }

        // Initialisation des données
        initializeCountries();

        // Configuration du ListView avec adaptateur personnalisé
        adapter = new CountryAdapter(this, R.layout.item_country, countries);
        listView.setAdapter(adapter);

        // Gestion du clic sur un élément
        listView.setOnItemClickListener((parent, view, position, id) -> {
            selectedCountry = countries.get(position).getName();
            Toast.makeText(ListViewActivity.this,
                    "Sélection : " + selectedCountry,
                    Toast.LENGTH_SHORT).show();
        });

        // Bouton suivant
        btnNext.setOnClickListener(v -> {
            if (selectedCountry != null) {
                Intent intent = new Intent(ListViewActivity.this, GridViewActivity.class);
                intent.putExtra("SELECTED_FROM_LIST", selectedCountry);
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
