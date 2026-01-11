package com.example.tp5_adapterview;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SelectedItemActivity extends AppCompatActivity {

    private ImageView flagImageView;
    private TextView countryNameTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_selected);

        flagImageView = findViewById(R.id.selectedFlagIV);
        countryNameTextView = findViewById(R.id.selectedNameTV);

        // Récupérer les données de l'Intent
        Intent intent = getIntent();
        if (intent != null) {
            String countryName = intent.getStringExtra("COUNTRY_NAME");
            int flagResId = intent.getIntExtra("FLAG_RES_ID", -1);

            if (countryName != null) {
                countryNameTextView.setText(countryName);
            }

            if (flagResId != -1) {
                flagImageView.setImageResource(flagResId);
            }
        }
    }
}
