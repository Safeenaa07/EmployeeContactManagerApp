package com.example.employeecontactmanagerapp;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText etName, etId, etPhone;
    Spinner spDepartment;
    Button btnSave, btnView;

    public static ArrayList<String> employeeList = new ArrayList<>();

    String[] departments = {"HR", "Sales", "IT", "Marketing"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        etId = findViewById(R.id.etId);
        etPhone = findViewById(R.id.etPhone);
        spDepartment = findViewById(R.id.spDepartment);
        btnSave = findViewById(R.id.btnSave);
        btnView = findViewById(R.id.btnView);

        ArrayAdapter<String> spinnerAdapter =
                new ArrayAdapter<>(this,
                        android.R.layout.simple_spinner_dropdown_item,
                        departments);

        spDepartment.setAdapter(spinnerAdapter);

        btnSave.setOnClickListener(v -> {

            String name = etName.getText().toString();
            String id = etId.getText().toString();
            String phone = etPhone.getText().toString();
            String dept = spDepartment.getSelectedItem().toString();

            if(name.isEmpty() || id.isEmpty() || phone.isEmpty()){
                Toast.makeText(this,"Fill all fields",Toast.LENGTH_SHORT).show();
                return;
            }

            String data = name + " | " + id + " | " + phone + " | " + dept;

            employeeList.add(data);

            Toast.makeText(this,"Employee Saved",Toast.LENGTH_SHORT).show();

            etName.setText("");
            etId.setText("");
            etPhone.setText("");
        });

        btnView.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, DisplayActivity.class);
            startActivity(intent);
        });
    }
}