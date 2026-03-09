package com.example.oop_week8_calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText inputFirstNumber;
    EditText inputSecondNumber;

    Button buttonPlus;
    Button buttonMinus;
    Button buttonMultiply;
    Button buttonDivide;

    TextView textResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputFirstNumber = findViewById(R.id.inputFirstNumber);
        inputSecondNumber = findViewById(R.id.inputSecondNumber);

        buttonPlus = findViewById(R.id.buttonPlus);
        buttonMinus = findViewById(R.id.buttonMinus);
        buttonMultiply = findViewById(R.id.buttonMultiply);
        buttonDivide = findViewById(R.id.buttonDivide);

        textResult = findViewById(R.id.textResult);

        buttonPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                double num1 = Double.parseDouble(inputFirstNumber.getText().toString());
                double num2 = Double.parseDouble(inputSecondNumber.getText().toString());

                double result = num1 + num2;

                textResult.setText("Result: " + result);
            }
        });

        buttonMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                double num1 = Double.parseDouble(inputFirstNumber.getText().toString());
                double num2 = Double.parseDouble(inputSecondNumber.getText().toString());

                double result = num1 - num2;

                textResult.setText("Result: " + result);
            }
        });

        buttonMultiply.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                double num1 = Double.parseDouble(inputFirstNumber.getText().toString());
                double num2 = Double.parseDouble(inputSecondNumber.getText().toString());

                double result = num1 * num2;

                textResult.setText("Result: " + result);
            }
        });

        buttonDivide.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                double num1 = Double.parseDouble(inputFirstNumber.getText().toString());
                double num2 = Double.parseDouble(inputSecondNumber.getText().toString());

                if (num2 == 0) {
                    textResult.setText("Cannot divide by zero");
                } else {
                    double result = num1 / num2;
                    textResult.setText("Result: " + result);
                }
            }
        });
    }
}