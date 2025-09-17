package com.example.simplecalculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText display;
    double num1 = 0, num2 = 0;
    String operator = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        display = findViewById(R.id.display);
    }

    public void onNumberClick(View view) {
        Button button = (Button) view;
        display.append(button.getText());
    }

    public void onOperatorClick(View view) {
        Button button = (Button) view;
        num1 = Double.parseDouble(display.getText().toString());
        operator = button.getText().toString();
        display.setText("");
    }

    public void onEqualsClick(View view) {
        num2 = Double.parseDouble(display.getText().toString());
        double result = 0;
        switch (operator) {
            case "+": result = num1 + num2; break;
            case "-": result = num1 - num2; break;
            case "*": result = num1 * num2; break;
            case "/": if (num2 != 0) result = num1 / num2; break;
        }
        display.setText(String.valueOf(result));
    }

    public void onClearClick(View view) {
        display.setText("");
        num1 = num2 = 0;
        operator = "";
    }
}
