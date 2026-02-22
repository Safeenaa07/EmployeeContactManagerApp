package com.example.employeecontactmanagerapp;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.*;

public class DisplayActivity extends AppCompatActivity {

    ListView listView;
    Button btnCall, btnSMS, btnEmail;

    String selectedPhone = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_display);

        listView = findViewById(R.id.listView);
        btnCall = findViewById(R.id.btnCall);
        btnSMS = findViewById(R.id.btnSMS);
        btnEmail = findViewById(R.id.btnEmail);

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this,
                        android.R.layout.simple_list_item_1,
                        MainActivity.employeeList);

        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {

            String selected = MainActivity.employeeList.get(position);
            String[] parts = selected.split("\\|");
            selectedPhone = parts[2].trim();

            Toast.makeText(this,
                    "Selected: " + parts[0],
                    Toast.LENGTH_SHORT).show();
        });

        btnCall.setOnClickListener(v -> confirmAction("call"));
        btnSMS.setOnClickListener(v -> confirmAction("sms"));
        btnEmail.setOnClickListener(v -> confirmAction("email"));
    }

    private void confirmAction(String type){

        if(selectedPhone.isEmpty()){
            Toast.makeText(this,"Select employee first",Toast.LENGTH_SHORT).show();
            return;
        }

        new AlertDialog.Builder(this)
                .setTitle("Confirm")
                .setMessage("Are you sure?")
                .setPositiveButton("Yes",(dialog,which)->{

                    if(type.equals("call")){
                        startActivity(new Intent(Intent.ACTION_DIAL,
                                Uri.parse("tel:"+selectedPhone)));
                    }
                    else if(type.equals("sms")){
                        startActivity(new Intent(Intent.ACTION_VIEW,
                                Uri.parse("sms:"+selectedPhone)));
                    }
                    else{
                        Intent emailIntent =
                                new Intent(Intent.ACTION_SEND);
                        emailIntent.setType("message/rfc822");
                        startActivity(Intent.createChooser(emailIntent,"Send Email"));
                    }

                })
                .setNegativeButton("Cancel",null)
                .show();
    }
}