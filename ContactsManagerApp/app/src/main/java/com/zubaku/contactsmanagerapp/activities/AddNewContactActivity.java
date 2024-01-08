package com.zubaku.contactsmanagerapp.activities;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.ViewModelProvider;
import com.zubaku.contactsmanagerapp.R;
import com.zubaku.contactsmanagerapp.databinding.ActivityAddNewContactBinding;
import com.zubaku.contactsmanagerapp.handlers.AddNewContactClickHandler;
import com.zubaku.contactsmanagerapp.model.Contact;
import com.zubaku.contactsmanagerapp.viewmodel.ViewModel;

public class AddNewContactActivity extends AppCompatActivity {

  private Contact contact;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_add_new_contact);
    contact = new Contact();
    ActivityAddNewContactBinding addNewContactBinding =
        DataBindingUtil.setContentView(this, R.layout.activity_add_new_contact);

    ViewModel viewModel = new ViewModelProvider(this).get(ViewModel.class);

    AddNewContactClickHandler clickHandler = new AddNewContactClickHandler(this, contact, viewModel );

    addNewContactBinding.setContact(contact);
    addNewContactBinding.setClickHandler(clickHandler);
  }
}
