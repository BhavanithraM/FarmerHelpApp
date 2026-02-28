package com.example.farmerhelpapp;

import android.app.AlertDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class GuidanceActivity extends AppCompatActivity {

    TextView txtGuidance;
    Button btnCall, btnSMS, btnEmail;
    String phone = "9876543210";
    String email = "agrihelp@example.com";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_guidance);

        txtGuidance = findViewById(R.id.txtGuidance);
        btnCall = findViewById(R.id.btnCall);
        btnSMS = findViewById(R.id.btnSMS);
        btnEmail = findViewById(R.id.btnEmail);

        String crop = getIntent().getStringExtra("crop");
        String soil = getIntent().getStringExtra("soil");
        String season = getIntent().getStringExtra("season");

        if (crop == null) crop = "";
        if (soil == null) soil = "";
        if (season == null) season = "";

        String tips = getGuidance(crop, soil, season);

        txtGuidance.setText("Crop: " + crop + "\nSoil: " + soil + "\nSeason: " + season + "\n\nGuidance:\n" + tips);

        btnCall.setOnClickListener(v -> showDialog("call"));
        btnSMS.setOnClickListener(v -> showDialog("sms"));
        btnEmail.setOnClickListener(v -> showDialog("email"));
    }

    private String getGuidance(String crop, String soil, String season) {
        if (crop.equals("Rice")) {
            if (soil.equals("Black Soil") && season.equals("Kharif"))
                return "Best condition for Rice.\nMaintain flooded field.\nUse Nitrogen fertilizer.";
            else if (soil.equals("Red Soil"))
                return "Rice grows moderately.\nEnsure irrigation.\nAdd organic manure.";
            else
                return "Not ideal combination.\nIncrease water supply.";
        }
        if (crop.equals("Wheat")) {
            if (soil.equals("Black Soil") && season.equals("Rabi"))
                return "Best condition for Wheat.\nCool climate required.\nUse Phosphorus fertilizer.";
            else if (soil.equals("Sandy Soil"))
                return "Moderate growth.\nFrequent irrigation needed.";
            else
                return "Improve soil fertility before sowing.";
        }
        if (crop.equals("Maize")) {
            if (soil.equals("Red Soil") && season.equals("Summer"))
                return "Good condition for Maize.\nEnsure drainage.\nMaintain spacing.";
            else if (soil.equals("Sandy Soil"))
                return "Requires regular watering.\nAdd nitrogen fertilizer.";
            else
                return "Suitable for most soils.\nAvoid water stagnation.";
        }
        return "General farming guidance:\nMaintain soil health and irrigation.";
    }

    private void showDialog(String action) {
        new AlertDialog.Builder(this)
                .setTitle("Confirmation")
                .setMessage("Are you sure you want to " + action + "?")
                .setPositiveButton("Yes", (dialog, which) -> performAction(action))
                .setNegativeButton("No", null)
                .show();
    }

    private void performAction(String action) {
        if (action.equals("call")) {
            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:" + phone));
            startActivity(intent);
        } else if (action.equals("sms")) {
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setData(Uri.parse("sms:" + phone));
            intent.putExtra("sms_body", "Need agricultural guidance.");
            startActivity(intent);
        } else if (action.equals("email")) {
            Intent intent = new Intent(Intent.ACTION_SEND);
            intent.setType("message/rfc822");
            intent.putExtra(Intent.EXTRA_EMAIL, new String[]{email});
            intent.putExtra(Intent.EXTRA_SUBJECT, "Farmer Help Request");
            intent.putExtra(Intent.EXTRA_TEXT, "Please provide guidance.");
            startActivity(intent);
        }
    }
}