package com.zubaku.databindingapp.handlers;

import android.content.Context;
import android.view.View;
import android.widget.Toast;

public class ClickHandler {
  Context context;

  public ClickHandler(Context context) {
    this.context = context;
  }

  public void onFirstButtonClicked(View view) {
    Toast.makeText(context, "First button clicked", Toast.LENGTH_SHORT).show();
  }
}
