package com.zubaku.unitconverter;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
  EditText editText;
  Button button;
  TextView textView;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_main);

    editText = findViewById(R.id.editText);
    button = findViewById(R.id.button);
    textView = findViewById(R.id.textView);

    button.setOnClickListener(
        v -> {
          String kilos = editText.getText().toString();
          double pounds = convert(Double.parseDouble(kilos));
          textView.setText(String.valueOf(pounds));
        });
  }

  private double convert(double kilos) {
    return kilos * 2.20462;
  }
}
