package com.example.tp5_adapterview;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;

public class CountryAdapter extends ArrayAdapter<Country> {
    private Activity activity;
    private int resourceId;
    private ArrayList<Country> items;

    public CountryAdapter(Activity activity, int resourceId, ArrayList<Country> items) {
        super(activity, resourceId, items);
        this.activity = activity;
        this.resourceId = resourceId;
        this.items = items;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View view = convertView;

        if (view == null) {
            LayoutInflater inflater = activity.getLayoutInflater();
            view = inflater.inflate(resourceId, parent, false);
        }

        ImageView flagIV = view.findViewById(R.id.flagIV);
        TextView nameTV = view.findViewById(R.id.nameTV);

        Country country = items.get(position);
        flagIV.setImageResource(country.getFlagResId());
        nameTV.setText(country.getName());

        return view;
    }

    @Override
    public Country getItem(int position) {
        return items.get(position);
    }
}