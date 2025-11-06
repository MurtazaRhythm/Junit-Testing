package com.example.mycalculator;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import java.math.BigDecimal;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    // Number buttons
    Button btn0, btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9;

    // Operator buttons
    Button btn_plus, btn_minus, btn_multiply, btn_divide, btn_equal, btn_clear;

    // Display
    TextView text_display;

    boolean num_on_display = false;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize number buttons
        btn0 = findViewById(R.id.btn0);
        btn1 = findViewById(R.id.btn1);
        btn2 = findViewById(R.id.btn2);
        btn3 = findViewById(R.id.btn3);
        btn4 = findViewById(R.id.btn4);
        btn5 = findViewById(R.id.btn5);
        btn6 = findViewById(R.id.btn6);
        btn7 = findViewById(R.id.btn7);
        btn8 = findViewById(R.id.btn8);
        btn9 = findViewById(R.id.btn9);

        // Initialize operator buttons
        btn_plus = findViewById(R.id.btn_plus);
        btn_minus = findViewById(R.id.btn_minus);
        btn_multiply = findViewById(R.id.btn_multiply);
        btn_divide = findViewById(R.id.btn_divide);
        btn_equal = findViewById(R.id.btn_equal);
        btn_clear = findViewById(R.id.btn_clear);

        // Initialize display
        text_display = findViewById(R.id.textview_input_display);

        setClickListeners();
    }

    private void setClickListeners() {
        // Numbers
        btn0.setOnClickListener(this);
        btn1.setOnClickListener(this);
        btn2.setOnClickListener(this);
        btn3.setOnClickListener(this);
        btn4.setOnClickListener(this);
        btn5.setOnClickListener(this);
        btn6.setOnClickListener(this);
        btn7.setOnClickListener(this);
        btn8.setOnClickListener(this);
        btn9.setOnClickListener(this);

        // Operators
        btn_plus.setOnClickListener(this);
        btn_minus.setOnClickListener(this);
        btn_multiply.setOnClickListener(this);
        btn_divide.setOnClickListener(this);
        btn_equal.setOnClickListener(this);
        btn_clear.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        if(num_on_display){
            clear_display();
            num_on_display = false;
        }

        switch (v.getId()) {
            // Numbers
            case R.id.btn0: addNumber("0"); break;
            case R.id.btn1: addNumber("1"); break;
            case R.id.btn2: addNumber("2"); break;
            case R.id.btn3: addNumber("3"); break;
            case R.id.btn4: addNumber("4"); break;
            case R.id.btn5: addNumber("5"); break;
            case R.id.btn6: addNumber("6"); break;
            case R.id.btn7: addNumber("7"); break;
            case R.id.btn8: addNumber("8"); break;
            case R.id.btn9: addNumber("9"); break;

            // Operators
            case R.id.btn_plus: addNumber("+"); break;
            case R.id.btn_minus: addNumber("-"); break;
            case R.id.btn_multiply: addNumber("*"); break;
            case R.id.btn_divide: addNumber("/"); break;

            case R.id.btn_equal:
                try {
                    String result = evaluate(text_display.getText().toString());
                    text_display.setText(result);
                } catch (Exception e) {
                    text_display.setText("Error");
                }
                num_on_display = true;
                break;

            case R.id.btn_clear:
                clear_display();
                num_on_display = false;
                break;
        }
    }

    private String evaluate(String expression) throws Exception {
        String result = MathEval.eval(expression);
        BigDecimal decimal = new BigDecimal(result);
        return decimal.setScale(2, BigDecimal.ROUND_HALF_UP).toPlainString();
    }

    private void addNumber(String number) {
        text_display.setText(text_display.getText() + number);
    }

    private void clear_display() {
        text_display.setText("");
    }
}
