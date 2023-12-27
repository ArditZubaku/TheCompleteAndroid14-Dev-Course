package com.zubaku.frenchteacherapp;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

  private boolean isPlaying = false;

  // Map to associate button IDs with sound resource IDs
  private final Map<Integer, Integer> buttonSoundMap = new HashMap<>();

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_main);

    Button buttonBlack = findViewById(R.id.buttonBlack);
    Button buttonGreen = findViewById(R.id.buttonGreen);
    Button buttonYellow = findViewById(R.id.buttonYellow);
    Button buttonRed = findViewById(R.id.buttonRed);
    Button buttonPurple = findViewById(R.id.buttonPurple);

    buttonSoundMap.put(R.id.buttonRed, R.raw.first);
    buttonSoundMap.put(R.id.buttonYellow, R.raw.second);
    buttonSoundMap.put(R.id.buttonBlack, R.raw.third);
    buttonSoundMap.put(R.id.buttonGreen, R.raw.fourth);
    buttonSoundMap.put(R.id.buttonPurple, R.raw.fifth);

    List<Button> buttonArray =
        Arrays.asList(buttonBlack, buttonGreen, buttonYellow, buttonRed, buttonPurple);
    buttonArray.forEach(button -> button.setOnClickListener(this));
  }

  @Override
  public void onClick(View v) {
    if (!this.isPlaying) {
      int clickedButtonID = v.getId();
      Integer soundResourceID = buttonSoundMap.get(clickedButtonID);

      if (soundResourceID != null) {
        playSounds(soundResourceID);
      }
    } else {
      showToast();
    }
  }

  private void playSounds(int resourceID) {
    this.isPlaying = true;
    MediaPlayer mediaPlayer = MediaPlayer.create(this, resourceID);
    mediaPlayer.setOnCompletionListener(mp -> this.isPlaying = false);
    mediaPlayer.start();
  }

  private void showToast() {
    Toast.makeText(
            this, "Please wait until the current sound finishes playing.", Toast.LENGTH_SHORT)
        .show();
  }
}
