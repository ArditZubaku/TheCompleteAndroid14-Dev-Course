package com.zubaku.viewpagerapp;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class MainActivity extends AppCompatActivity {

  ViewPager2 viewPager2;
  ViewPagerAdapter adapter;
  TabLayout tabLayout;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_main);

    tabLayout = findViewById(R.id.tabLayout);

    adapter = new ViewPagerAdapter(getSupportFragmentManager(), getLifecycle());
    adapter.addFragment(new Fragment1());
    adapter.addFragment(new Fragment2());
    adapter.addFragment(new Fragment3());

    viewPager2 = findViewById(R.id.viewPager2);
    viewPager2.setOrientation(ViewPager2.ORIENTATION_HORIZONTAL);

    // Connecting the adapter with ViewPager
    viewPager2.setAdapter(adapter);

    // Connecting TabLayout with ViewPager
    new TabLayoutMediator(
            tabLayout,
            viewPager2,
            (tab, position) -> tab.setText("Fragment".concat(String.valueOf(position + 1))))
        .attach();
  }
}
