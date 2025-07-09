// MainActivity.java
package com.example.fitnesstracker;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView stepsText, caloriesText, distanceText;
    Button addActivityBtn;

    // Dummy values
    int steps = 4213;
    double distance = 2.9; // in kilometers
    int calories = 234;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        stepsText = findViewById(R.id.stepsText);
        caloriesText = findViewById(R.id.caloriesText);
        distanceText = findViewById(R.id.distanceText);
        addActivityBtn = findViewById(R.id.addActivityBtn);

        // Set dummy data (later from sensors/db)
        updateDashboard();

        addActivityBtn.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddActivity.class);
            startActivity(intent);
        });
    }

    private void updateDashboard() {
        stepsText.setText("Steps: " + steps);
        caloriesText.setText("Calories: " + calories + " kcal");
        distanceText.setText("Distance: " + distance + " km");
    }
}