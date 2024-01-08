package com.zubaku.contactsmanagerapp.adapters;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.zubaku.contactsmanagerapp.R;
import com.zubaku.contactsmanagerapp.databinding.ContactListBinding;
import com.zubaku.contactsmanagerapp.model.Contact;
import java.util.ArrayList;

public class Adapter extends RecyclerView.Adapter<Adapter.ContactViewHolder> {
  private ArrayList<Contact> contacts;

  public Adapter(ArrayList<Contact> contacts) {
    this.contacts = contacts;
  }

  @NonNull
  @Override
  public ContactViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
    // Creating new ViewHolders for items in recyclerView
    ContactListBinding contactListBinding =
        DataBindingUtil.inflate(
            LayoutInflater.from(parent.getContext()), R.layout.contact_list, parent, false);
    return new ContactViewHolder(contactListBinding);
  }

  @Override
  public void onBindViewHolder(@NonNull ContactViewHolder holder, int position) {
    // Called by recyclerView to display/update an item at specified position
    Contact contact = contacts.get(position);
    holder.contactListBinding.setContact(contact);
  }

  @Override
  public int getItemCount() {
    return contacts != null ? contacts.size() : 0;
  }

  @SuppressLint("NotifyDataSetChanged")
  public void setContacts(ArrayList<Contact> contacts) {
    this.contacts = contacts;

    // Inform the associated RecyclerView that the underlying data has changed
    // and any View reflecting the data set should refresh itself
    notifyDataSetChanged();
  }

  static class ContactViewHolder extends RecyclerView.ViewHolder {
    private ContactListBinding contactListBinding;

    public ContactViewHolder(ContactListBinding contactListBinding) {
      super( // getRoot() returns the outermost View in the layout file associated with the Binding
          contactListBinding.getRoot());
      this.contactListBinding = contactListBinding;
    }
  }
}
