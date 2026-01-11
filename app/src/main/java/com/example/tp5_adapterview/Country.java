package com.example.tp5_adapterview;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Country {
    private int flagResId;
    private String name;

    public Country(int flagResId, String name) {
        this.flagResId = flagResId;
        this.name = name;
    }

    public int getFlagResId() {
        return flagResId;
    }

    public String getName() {
        return name;
    }
}
