package com.examples.fuelplan;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText editTextDailyKm;
    private AppCompatButton btnCalc, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textFuelPlanResult;
    private String resultText = "";

    DecimalFormat format = new DecimalFormat("#,##0.00");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextDailyKm = findViewById(R.id.editTextDailyKm);
        btnCalc = findViewById(R.id.btnCalculateFuelPlan);
        btnCopy = findViewById(R.id.btnCopyFuelPlan);
        btnShare = findViewById(R.id.btnShareFuelPlan);
        btnReset = findViewById(R.id.btnResetFuelPlan);
        resultCard = findViewById(R.id.resultCardFuelPlan);
        textFuelPlanResult = findViewById(R.id.textFuelPlanResult);

        resultCard.setVisibility(View.VISIBLE);
        textFuelPlanResult.setText("Monthly fuel use will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateMonthly();
            }
        });

        btnCopy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyResult();
            }
        });

        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareResult();
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetFields();
            }
        });
    }

    private void calculateMonthly() {
        String dailyStr = editTextDailyKm.getText().toString().trim();

        if (dailyStr.isEmpty()) {
            Toast.makeText(this, "Enter daily route (km).", Toast.LENGTH_SHORT).show();
            return;
        }
        try {
            double daily = Double.parseDouble(dailyStr);
            if (daily <= 0) {
                Toast.makeText(this, "Please enter a positive value.", Toast.LENGTH_SHORT).show();
                return;
            }
            double monthly = daily * 30;
            resultText = "Estimated monthly route: " + format.format(monthly) + " km";
            textFuelPlanResult.setText(resultText);

            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
            // Do not clear input on calculate
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Enter a valid number.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("FuelPlan Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextDailyKm.setText("");
        resultText = "";
        textFuelPlanResult.setText("Monthly fuel use will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}