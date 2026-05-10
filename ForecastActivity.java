package com.example.studentapp;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Random;

public class ForecastActivity extends AppCompatActivity {

    private EditText etCityName;
    private ListView lvForecast;
    private Button btnSimulate;
    private String[] conditions = {"Sunny", "Cloudy", "Rainy", "Partly Cloudy", "Thunderstorm"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forecast);

        etCityName = findViewById(R.id.etCityName);
        lvForecast = findViewById(R.id.lvForecast);
        btnSimulate = findViewById(R.id.btnSimulate);

        btnSimulate.setOnClickListener(v -> {
            String city = etCityName.getText().toString().trim();
            if (city.isEmpty()) {
                Toast.makeText(this, "Please enter a city name", Toast.LENGTH_SHORT).show();
            } else {
                generateForecast(city);
            }
        });
    }

    private void generateForecast(String city) {
        ArrayList<String> forecastList = new ArrayList<>();
        Random random = new Random();

        forecastList.add("Showing Forecast for: " + city.toUpperCase());
        forecastList.add("------------------------------------");

        // Loop to generate 5 days of data
        for (int i = 1; i <= 5; i++) {
            int temp = random.nextInt(15) + 10; // Random temp between 10 and 25
            String condition = conditions[random.nextInt(conditions.length)];
            forecastList.add("Day " + i + ": " + temp + "°C | " + condition);
        }

        // Display in ListView
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                forecastList
        );
        lvForecast.setAdapter(adapter);
    }
}