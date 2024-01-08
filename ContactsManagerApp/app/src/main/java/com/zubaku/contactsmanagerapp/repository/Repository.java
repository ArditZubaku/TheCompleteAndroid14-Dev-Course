package com.zubaku.contactsmanagerapp.repository;

import com.zubaku.contactsmanagerapp.model.Contact;
import com.zubaku.contactsmanagerapp.model.ContactDAO;
import java.util.List;

public class Repository {
  // The available data sources: ROOM Database (but there might be others too, like APIs, etc.)
  private final ContactDAO contactDAO;

  public Repository(ContactDAO contactDAO) {
    this.contactDAO = contactDAO;
  }

  // Methods in the DAO executed from Repository
  public void addContact(Contact contact) {
    contactDAO.insert(contact);
  }

  public void deleteContact(Contact contact) {
    contactDAO.delete(contact);
  }

  public List<Contact> getAllContacts() {
    return contactDAO.getAllContacts();
  }
}
