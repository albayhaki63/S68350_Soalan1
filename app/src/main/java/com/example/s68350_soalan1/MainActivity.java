package com.example.s68350_soalan1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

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

        EditText etBillAmount = findViewById(R.id.etBillAmount);
        RadioGroup rgTipPercentage = findViewById(R.id.rgTipPercentage);
        Button btnCalculate = findViewById(R.id.btnCalculate);

        btnCalculate.setOnClickListener(v -> {
            String billStr = etBillAmount.getText().toString();
            if (billStr.isEmpty()) {
                Toast.makeText(MainActivity.this, "Bill amount must not be empty", Toast.LENGTH_SHORT).show();
                return;
            }

            double billAmount;
            try {
                billAmount = Double.parseDouble(billStr);
            } catch (NumberFormatException e) {
                Toast.makeText(MainActivity.this, "Invalid bill amount", Toast.LENGTH_SHORT).show();
                return;
            }

            if (billAmount <= 0) {
                Toast.makeText(MainActivity.this, "Bill amount must be other than 0", Toast.LENGTH_SHORT).show();
                return;
            }

            int selectedId = rgTipPercentage.getCheckedRadioButtonId();
            if (selectedId == -1) {
                Toast.makeText(MainActivity.this, "Please select a tip percentage", Toast.LENGTH_SHORT).show();
                return;
            }

            double tipPercent = 0;
            if (selectedId == R.id.rb5) {
                tipPercent = 5;
            } else if (selectedId == R.id.rb10) {
                tipPercent = 10;
            } else if (selectedId == R.id.rb15) {
                tipPercent = 15;
            }

            double tip = (billAmount * tipPercent) / 100;
            String message = String.format("Tip Amount: RM%.2f", tip);
            Toast.makeText(MainActivity.this, message, Toast.LENGTH_SHORT).show();
        });
    }
}