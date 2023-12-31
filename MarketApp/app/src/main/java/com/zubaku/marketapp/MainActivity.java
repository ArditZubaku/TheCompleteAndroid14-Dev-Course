package com.zubaku.marketapp;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.zubaku.marketapp.adapters.CustomAdapter;
import com.zubaku.marketapp.models.Item;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
  // 1. AdapterView -> RecyclerView
  RecyclerView recyclerView;

  // 2. DataSource -> ArrayList<Item>
  List<Item> itemList;

  // 3. Adapter -> CustomAdapter
  CustomAdapter adapter;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_main);
    recyclerView = findViewById(R.id.recyclerView);
    itemList = new ArrayList<>();
    Item item1 = new Item(R.drawable.beverage, "Beverage", "Juice, tea, coffee and soda.");
    Item item2 = new Item(R.drawable.fruit, "Fruits", "Fresh fruits from the garden.");
    Item item3 = new Item(R.drawable.bread, "Bakery", "Bread, wheat and beans.");
    Item item4 = new Item(R.drawable.milk, "Milk", "Milk, shakes and yogurt.");
    Item item5 = new Item(R.drawable.vegitables, "Vegetables", "Delicious vegetables");
    Item item6 = new Item(R.drawable.popcorn, "Snacks", "Popcorn, donut and drinks");

    itemList.add(item1);
    itemList.add(item2);
    itemList.add(item3);
    itemList.add(item4);
    itemList.add(item5);
    itemList.add(item6);

    LinearLayoutManager layoutManager = new LinearLayoutManager(this);
    recyclerView.setLayoutManager(layoutManager);

    adapter = new CustomAdapter(itemList);
    recyclerView.setAdapter(adapter);
  }
}
