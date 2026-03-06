package com.example.listycity;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {

    ListView cityList;
    ArrayAdapter<City> cityAdapter;
    ArrayList<City> dataList;

    Button addButton, deleteButton;
    EditText cityInput, provinceInput;

    int selected_index = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cityList = findViewById(R.id.city_list);
        addButton = findViewById(R.id.addButton);
        deleteButton = findViewById(R.id.deleteButton);
        cityInput = findViewById(R.id.cityInput);
        provinceInput = findViewById(R.id.provinceInput);

        dataList = new ArrayList<>();


        dataList.add(new City("Multan", "Punjab"));
        dataList.add(new City("Peshawar", "KPK"));
        dataList.add(new City("Quetta", "Balochistan"));
        dataList.add(new City("Hunza", "Gilgit Baltistan"));
        dataList.add(new City("Muzaffarabad", "Azad Kashmir"));
        dataList.add(new City("Sialkot", "Punjab"));
        dataList.add(new City("Karachi", "Sindh"));
        dataList.add(new City("Lahore", "Punjab"));

        cityAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                dataList
        );

        cityList.setAdapter(cityAdapter);

        // SELECTing city (for editing)
        cityList.setOnItemClickListener((parent, view, position, id) -> {
            selected_index = position;
            City selectedCity = dataList.get(position);

            cityInput.setText(selectedCity.getName());
            provinceInput.setText(selectedCity.getProvince());

            Toast.makeText(this,
                    "Editing city",
                    Toast.LENGTH_SHORT).show();
        });

        // ADDing or EDITing
        addButton.setOnClickListener(v -> {
            String cityName = cityInput.getText().toString().trim();
            String provinceName = provinceInput.getText().toString().trim();

            if (cityName.isEmpty() || provinceName.isEmpty()) {
                Toast.makeText(this,
                        "Enter city and province!",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            if (selected_index == -1) {
                // ADD
                dataList.add(new City(cityName, provinceName));
                Toast.makeText(this,
                        "City added",
                        Toast.LENGTH_SHORT).show();
            } else {
                // EDIT
                City city = dataList.get(selected_index);
                city.setName(cityName);
                city.setProvince(provinceName);
                selected_index = -1;

                Toast.makeText(this,
                        "City updated",
                        Toast.LENGTH_SHORT).show();
            }

            cityAdapter.notifyDataSetChanged();
            cityInput.setText("");
            provinceInput.setText("");
        });

        // DELETE
        deleteButton.setOnClickListener(v -> {
            if (selected_index == -1) {
                Toast.makeText(this,
                        "Select a city to delete!",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            dataList.remove(selected_index);
            cityAdapter.notifyDataSetChanged();
            selected_index = -1;
            cityInput.setText("");
            provinceInput.setText("");
        });
    }
}