package com.zubaku.broadcastapp;

import android.content.IntentFilter;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_main);

    // API >25 -> Register dynamically the broadcast receiver
    IntentFilter intentFilter = new IntentFilter("android.intent.action.AIRPLANE_MODE");
    AirplaneModeReceiver receiver = new AirplaneModeReceiver();
    registerReceiver(receiver, intentFilter);
  }
}
