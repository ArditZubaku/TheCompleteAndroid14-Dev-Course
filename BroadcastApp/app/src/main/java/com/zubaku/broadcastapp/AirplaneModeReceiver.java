package com.zubaku.broadcastapp;

import static android.content.Intent.ACTION_AIRPLANE_MODE_CHANGED;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

public class AirplaneModeReceiver extends BroadcastReceiver {

  @Override
  public void onReceive(Context context, Intent intent) {
    if (intent.getAction() != null) {
      if (intent.getAction().equals(ACTION_AIRPLANE_MODE_CHANGED)) {
        boolean isAirplaneModeON = intent.getBooleanExtra("state", false);
        String message = isAirplaneModeON ? "Airplane mode is ON" : "Airplane mode is OFF";
        Toast.makeText(context, message, Toast.LENGTH_SHORT).show();
      }
    }
  }
}
