package com.zubaku.contactsmanagerapp;

import androidx.room.Database;
import androidx.room.RoomDatabase;

import com.zubaku.contactsmanagerapp.model.Contact;
import com.zubaku.contactsmanagerapp.model.ContactDAO;

@Database(
    entities = {Contact.class},
    version = 1)
public abstract class ContactDatabase extends RoomDatabase {
    public abstract ContactDAO getContactDAO();
}
