
package com.sam.checkbox;

import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import android.widget.ToggleButton;
import android.widget.Switch;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView tv;
    CheckBox cb;
    ToggleButton tb;
    Switch sw;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tv = findViewById(R.id.textview);
        cb = findViewById(R.id.checkbox);
        tb = findViewById(R.id.toggleButton);
        sw = findViewById(R.id.switvhBtn);

        // CheckBox
        cb.setOnCheckedChangeListener(
                new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(
                    CompoundButton buttonView, boolean isChecked) {

                if (isChecked) {
                    tv.setTextSize(30);
                } else {
                    tv.setTextSize(20);
                }
            }
        });

        // ToggleButton
        tb.setOnCheckedChangeListener(
                new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(
                    CompoundButton buttonView, boolean isChecked) {

                if (isChecked) {
                    tv.setTextSize(40);
                } else {
                    tv.setTextSize(20);
                }
            }
        });

        // Switch
        sw.setOnCheckedChangeListener(
                new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(
                    CompoundButton buttonView, boolean isChecked) {

                if (isChecked) {
                    tv.setTextSize(50);
                } else {
                    tv.setTextSize(20);
                }
            }
        });
    }
}
