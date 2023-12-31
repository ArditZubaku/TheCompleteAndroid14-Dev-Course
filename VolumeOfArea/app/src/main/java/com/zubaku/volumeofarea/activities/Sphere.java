package com.zubaku.volumeofarea.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import com.zubaku.volumeofarea.R;

public class Sphere extends AppCompatActivity {
  EditText sphereEditText;
  TextView sphereVolumeTitle, sphereVolumeResult;
  Button buttonCalculate;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_sphere);
    sphereEditText = findViewById(R.id.cylinderEditText);
    sphereVolumeTitle = findViewById(R.id.sphereVolumeTitle);
    sphereVolumeResult = findViewById(R.id.cylinderVolumeResult);
    buttonCalculate = findViewById(R.id.buttonCalculate);

    buttonCalculate.setOnClickListener(
        v -> {
          String radius = sphereEditText.getText().toString();
          int result = (int) ((double) (4 / 3) * Math.PI * Math.pow(Double.parseDouble(radius), 3));
          sphereVolumeResult.setText(String.format("%s%s", result, getString(R.string.cubePower)));
        });
  }
}
