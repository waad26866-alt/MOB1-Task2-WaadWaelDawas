package com.example.tipcalculatorapp;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.example.tipcalculatorapp.databinding.ActivityMainBinding;
import com.google.android.material.materialswitch.MaterialSwitch;
import com.google.android.material.textfield.TextInputEditText;

import java.util.Locale;


public class MainActivity extends AppCompatActivity {

    public static ActivityMainBinding mainBinding;
    private TextInputEditText etBillAmount;
    private TextInputEditText etTipPercentage;
    private MaterialSwitch switchRoundUp;
    private TextView Result;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        mainBinding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(mainBinding.getRoot());mainBinding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(mainBinding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        TextWatcher instantWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                calculateTip();
            }
            @Override
            public void afterTextChanged(Editable s) {
            }
        };
        mainBinding.etBillAmount.addTextChangedListener(instantWatcher);
        mainBinding.etTipPercentage.addTextChangedListener(instantWatcher);
        // إعادة الحساب فوراً عند تبديل مفتاح التقريب
        mainBinding.switchRoundUp.setOnCheckedChangeListener((buttonView, isChecked) -> calculateTip());
    }

    private void calculateTip() {
        String billStr = mainBinding.etBillAmount.getText().toString().trim();
        String percentStr = mainBinding.etTipPercentage.getText().toString().trim();
        // إذا الحقل فاضي نعتبر قيمته صفر حتى ما يصير خطأ
        double bill = billStr.isEmpty() ? 0 : Double.parseDouble(billStr);
        double percent = percentStr.isEmpty() ? 0 : Double.parseDouble(percentStr);
        double tip = bill * (percent / 100.0);
        // إذا المفتاح مفعّل نقرّب للأعلى
        if (mainBinding.switchRoundUp.isChecked()) {
            tip = Math.ceil(tip);
        }
        mainBinding.Result.setText(String.format(Locale.US, "Tip Amount: $%.2f", tip));
    }
}

