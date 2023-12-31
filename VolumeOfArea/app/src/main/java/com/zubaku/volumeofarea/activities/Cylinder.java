package com.zubaku.volumeofarea.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.zubaku.volumeofarea.R;

public class Cylinder extends AppCompatActivity {
  EditText cylinderEditText, cylinderEditText2;
  TextView cylinderVolumeTitle, cylinderVolumeResult;
  Button buttonCalculate;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_cylinder);
    cylinderEditText = findViewById(R.id.cylinderEditText);
    cylinderEditText2 = findViewById(R.id.cylinderEditText2);
    cylinderVolumeTitle = findViewById(R.id.cylinderVolumeTitle);
    cylinderVolumeResult = findViewById(R.id.cylinderVolumeResult);
    buttonCalculate = findViewById(R.id.buttonCalculate);

    buttonCalculate.setOnClickListener(
        v -> {
          String radius = cylinderEditText.getText().toString();
          String height = cylinderEditText2.getText().toString();
          int result =
              (int)
                  (Math.PI * Math.pow(Double.parseDouble(radius), 2) * Double.parseDouble(height));
          cylinderVolumeResult.setText(
              String.format("%s%s", result, getString(R.string.cubePower)));
        });
  }
}
