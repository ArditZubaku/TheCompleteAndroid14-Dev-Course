package com.zubaku.fragments;

import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

public class MainActivity extends AppCompatActivity {

  Button displayFirstFragmentButton, displaySecondFragmentButton;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_main);

    displayFirstFragmentButton = findViewById(R.id.displayFirstFragmentButton);
    displaySecondFragmentButton = findViewById(R.id.displaySecondFragmentButton);

    displayFirstFragmentButton.setOnClickListener(v -> loadFragment(new FirstFragment()));
    displaySecondFragmentButton.setOnClickListener(v -> loadFragment(new SecondFragment()));
  }

  public void loadFragment(Fragment fragment) {
    FragmentManager fragmentManager = getSupportFragmentManager();
    FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
    fragmentTransaction.replace(R.id.frameLayout, fragment);
    fragmentTransaction.commit();
  }
}
