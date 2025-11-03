package com.example.mdickyds;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity2 extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        Button next = findViewById(R.id.btnNext2);
        next.setOnClickListener(v ->
                        startActivity(new Intent(this, MainActivity3.class ))
                );}
}