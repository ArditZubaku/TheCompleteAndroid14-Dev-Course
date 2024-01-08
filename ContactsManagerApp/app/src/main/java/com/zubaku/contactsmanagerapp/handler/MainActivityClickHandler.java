package com.zubaku.contactsmanagerapp.handler;

import android.content.Context;
import android.content.Intent;
import android.view.View;

import com.zubaku.contactsmanagerapp.activities.AddNewContactActivity;

public class MainActivityClickHandler {
  Context context;

  public MainActivityClickHandler(Context context) {
    this.context = context;
  }

  public void onFABClicked(View view) {
    Intent intent = new Intent(view.getContext(), AddNewContactActivity.class);
    context.startActivity(intent);
  }
}
