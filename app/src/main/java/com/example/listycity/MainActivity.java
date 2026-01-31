package com.example.listycity;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.ListView;
import android.widget.ArrayAdapter;

import java.util.ArrayList;
import java.util.Arrays;
import android.app.AlertDialog;
import android.widget.Button;
import android.widget.EditText;



public class MainActivity extends AppCompatActivity {

    int selectedIndex = -1;

    ListView cityList;    // 2 usages
    ArrayAdapter<String> cityAdapter;    // 2 usages
    ArrayList<String> dataList;    // 3 usages

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cityList = findViewById(R.id.city_list);
        Button btnAdd = findViewById(R.id.btn_add);
        Button btnDelete = findViewById(R.id.btn_delete);

        btnAdd.setOnClickListener(v -> {
            EditText input = new EditText(this);

            input.setHint("Enter city name");

            new AlertDialog.Builder(this)


                    .setTitle("Add City")
                    .setView(input)
                    .setPositiveButton("CONFIRM", (dialog, which) -> {
                        String newCity = input.getText().toString().trim();
                        if (!newCity.isEmpty()) {
                            dataList.add(newCity);
                            cityAdapter.notifyDataSetChanged();
                        }
                    })
                    .setNegativeButton("CANCEL", null)
                    .show();
        });
        btnDelete.setOnClickListener(v -> {
            if (selectedIndex >= 0 && selectedIndex < dataList.size()) {
                dataList.remove(selectedIndex);
                selectedIndex = -1;
                cityAdapter.notifyDataSetChanged();
            }
        });




        String []cities = {"Edmonton", "Vancouver", "Moscow", "Sydney", "Berlin", "Vienna", "Tokyo", "Beijing", "Osaka", "New Delhi"};

        dataList = new ArrayList<>();

        dataList.addAll(Arrays.asList(cities));

        cityAdapter = new ArrayAdapter<>(this, R.layout.content, dataList);


        cityList.setAdapter(cityAdapter);
        cityList.setOnItemClickListener((parent, view, position, id) -> {
            selectedIndex = position;
        });


    }
}