package com.example.myprac3_c067;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText display;
    double total = 0;
    String op = "";
    String current = "";
    String shown = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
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
        Button b9 = findViewById(R.id.b9);
        Button bplus = findViewById(R.id.bplus);
        Button bminus = findViewById(R.id.bminus);
        Button bmul = findViewById(R.id.bmul);
        Button bdiv = findViewById(R.id.bdiv);
        Button bequal = findViewById(R.id.bequal);
        Button bclear = findViewById(R.id.bclear);

        b0.setOnClickListener(v -> addDigit("0"));
        b1.setOnClickListener(v -> addDigit("1"));
        b2.setOnClickListener(v -> addDigit("2"));
        b3.setOnClickListener(v -> addDigit("3"));
        b4.setOnClickListener(v -> addDigit("4"));
        b5.setOnClickListener(v -> addDigit("5"));
        b6.setOnClickListener(v -> addDigit("6"));
        b7.setOnClickListener(v -> addDigit("7"));
        b8.setOnClickListener(v -> addDigit("8"));
        b9.setOnClickListener(v -> addDigit("9"));

        bplus.setOnClickListener(v -> addOperator("+"));
        bminus.setOnClickListener(v -> addOperator("-"));
        bmul.setOnClickListener(v -> addOperator("*"));
        bdiv.setOnClickListener(v -> addOperator("/"));

        bequal.setOnClickListener(v -> {
            if (current.isEmpty()) {
                return;
            }
            calculate();
            shown = formatNumber(total);
            display.setText(shown);
            current = shown;
            op = "";
        });

        bclear.setOnClickListener(v -> {
            total = 0;
            op = "";
            current = "";
            shown = "";
            display.setText("");
        });
    }

    void addDigit(String d) {
        if (op.isEmpty() && !shown.isEmpty() && current.equals(shown)) {
            shown = "";
            current = "";
        }
        current = current + d;
        shown = shown + d;
        display.setText(shown);
    }

    void addOperator(String o) {
        if (current.isEmpty()) {
            return;
        }
        calculate();
        op = o;
        shown = shown + o;
        display.setText(shown);
        current = "";
    }

    void calculate() {
        double num = Double.parseDouble(current);
        if (op.isEmpty()) {
            total = num;
        } else if (op.equals("+")) {
            total = total + num;
        } else if (op.equals("-")) {
            total = total - num;
        } else if (op.equals("*")) {
            total = total * num;
        } else if (op.equals("/")) {
            total = total / num;
        }
    }

    String formatNumber(double n) {
        if (n == (long) n) {
            return String.valueOf((long) n);
        }
        return String.valueOf(n);
    }
}