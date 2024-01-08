package com.zubaku.contactsmanagerapp;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.zubaku.contactsmanagerapp.model.Contact;
import com.zubaku.contactsmanagerapp.model.ContactDAO;

@Database(
    entities = {Contact.class},
    version = 1)
public abstract class ContactDatabase extends RoomDatabase {
  public abstract ContactDAO getContactDAO();

  // Singleton pattern
  private static ContactDatabase databaseInstance;

  public static synchronized ContactDatabase getInstance(Context context) {
    if (databaseInstance == null) {
      databaseInstance =
          Room.databaseBuilder(
                  context.getApplicationContext(), ContactDatabase.class, "contact_database")
              .fallbackToDestructiveMigration()
              .build();
    }
    return databaseInstance;
  }
}
