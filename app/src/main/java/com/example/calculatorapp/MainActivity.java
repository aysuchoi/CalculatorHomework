package com.example.calculatorapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText inputFirstNumber = findViewById(R.id.inputFirstNumber);
        EditText inputSecondNumber = findViewById(R.id.inputSecondNumber);
        TextView textResult = findViewById(R.id.textResult);

        Button buttonPlus = findViewById(R.id.buttonPlus);
        Button buttonMinus = findViewById(R.id.buttonMinus);
        Button buttonMultiply = findViewById(R.id.buttonMultiply);
        Button buttonDivide = findViewById(R.id.buttonDivide);

        buttonPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                double number1 = Double.parseDouble(inputFirstNumber.getText().toString());
                double number2 = Double.parseDouble(inputSecondNumber.getText().toString());
                double result = number1 + number2;
                textResult.setText(String.valueOf(result));
            }
        });

        buttonMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                double number1 = Double.parseDouble(inputFirstNumber.getText().toString());
                double number2 = Double.parseDouble(inputSecondNumber.getText().toString());
                double result = number1 - number2;
                textResult.setText(String.valueOf(result));
            }
        });

        buttonMultiply.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                double number1 = Double.parseDouble(inputFirstNumber.getText().toString());
                double number2 = Double.parseDouble(inputSecondNumber.getText().toString());
                double result = number1 * number2;
                textResult.setText(String.valueOf(result));
            }
        });

        buttonDivide.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                double number1 = Double.parseDouble(inputFirstNumber.getText().toString());
                double number2 = Double.parseDouble(inputSecondNumber.getText().toString());
                double result = number1 / number2;
                textResult.setText(String.valueOf(result));
            }
        });
    }
}