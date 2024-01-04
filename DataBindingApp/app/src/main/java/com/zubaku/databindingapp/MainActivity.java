package com.zubaku.databindingapp;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;
import com.zubaku.databindingapp.databinding.ActivityMainBinding;
import com.zubaku.databindingapp.handlers.ClickHandler;
import com.zubaku.databindingapp.models.Person;

public class MainActivity extends AppCompatActivity {
  private ActivityMainBinding activityMainBinding;
  private ClickHandler clickHandler;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_main);

    Person person = new Person("Test", "test.person@gmail.com");

    // Binding/Two-way binding
    activityMainBinding = DataBindingUtil.setContentView(this, R.layout.activity_main);
    activityMainBinding.setPerson(person);

    // Binding the handler for click events
    clickHandler = new ClickHandler(this);
    activityMainBinding.setClickHandler(clickHandler);
  }
}
