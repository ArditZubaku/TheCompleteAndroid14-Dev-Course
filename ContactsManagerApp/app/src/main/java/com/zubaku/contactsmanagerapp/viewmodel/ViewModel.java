package com.zubaku.contactsmanagerapp.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import com.zubaku.contactsmanagerapp.model.Contact;
import com.zubaku.contactsmanagerapp.repository.Repository;
import java.util.List;

public class ViewModel extends androidx.lifecycle.AndroidViewModel {
  /*
   * If you need to use context insider your ViewModel you should use AndroidViewModel (AVM)
   * because it contains the application context
   * AVM is a subclass of ViewModel
   * */

  private final Repository repository;

  public ViewModel(@NonNull Application application) {
    super(application);
    this.repository = new Repository(application);
  }

  public LiveData<List<Contact>> getAllContacts() {
    return repository.getAllContacts();
  }

  public void addContact(Contact contact) {
    repository.addContact(contact);
  }

  public void deleteContact(Contact contact) {
    repository.deleteContact(contact);
  }
}
