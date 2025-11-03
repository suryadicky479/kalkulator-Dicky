package com.example.mdickyds; // GANTI sesuai package project kamu

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.view.View;

public class MainActivity4 extends AppCompatActivity {

    private TextView tvDisplay;
    private String currentInput = "";
    private String operator = "";
    private double firstNum = 0;
    private boolean isNewOp = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main4);

        tvDisplay = findViewById(R.id.tvDisplay);

        // 🔢 Tombol angka
        int[] numberButtons = {
                R.id.button0, R.id.button1, R.id.button2, R.id.button3,
                R.id.button4, R.id.button5, R.id.button6,
                R.id.button7, R.id.button8, R.id.button9
        };

        View.OnClickListener numberListener = v -> {
            Button b = (Button) v;
            if (isNewOp) {
                currentInput = "";
                isNewOp = false;
            }
            currentInput += b.getText().toString();
            tvDisplay.setText(currentInput);
        };

        for (int id : numberButtons) {
            findViewById(id).setOnClickListener(numberListener);
        }

        // ⚙ Tombol operator
        findViewById(R.id.buttonPlus).setOnClickListener(v -> setOperator("+"));
        findViewById(R.id.buttonMinus).setOnClickListener(v -> setOperator("-"));
        findViewById(R.id.buttonMultiply).setOnClickListener(v -> setOperator("*"));
        findViewById(R.id.buttonDivide).setOnClickListener(v -> setOperator("/"));
        findViewById(R.id.buttonPercent).setOnClickListener(v -> setOperator("%"));

        // 🟣 Tombol titik
        findViewById(R.id.buttonDot).setOnClickListener(v -> {
            if (!currentInput.contains(".")) {
                currentInput += ".";
                tvDisplay.setText(currentInput);
            }
        });

        // 🧹 Tombol AC (hapus semua)
        findViewById(R.id.buttonClear).setOnClickListener(v -> {
            currentInput = "";
            operator = "";
            firstNum = 0;
            isNewOp = true;
            tvDisplay.setText("0");
        });

        // ⬅ Tombol DEL (hapus satu karakter)
        findViewById(R.id.buttonDelete).setOnClickListener(v -> {
            if (currentInput.length() > 0) {
                currentInput = currentInput.substring(0, currentInput.length() - 1);
                tvDisplay.setText(currentInput.isEmpty() ? "0" : currentInput);
            }
        });

        // ✅ Tombol =
        findViewById(R.id.buttonEqual).setOnClickListener(v -> calculateResult());
    }

    private void setOperator(String op) {
        try {
            firstNum = Double.parseDouble(currentInput);
        } catch (Exception e) {
            firstNum = 0;
        }
        operator = op;
        isNewOp = true;
    }

    private void calculateResult() {
        double secondNum;
        try {
            secondNum = Double.parseDouble(currentInput);
        } catch (Exception e) {
            secondNum = 0;
        }

        double result = 0;

        switch (operator) {
            case "+": result = firstNum + secondNum; break;
            case "-": result = firstNum - secondNum; break;
            case "*": result = firstNum * secondNum; break;
            case "/":
                if (secondNum == 0) {
                    tvDisplay.setText("Error");
                    return;
                } else {
                    result = firstNum / secondNum;
                }
                break;
            case "%": result = firstNum % secondNum; break;
            default: result = secondNum; break;
        }

        // Menampilkan hasil
        tvDisplay.setText(removeTrailingZeros(result));
        currentInput = String.valueOf(result);
        isNewOp = true;
    }

    private String removeTrailingZeros(double value) {
        if (value == (long) value)
            return String.format("%d", (long) value);
        else
            return String.format("%s", value);
    }
}