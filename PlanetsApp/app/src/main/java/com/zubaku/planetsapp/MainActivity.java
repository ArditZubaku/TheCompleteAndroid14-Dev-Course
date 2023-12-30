package com.zubaku.planetsapp;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.Objects;

public class MainActivity extends AppCompatActivity {

  ListView listView;
  ArrayList<Planet> planets;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_main);

    // AdapterView => ListView
    listView = findViewById(R.id.listView);

    // Data source => ArrayList<Planet>
    planets = new ArrayList<>();
    planets.add(new Planet("Earth", "1 Moon", R.drawable.earth));
    planets.add(new Planet("Saturn", "0 Moons", R.drawable.saturn));
    planets.add(new Planet("Mars", "0 Moons", R.drawable.mars));
    planets.add(new Planet("Jupiter", "2 Moons", R.drawable.jupiter));
    planets.add(new Planet("Mercury", "79 Moons", R.drawable.mercury));
    planets.add(new Planet("Neptune", "83 Moons", R.drawable.neptune));
    planets.add(new Planet("Pluto", "27 Moons", R.drawable.pluto));
    planets.add(new Planet("Uranus", "14 Moons", R.drawable.uranus));
    planets.add(new Planet("Venus", "55 Moons", R.drawable.venus));

    // Adapter => Custom Adapter
    MyCustomAdapter adapter = new MyCustomAdapter(planets, getApplicationContext());
    listView.setAdapter(adapter);

    // Handling click events
    listView.setOnItemClickListener(
        (parent, view, position, id) ->
            Toast.makeText(
                    MainActivity.this,
                    "Planet name: "
                        + Objects.requireNonNull(adapter.getItem(position)).getPlanetName(),
                    Toast.LENGTH_SHORT)
                .show());
  }
}
