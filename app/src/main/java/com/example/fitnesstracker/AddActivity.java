// AddActivity.java
package com.example.fitnesstracker;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AddActivity extends AppCompatActivity {

    EditText activityTypeInput, durationInput, caloriesInput;
    Button saveActivityBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add);

        activityTypeInput = findViewById(R.id.activityTypeInput);
        durationInput = findViewById(R.id.durationInput);
        caloriesInput = findViewById(R.id.caloriesInput);
        saveActivityBtn = findViewById(R.id.saveActivityBtn);

        saveActivityBtn.setOnClickListener(v -> {
            String type = activityTypeInput.getText().toString().trim();
            String duration = durationInput.getText().toString().trim();
            String calories = caloriesInput.getText().toString().trim();

            if (type.isEmpty() || duration.isEmpty() || calories.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Activity Saved: " + type, Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }
}
