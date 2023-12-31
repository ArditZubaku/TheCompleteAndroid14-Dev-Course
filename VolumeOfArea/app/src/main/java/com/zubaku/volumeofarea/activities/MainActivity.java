package com.zubaku.volumeofarea.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.GridView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.zubaku.volumeofarea.R;
import com.zubaku.volumeofarea.adapters.CustomAdapter;
import com.zubaku.volumeofarea.models.Shape;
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
          Shape selectedShape = shapeArrayList.get(position);
          Toast.makeText(this, selectedShape.getShapeName(), Toast.LENGTH_SHORT).show();
          startShapeActivity(selectedShape);
        });
  }

  private void startShapeActivity(Shape shape) {
    Class<?> activityClass;
    switch (shape.getShapeName()) {
      case "Cube" -> activityClass = Cube.class;
      case "Cylinder" -> activityClass = Cylinder.class;
      case "Prism" -> activityClass = Prism.class;
      case "Sphere" -> activityClass = Sphere.class;
      default -> {
        return;
      }
    }
    Intent intent = new Intent(this, activityClass);
    startActivity(intent);
  }
}
