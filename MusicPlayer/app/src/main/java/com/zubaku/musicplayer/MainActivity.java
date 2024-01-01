package com.zubaku.musicplayer;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
  TextView textView;
  Button startButton, stopButton;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_main);

    textView = findViewById(R.id.textView);
    startButton = findViewById(R.id.startButton);
    stopButton = findViewById(R.id.stopButton);

    startButton.setOnClickListener(
        v -> {
          Intent serviceIntent = new Intent(getApplicationContext(), CustomService.class);
          startService(serviceIntent);
        });

    stopButton.setOnClickListener(
        v -> {
          Intent serviceIntent = new Intent(getApplicationContext(), CustomService.class);
          stopService(serviceIntent);
        });
  }
}
