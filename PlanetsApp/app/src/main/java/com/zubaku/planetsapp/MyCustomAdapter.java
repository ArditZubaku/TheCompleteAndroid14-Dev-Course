package com.zubaku.planetsapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.Objects;

public class MyCustomAdapter extends ArrayAdapter<Planet> {
  Context context;

  public MyCustomAdapter(ArrayList<Planet> planets, Context context) {
    super(context, R.layout.item_list_layout, planets);
    // Custom Layout => Custom adapter
    // Custom Objects (Models) => Extend ArrayAdapter<Model>
    this.context = context;
  }

  // View holder class => used to cache references to the views within an item,
  // so that they don't need to be repeatedly looked up during scrolling
  private static class MyViewHolder {
    TextView planetName, moonCount;
    ImageView planetImage;
  }

  // Override getView() => used to create and return a view for a specific item in the list.
  @NonNull
  @Override
  public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
    // Get the planet object for the current position
    Planet planet = getItem(position);

    // Inflate the layout (reuse or inflate a new one)
    MyViewHolder viewHolder;
    if (convertView == null) {
      viewHolder = new MyViewHolder();
      // Inflate XML layout files into corresponding views
      LayoutInflater inflater = LayoutInflater.from(getContext());
      convertView = inflater.inflate(R.layout.item_list_layout, parent, false);
      // Finding views:
      viewHolder.planetName = convertView.findViewById(R.id.planetName);
      viewHolder.planetImage = convertView.findViewById(R.id.imageView);
      viewHolder.moonCount = convertView.findViewById(R.id.moonCount);
      convertView.setTag(viewHolder);
    } else {
      // Reusing the recycled view
      viewHolder = (MyViewHolder) convertView.getTag();
    }
    // Getting the data from Planet model
    viewHolder.planetName.setText(Objects.requireNonNull(planet).getPlanetName());
    viewHolder.moonCount.setText(planet.getMoonCount());
    viewHolder.planetImage.setImageResource(planet.getPlanetImage());

    return convertView;
  }
}
