package com.example.tiptime;
import com.example.app4.R;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.materialswitch.MaterialSwitch;
import com.google.android.material.textfield.TextInputEditText;

import android.widget.TextView;

import java.text.NumberFormat;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private TextInputEditText costEditText;
    private TextInputEditText percentageEditText;
    private MaterialSwitch roundUpSwitch;
    private TextView tipResultTextView;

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

        costEditText = findViewById(R.id.cost_of_service_edit_text);
        percentageEditText = findViewById(R.id.tip_percentage_edit_text);
        roundUpSwitch = findViewById(R.id.round_up_switch);
        tipResultTextView = findViewById(R.id.tip_result);

        TextWatcher watcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                calculateTip();
            }

            @Override
            public void afterTextChanged(Editable s) { }
        };

        costEditText.addTextChangedListener(watcher);
        percentageEditText.addTextChangedListener(watcher);
        roundUpSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> calculateTip());

        calculateTip();
    }

    private void calculateTip() {
        String costText = costEditText.getText() != null ? costEditText.getText().toString().trim() : "";
        String percentText = percentageEditText.getText() != null ? percentageEditText.getText().toString().trim() : "";

        double cost = costText.isEmpty() ? 0.0 : parseDoubleSafe(costText);
        double tipPercent = percentText.isEmpty() ? 0.0 : parseDoubleSafe(percentText);

        double tip = (tipPercent / 100.0) * cost;
        if (roundUpSwitch.isChecked()) {
            tip = Math.ceil(tip);
        }

        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(Locale.US);
        String formattedTip = currencyFormat.format(tip);
        tipResultTextView.setText(getString(R.string.tip_amount, formattedTip));
    }

    private double parseDoubleSafe(String value) {
        try {
            return Double.parseDouble(value);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }
}