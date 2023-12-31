package com.zubaku.volumeofarea.models;

import android.widget.ImageView;

// Model class -> represents data structure/individual data items
// that the adapter is going to display
public class Shape {
  int shapeImageID;
  String shapeName;

  public Shape(int shapeImageID, String shapeName) {
    this.shapeImageID = shapeImageID;
    this.shapeName = shapeName;
  }

  public int getShapeImageID() {
    return shapeImageID;
  }

  public void setShapeImageID(int shapeImageID) {
    this.shapeImageID = shapeImageID;
  }

  public String getShapeName() {
    return shapeName;
  }

  public void setShapeName(String shapeName) {
    this.shapeName = shapeName;
  }
}
