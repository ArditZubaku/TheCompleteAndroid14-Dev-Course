package com.zubaku.volumeofarea.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.zubaku.volumeofarea.R;

public class Cube extends AppCompatActivity {
  EditText cubeEditText;
  TextView cubeVolumeTitle, cubeVolumeResult;
  Button buttonCalculate;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_cube);
    cubeEditText = findViewById(R.id.cylinderEditText);
    cubeVolumeTitle = findViewById(R.id.cylinderVolumeTitle);
    cubeVolumeResult = findViewById(R.id.cylinderVolumeResult);
    buttonCalculate = findViewById(R.id.buttonCalculate);

    buttonCalculate.setOnClickListener(
        v -> {
          String edge = cubeEditText.getText().toString();
          int result = (int) Math.pow(Integer.parseInt(edge), 3);
          cubeVolumeResult.setText(String.format("%s%s", result, getString(R.string.cubePower)));
        });
  }
}
