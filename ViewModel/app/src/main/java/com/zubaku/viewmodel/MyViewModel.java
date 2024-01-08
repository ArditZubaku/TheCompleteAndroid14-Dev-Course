package com.zubaku.viewmodel;

import android.view.View;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class MyViewModel extends ViewModel {
  // This class will contain the data you want to share between different UI components

  // Holds data and observes data changes
  private final MutableLiveData<Integer> counter = new MutableLiveData<>();

  public void increaseCounter(View view) {
    int currentValue = counter.getValue() != null ? counter.getValue() : 0;
    counter.setValue(currentValue + 1);
  }

  public LiveData<Integer> getCounter() {
    return counter;
  }
}
