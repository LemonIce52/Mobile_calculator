package com.example.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.calculator.calculateModule.CommandCalculator;
import com.google.android.material.textfield.TextInputLayout;

import java.util.Objects;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        TextInputLayout input = findViewById(R.id.input);
        Button equals = findViewById(R.id.equals);
        TextView result = findViewById(R.id.result);
        CommandCalculator calculator = new CommandCalculator();

        equals.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String example = Objects.requireNonNull(input.getEditText()).getText().toString();
                StringBuilder answer = new StringBuilder("result = ");
                answer.append(calculator.input(example));

                result.setText(answer);
                Objects.requireNonNull(input.getEditText()).setText("");
            }
        });
    }
}