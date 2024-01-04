package com.zubaku.viewpagerapp;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

public class MainActivity extends AppCompatActivity {

  ViewPager2 viewPager2;
  ViewPagerAdapter adapter;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_main);

    adapter = new ViewPagerAdapter(getSupportFragmentManager(), getLifecycle());
    adapter.addFragment(new Fragment1());
    adapter.addFragment(new Fragment2());
    adapter.addFragment(new Fragment3());

    viewPager2 = findViewById(R.id.viewPager2);
    viewPager2.setOrientation(ViewPager2.ORIENTATION_HORIZONTAL);

    viewPager2.setAdapter(adapter);
  }
}
