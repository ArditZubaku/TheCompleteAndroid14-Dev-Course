package com.zubaku.contactsmanagerapp.repository;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.LiveData;
import com.zubaku.contactsmanagerapp.ContactDatabase;
import com.zubaku.contactsmanagerapp.model.Contact;
import com.zubaku.contactsmanagerapp.model.ContactDAO;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Repository {
  // The available data sources: ROOM Database (but there might be others too, like APIs, etc.)
  private final ContactDAO contactDAO;
  // Used for background database operations to run them sequentially and avoid race conditions
  ExecutorService executorService;
  // Used for updating the UI
  Handler handler;

  public Repository(Application application) {
    ContactDatabase contactDatabase = ContactDatabase.getInstance(application);
    this.contactDAO = contactDatabase.getContactDAO();
    executorService = Executors.newSingleThreadExecutor();
    handler = new Handler(Looper.getMainLooper());
  }

  // Methods in the DAO executed from Repository:

  public void addContact(Contact contact) {
    // Runnable -> Executing tasks on separate thread
    executorService.execute(
        () ->
            // Executes this code asynchronously on separate thread
            contactDAO.insert(contact));
  }

  public void deleteContact(Contact contact) {
    executorService.execute(() -> contactDAO.delete(contact));
  }

  public LiveData<List<Contact>> getAllContacts() {
    return contactDAO.getAllContacts();
  }
}
