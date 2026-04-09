package com.example.courseapp;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class view extends AppCompatActivity {

    ListView lst1;
    ArrayList<String> titles = new ArrayList<>();
    ArrayAdapter<String> arrayAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view);

        lst1 = findViewById(R.id.lst1);
        Button homeBtn = findViewById(R.id.btn_home);

        // Open or create the database
        SQLiteDatabase db = openOrCreateDatabase("SliteDb", Context.MODE_PRIVATE, null);

        // Query the database
        Cursor c = db.rawQuery("SELECT * FROM records", null);
        int idIndex = c.getColumnIndex("id");
        int nameIndex = c.getColumnIndex("name");
        int courseIndex = c.getColumnIndex("course");
        int feeIndex = c.getColumnIndex("fee");

        final ArrayList<student> studList = new ArrayList<>();
        titles.clear();

        if (c.moveToFirst()) {
            do {
                student stu = new student();
                stu.id = c.getString(idIndex);
                stu.name = c.getString(nameIndex);
                stu.course = c.getString(courseIndex);
                stu.fee = c.getString(feeIndex);

                studList.add(stu);

                titles.add(stu.id + "\t" + stu.name + "\t" + stu.course + "\t" + stu.fee);
            } while (c.moveToNext());
        }

        arrayAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, titles);
        lst1.setAdapter(arrayAdapter);

        // Home button click
        homeBtn.setOnClickListener(v -> {
            Intent intent = new Intent(view.this, MainActivity.class);
            startActivity(intent);
            finish();
        });

        // On item click
        lst1.setOnItemClickListener((parent, view, position, id) -> {
            student selectedStudent = studList.get(position);
            Intent intent = new Intent(getApplicationContext(), edit.class);
            intent.putExtra("id", selectedStudent.id);
            intent.putExtra("name", selectedStudent.name);
            intent.putExtra("course", selectedStudent.course);
            intent.putExtra("fee", selectedStudent.fee);
            startActivity(intent);
        });

        c.close(); // Don't forget to close the cursor
        db.close(); // Close the database
    }
}
