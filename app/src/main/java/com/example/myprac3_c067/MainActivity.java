package com.example.myprac3_c067;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText display;
    double num1;
    String op = "";
    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        display = findViewById(R.id.display);

        Button b0 = findViewById(R.id.b0);
        Button b1 = findViewById(R.id.b1);
        Button b2 = findViewById(R.id.b2);
        Button b3 = findViewById(R.id.b3);
        Button b4 = findViewById(R.id.b4);
        Button b5 = findViewById(R.id.b5);
        Button b6 = findViewById(R.id.b6);
        Button b7 = findViewById(R.id.b7);
        Button b8 = findViewById(R.id.b8);
        Button b9 = findViewById(R.id.b0);
        Button bplus = findViewById(R.id.bplus);
        Button bminus = findViewById(R.id.bminus);
        Button bmul = findViewById(R.id.bmul);
        Button bdiv = findViewById(R.id.bdiv);
        Button bequal = findViewById(R.id.bequal);
        Button bclear = findViewById(R.id.bclear);

        b0.setOnClickListener(v -> display.append("0"));
        b1.setOnClickListener(v -> display.append("1"));
        b2.setOnClickListener(v -> display.append("2"));
        b3.setOnClickListener(v -> display.append("3"));
        b4.setOnClickListener(v -> display.append("4"));
        b5.setOnClickListener(v -> display.append("5"));
        b6.setOnClickListener(v -> display.append("6"));
        b7.setOnClickListener(v -> display.append("7"));
        b8.setOnClickListener(v -> display.append("8"));
        b9.setOnClickListener(v -> display.append("9"));



    }

}