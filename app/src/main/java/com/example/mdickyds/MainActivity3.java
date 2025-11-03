package com.example.mdickyds;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity3 extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main3);

        Button next = findViewById(R.id.btnNext3);
        next.setOnClickListener(v ->
                        startActivity(new Intent(this, MainActivity4.class))
                );
    }
}