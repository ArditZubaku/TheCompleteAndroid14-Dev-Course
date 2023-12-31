package com.zubaku.volumeofarea;

import android.content.Context;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;

import java.util.ArrayList;

// Class responsible for creating the view for each item and binding the data to it
public class CustomAdapter extends ArrayAdapter<Shape> {
  private ArrayList<Shape> shapeArrayList;
  Context context;

  public CustomAdapter(ArrayList<Shape> shapeArrayList, Context context) {
    super(context, R.layout.grid_item_layout, shapeArrayList);
    this.shapeArrayList = shapeArrayList;
    this.context = context;
  }

  // View holder -> used to cache references to the views within an item layout
  private static class ViewHolder {
    ImageView shapeImage;
    TextView shapeName;
  }



}
