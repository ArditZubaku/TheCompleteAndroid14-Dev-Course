package com.zubaku.contactsmanagerapp.activities;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.zubaku.contactsmanagerapp.ContactDatabase;
import com.zubaku.contactsmanagerapp.R;
import com.zubaku.contactsmanagerapp.adapters.Adapter;
import com.zubaku.contactsmanagerapp.databinding.ActivityMainBinding;
import com.zubaku.contactsmanagerapp.handlers.MainActivityClickHandler;
import com.zubaku.contactsmanagerapp.model.Contact;
import com.zubaku.contactsmanagerapp.viewmodel.ViewModel;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
  // Data source
  private ContactDatabase contactDatabase;
  private ArrayList<Contact> contactArrayList = new ArrayList<>();

  // Adapter
  private Adapter adapter;

  // Binding
  private ActivityMainBinding mainBinding;
  private MainActivityClickHandler clickHandler;

  @SuppressLint("NotifyDataSetChanged")
  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_main);

    mainBinding = DataBindingUtil.setContentView(this, R.layout.activity_main);
    clickHandler = new MainActivityClickHandler(this);
    mainBinding.setClickHandler(clickHandler);

    // RecyclerView
    RecyclerView recyclerView = mainBinding.recyclerView;
    recyclerView.setLayoutManager(new LinearLayoutManager(this, RecyclerView.VERTICAL, false));
    recyclerView.setHasFixedSize(true);

    // Initialize database
    contactDatabase = ContactDatabase.getInstance(this);

    // ViewModel
    ViewModel viewModel = new ViewModelProvider(this).get(ViewModel.class);

    // Inserting a new contact (testing purposes)
    //    Contact contact = new Contact("John", "john@gmail.com");
    //    viewModel.addContact(contact);

    // Loading the data from the database
    viewModel
        .getAllContacts()
        .observe(
            this,
            contacts -> {
              contactArrayList.clear();

              for (Contact c : contacts) {
                Log.v("TAG", c.getName());
                contactArrayList.add(c);
              }

              // Tell the view that the dataset has changed so it updates the UI
              adapter.notifyDataSetChanged();
            });

    // Initialize adapter
    adapter = new Adapter(contactArrayList);

    // Linking adapter to RecyclerView
    recyclerView.setAdapter(adapter);

    // Swipe to delete
    new ItemTouchHelper(
            new ItemTouchHelper.SimpleCallback(0 /* no drag and drop*/, ItemTouchHelper.LEFT) {

              @Override
              public boolean onMove(
                  @NonNull RecyclerView recyclerView,
                  @NonNull RecyclerView.ViewHolder viewHolder,
                  @NonNull RecyclerView.ViewHolder target) {
                return false;
              }

              @Override
              public void onSwiped(@NonNull RecyclerView.ViewHolder viewHolder, int direction) {
                // If you swipe the item to the left
                Contact c = contactArrayList.get(viewHolder.getAdapterPosition());
                viewModel.deleteContact(c);
              }
            })
        .attachToRecyclerView(recyclerView);
  }
}
