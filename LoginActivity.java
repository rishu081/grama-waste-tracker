package com.example.gramawastetracke;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_login);

        Button btn = findViewById(R.id.loginBtn);

        btn.setOnClickListener(v ->
                startActivity(new Intent(this, MainActivity.class)));
    }
}