package com.zubaku.volumeofarea.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.zubaku.volumeofarea.R;
import com.zubaku.volumeofarea.models.Shape;

import java.util.ArrayList;
import java.util.Objects;

// Class responsible for creating the view for each item and binding the data to it
public class CustomAdapter extends ArrayAdapter<Shape> {
  Context context;

  public CustomAdapter(ArrayList<Shape> shapeArrayList, Context context) {
    super(context, R.layout.grid_item_layout, shapeArrayList);
    this.context = context;
  }

  // View holder -> used to cache references to the views within an item layout
  private static class ViewHolder {
    ImageView shapeImage;
    TextView shapeName;
  }

  // Method used to create and return a view for a specific item in GridView
  // The framework calls it whenever a new item needs to be displayed on the screen
  @NonNull
  @Override
  public View getView(
      int position,
      @Nullable View convertView /* a recycled view that went off screen and can be reused*/,
      @NonNull ViewGroup parent) {
    // 1. Get the shape object for the current position:
    Shape shape = getItem(position);

    // 2. Inflate the layout
    ViewHolder viewHolder;
    if (convertView == null) {
      // => No view went off-screen => Create a new view
      viewHolder = new ViewHolder();
      // Creates view objects from XML files
      LayoutInflater inflater = LayoutInflater.from(getContext());
      convertView = inflater.inflate(R.layout.grid_item_layout, parent, false);

      // Finding the views
      viewHolder.shapeName = convertView.findViewById(R.id.textView);
      viewHolder.shapeImage = convertView.findViewById(R.id.imageView);
      // Attaches custom data object to the view
      convertView.setTag(viewHolder);
    } else {
      // => A view went off-screen => Reuse it
      viewHolder = (ViewHolder) convertView.getTag();
    }

    // 3. Get/set the data from the model class
    viewHolder.shapeName.setText(Objects.requireNonNull(shape).getShapeName());
    viewHolder.shapeImage.setImageResource(shape.getShapeImageID());

    return convertView;
  }
}
