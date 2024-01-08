package com.zubaku.contactsmanagerapp.activities;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;
import com.zubaku.contactsmanagerapp.R;
import com.zubaku.contactsmanagerapp.databinding.ActivityAddNewContactBinding;
import com.zubaku.contactsmanagerapp.handlers.AddNewContactClickHandler;
import com.zubaku.contactsmanagerapp.model.Contact;

public class AddNewContactActivity extends AppCompatActivity {

  private Contact contact;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_add_new_contact);
    contact = new Contact();
    ActivityAddNewContactBinding addNewContactBinding =
        DataBindingUtil.setContentView(this, R.layout.activity_add_new_contact);

    AddNewContactClickHandler clickHandler = new AddNewContactClickHandler(contact, this);

    addNewContactBinding.setContact(contact);
    addNewContactBinding.setClickHandler(clickHandler);
  }
}
