package com.example.tp5_adapterview;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class SpinnerActivity extends AppCompatActivity {

    private Spinner spinner;
    private Button btnNext;
    private ArrayList<Country> countries;
    private String selectedCountry;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_spinner);

        spinner = findViewById(R.id.spinner);
        btnNext = findViewById(R.id.btnNext);

        // Initialisation des données
        initializeCountries();

        // Création de la liste des noms de pays
        ArrayList<String> countryNames = new ArrayList<>();
        for (Country c : countries) {
            countryNames.add(c.getName());
        }

        // Configuration du Spinner
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                countryNames
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);

        // Gestion de la sélection
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedCountry = countryNames.get(position);
                Toast.makeText(SpinnerActivity.this,
                        "Sélection : " + selectedCountry,
                        Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Ne rien faire
            }
        });

        // Bouton suivant
        btnNext.setOnClickListener(v -> {
            if (selectedCountry != null) {
                Intent intent = new Intent(SpinnerActivity.this, ListViewActivity.class);
                intent.putExtra("SELECTED_FROM_SPINNER", selectedCountry);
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