package com.example.gramawastetracke;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class StartActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_start);

        Button user = findViewById(R.id.btnUser);
        Button driver = findViewById(R.id.btnDriver);

        user.setOnClickListener(v ->
                startActivity(new Intent(this, LoginActivity.class)));

        driver.setOnClickListener(v ->
                startActivity(new Intent(this, LoginActivity.class)));
    }
}