package com.zubaku.contactsmanagerapp.handlers;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.Toast;
import com.zubaku.contactsmanagerapp.activities.MainActivity;
import com.zubaku.contactsmanagerapp.model.Contact;

public class AddNewContactClickHandler {
  Contact contact;
  Context context;

  public AddNewContactClickHandler(Contact contact, Context context) {
    this.contact = contact;
    this.context = context;
  }

  public void addNewContact(View view) {
    if (contact.getName() == null || contact.getEmail() == null) {
      Toast.makeText(context, "Please fill in all the fields", Toast.LENGTH_SHORT).show();
    } else {
      // Current destination -> context
      // Next destination -> MainActivity
      Intent intent = new Intent(context, MainActivity.class);
      intent.putExtra("Name", contact.getName());
      intent.putExtra("Email", contact.getEmail());

      context.startActivity(intent);
    }
  }
}
