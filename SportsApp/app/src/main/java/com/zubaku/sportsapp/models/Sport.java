package com.zubaku.sportsapp.models;

public class Sport {
  private String sport;
  private int image;

  public Sport(String sport, int image) {
    this.sport = sport;
    this.image = image;
  }

  public String getSport() {
    return sport;
  }

  public void setSport(String sport) {
    this.sport = sport;
  }

  public int getImage() {
    return image;
  }

  public void setImage(int image) {
    this.image = image;
  }
}
