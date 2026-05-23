package com.example.complaintmanagementsystem;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class ViewComplaintActivity
        extends AppCompatActivity {

    DatabaseHelper databaseHelper;

    Button viewBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(
                R.layout.activity_view_complaint);

        viewBtn =
                findViewById(R.id.viewBtn);

        databaseHelper =
                new DatabaseHelper(this);

        viewBtn.setOnClickListener(v -> {

            Cursor result =
                    databaseHelper.getAllData();

            if(result.getCount()==0){

                showMessage("Error",
                        "No Data Found");

                return;
            }

            StringBuilder buffer =
                    new StringBuilder();

            while(result.moveToNext()){

                buffer.append("ID: ")
                        .append(result.getString(0))
                        .append("\n");

                buffer.append("Title: ")
                        .append(result.getString(1))
                        .append("\n");

                buffer.append("Description: ")
                        .append(result.getString(2))
                        .append("\n\n");
            }

            showMessage("Complaints",
                    buffer.toString());

        });
    }

    public void showMessage(String title,
                            String message){

        AlertDialog.Builder builder =
                new AlertDialog.Builder(this);

        builder.setCancelable(true);

        builder.setTitle(title);

        builder.setMessage(message);

        builder.show();
    }
}