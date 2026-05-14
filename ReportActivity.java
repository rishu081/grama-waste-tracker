package com.example.gramawastetracke;

import android.os.Bundle;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.*;

public class ReportActivity extends AppCompatActivity {

    DatabaseReference ref;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_report);

        EditText edit = findViewById(R.id.editText);
        Button btn = findViewById(R.id.submitBtn);

        ref = FirebaseDatabase.getInstance().getReference("reports");

        btn.setOnClickListener(v -> {
            String text = edit.getText().toString();
            ref.push().setValue(text);

            Toast.makeText(this, "Reported", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}