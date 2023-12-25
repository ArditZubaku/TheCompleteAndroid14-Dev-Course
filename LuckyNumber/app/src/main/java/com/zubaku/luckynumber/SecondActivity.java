package com.zubaku.luckynumber;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import java.util.Random;

public class SecondActivity extends AppCompatActivity {

  TextView welcomeText;
  TextView luckyNumberText;
  Button shareButton;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_second);

    welcomeText = findViewById(R.id.welcomeText);
    luckyNumberText = findViewById(R.id.luckyNumberText);
    shareButton = findViewById(R.id.shareButton);

    // Receiving the data from Main Activity
    Intent intent = getIntent();
    String test = intent.getDataString();
    String username = intent.getStringExtra("name");

    // Generating random numbers
    int randomNumber = generateRandomNumber();
    luckyNumberText.setText(String.valueOf(randomNumber));

    shareButton.setOnClickListener(
        v -> {
          shareData(username, randomNumber);
        });
  }

  private int generateRandomNumber() {
    return new Random().nextInt(1000);
  }

  private void shareData(String username, int number) {
    // Implicit intent
    Intent sendIntent = new Intent(Intent.ACTION_SEND);
    sendIntent.setType("text/plain");

    // Additional Info
    sendIntent.putExtra(Intent.EXTRA_SUBJECT, username + " got lucky today!");
    sendIntent.putExtra(Intent.EXTRA_TEXT, "His lucky number is: " + number);
    startActivity(Intent.createChooser(sendIntent, "Choose a platform"));
  }
}
