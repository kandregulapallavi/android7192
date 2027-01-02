package com.example.autocomplete;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.MultiAutoCompleteTextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    AutoCompleteTextView auto;
    MultiAutoCompleteTextView multi;

    String[] countries = {
        "India",
        "Australia",
        "America",
        "Indonesia",
        "Japan",
        "Germany",
        "Canada"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        auto = findViewById(R.id.auto);
        multi = findViewById(R.id.multi);

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_dropdown_item_1line,
                        countries
                );

        auto.setAdapter(adapter);

        multi.setAdapter(adapter);

        multi.setTokenizer(
                new MultiAutoCompleteTextView.CommaTokenizer()
        );
    }
}