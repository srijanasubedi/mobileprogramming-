package com.example.studentapp;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class BloodSearchActivity extends AppCompatActivity {

    private ArrayList<Person> donorList, filteredList;
    private DonorAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_blood_search);

        // 1. Data Source
        donorList = new ArrayList<>();
        donorList.add(new Person("Srijana Subedi", "22", "Kageshwori, Kathmandu", "O+", "9808456700"));
        donorList.add(new Person("Raman Rai", "19", "Kirtipur, Kathmandu", "A+", "9800000000"));
        donorList.add(new Person("Sita Sharma", "22", "Patan, Lalitpur", "O-", "9811111111"));
        donorList.add(new Person("Santos Thakur", "21", "Tokha, Kathmandu", "B+", "9863462550"));
        donorList.add(new Person("Aryan Nepal", "20", "Bhaktapur", "AB+", "9822222222"));
        donorList.add(new Person("Samjhana Subedi ", "20", "Bhaktapur", "AB+", "9822222222"));
        donorList.add(new Person("renu Rai", "19", "Kirtipur, Kathmandu", "O+", "9800888000"));
        donorList.add(new Person("Sita kumal", "22", "Patan, Lalitpur", "O-", "98111999111"));
        donorList.add(new Person("Ankit Nepal", "20", "Bhaktapur", "AB+", "9822222222"));
        donorList.add(new Person("Samjhana Subedi ", "20", "Bhaktapur", "AB+", "9822222222"));
        donorList.add(new Person("Binod Basnet ", "19", "Kirtipur, Kathmandu", "O+", "9800888000"));
        donorList.add(new Person("fulbabu Odd", "22", "Patan, Lalitpur", "O-", "981188999111"));

        filteredList = new ArrayList<>(donorList);

        // 2. Setup RecyclerView
        RecyclerView rv = findViewById(R.id.rvDonors);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new DonorAdapter(filteredList);
        rv.setAdapter(adapter);

        // 3. Search Logic
        EditText etSearch = findViewById(R.id.etSearchBlood);
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filter(s.toString());
            }
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void afterTextChanged(Editable s) {}
        });
    }

    private void filter(String text) {
        filteredList.clear();
        for (Person p : donorList) {
            if (p.bloodGroup.toLowerCase().contains(text.toLowerCase())) {
                filteredList.add(p);
            }
        }
        adapter.notifyDataSetChanged();
    }
}