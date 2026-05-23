package com.example.complaintmanagementsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    Button addBtn, viewBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        addBtn = findViewById(R.id.addBtn);
        viewBtn = findViewById(R.id.viewBtn);

        addBtn.setOnClickListener(v -> {

            Intent intent =
                    new Intent(HomeActivity.this,
                            AddActivity.class);

            startActivity(intent);

        });

        viewBtn.setOnClickListener(v -> {

            Intent intent =
                    new Intent(HomeActivity.this,
                            ViewComplaintActivity.class);

            startActivity(intent);

        });
    }
}