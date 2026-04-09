package com.example.courseapp;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SubjectActivity extends AppCompatActivity {

    CheckBox mathCheck, scienceCheck, englishCheck;
    RadioGroup attendanceGroup;
    Button submitBtn;

    String studentName;
    SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_subject);

        // Get student name from intent
        Intent intent = getIntent();
        studentName = intent.getStringExtra("student_name");

        // Initialize views
        mathCheck = findViewById(R.id.checkMath);
        scienceCheck = findViewById(R.id.checkScience);
        englishCheck = findViewById(R.id.checkEnglish);
        attendanceGroup = findViewById(R.id.attendanceGroup);
        submitBtn = findViewById(R.id.submitBtn);

        // Open or create DB and table
        db = openOrCreateDatabase("SliteDb", Context.MODE_PRIVATE, null);
        db.execSQL("CREATE TABLE IF NOT EXISTS subject_attendance(id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, subject TEXT, attendance TEXT)");

        // Button listener
        submitBtn.setOnClickListener(v -> saveSubjectAttendance());
    }

    private void saveSubjectAttendance() {
        String attendanceStatus;
        int selectedId = attendanceGroup.getCheckedRadioButtonId();

        if (selectedId == -1) {
            Toast.makeText(this, "Please select attendance", Toast.LENGTH_SHORT).show();
            return;
        }

        attendanceStatus = ((RadioButton) findViewById(selectedId)).getText().toString();

        if (mathCheck.isChecked()) saveRecord("Math", attendanceStatus);
        if (scienceCheck.isChecked()) saveRecord("Science", attendanceStatus);
        if (englishCheck.isChecked()) saveRecord("English", attendanceStatus);


        Toast.makeText(this, "Subjects & attendance updated!", Toast.LENGTH_SHORT).show();
        finish();
    }

    private void saveRecord(String subject, String attendance) {
        ContentValues values = new ContentValues();
        values.put("name", studentName);
        values.put("subject", subject);
        values.put("attendance", attendance);
        db.insert("subject_attendance", null, values);
    }
}

