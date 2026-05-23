package com.example.complaintmanagementsystem;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AddActivity extends AppCompatActivity {

    EditText title, description;
    Button submitBtn;

    DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_add);

        title = findViewById(R.id.title);

        description =
                findViewById(R.id.description);

        submitBtn =
                findViewById(R.id.submitBtn);

        databaseHelper =
                new DatabaseHelper(this);

        submitBtn.setOnClickListener(v -> {

            String complaintTitle =
                    title.getText().toString();

            String complaintDescription =
                    description.getText().toString();

            if (complaintTitle.isEmpty()
                    || complaintDescription.isEmpty()) {

                Toast.makeText(this,
                        "Fill all fields",
                        Toast.LENGTH_SHORT).show();

            } else {

                boolean insert =
                        databaseHelper.insertData(
                                complaintTitle,
                                complaintDescription);

                if (insert) {

                    Toast.makeText(this,
                            "Complaint Added",
                            Toast.LENGTH_SHORT).show();

                    title.setText("");

                    description.setText("");

                } else {

                    Toast.makeText(this,
                            "Error",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}