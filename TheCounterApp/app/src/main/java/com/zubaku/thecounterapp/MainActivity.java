package com.zubaku.thecounterapp;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

  TextView welcomeText, counterText;
  Button button;

  int counter = 0;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_main);

    welcomeText = findViewById(R.id.welcomeText);
    counterText = findViewById(R.id.counterText);
    button = findViewById(R.id.button);

    button.setOnClickListener(
        v -> counterText.setText(String.valueOf(increaseCounter())));
  }

  int increaseCounter() {
    return ++counter;
  }
}
