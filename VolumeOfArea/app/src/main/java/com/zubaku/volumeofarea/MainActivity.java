package com.zubaku.volumeofarea;

import android.content.Intent;
import android.os.Bundle;
import android.widget.GridView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
  // 1. AdapterView => GridView
  GridView gridView;

  // 2. Data source => ArrayList<Shape>
  ArrayList<Shape> shapeArrayList;

  // 3. Adapter -> CustomAdapter
  CustomAdapter adapter;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_main);
    gridView = findViewById(R.id.gridView);
    shapeArrayList = new ArrayList<>();
    shapeArrayList.add(new Shape(R.drawable.cube, "Cube"));
    shapeArrayList.add(new Shape(R.drawable.cylinder, "Cylinder"));
    shapeArrayList.add(new Shape(R.drawable.prism, "Prism"));
    shapeArrayList.add(new Shape(R.drawable.sphere, "Sphere"));

    adapter = new CustomAdapter(shapeArrayList, getApplicationContext());
    gridView.setAdapter(adapter);
    gridView.setNumColumns(2);
    gridView.setOnItemClickListener(
        (parent, view, position, id) -> {
          Intent intent = new Intent(this, Sphere.class);
          startActivity(intent);
        });
  }
}
