package com.example.practice;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;

public class CustomAdapter extends ArrayAdapter {
    Context context;
    List<Builds> dataset;
    private int Mresource;

    public CustomAdapter (Context context, List<Builds> dataset) {
        super(context,0,dataset);
        this.context = context;
        this.dataset = dataset;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View row = inflater.inflate(R.layout.wuwa_listview, parent, false);


        TextView charName = row.findViewById(R.id.charName);
        TextView element = row.findViewById(R.id.element);
        TextView weaponType = row.findViewById(R.id.weapontype);
        ImageView charImg = row.findViewById(R.id.charImg);

        charName.setText(dataset.get(position).getCharName());
        weaponType.setText(dataset.get(position).getWeaponType());

        String elementValue = "";
        switch (dataset.get(position).getElement()){
            case Aero:
                elementValue = "Aero";
                element.setText(elementValue);
                break;
            case Havoc:
                elementValue = "Havoc";
                element.setText(elementValue);
                break;
            case Fusion:
                elementValue = "Fusion";
                element.setText(elementValue);
                break;
            case Glacio:
                elementValue = "Glacio";
                break;
            case Spectro:
                elementValue = "Spectro";
                break;
        }

        charImg.setImageResource(dataset.get(position).getCharImg());


        return row;
    }
}
