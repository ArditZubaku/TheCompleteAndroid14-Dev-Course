package com.zubaku.viewmodel;

import androidx.lifecycle.ViewModel;

public class MyViewModel extends ViewModel {
  // This class will contain the data you want to share between different UI components
  int counter = 0;

  public void increaseCounter() {
    counter++;
  }

  public int getCounter() {
    return counter;
  }
}
