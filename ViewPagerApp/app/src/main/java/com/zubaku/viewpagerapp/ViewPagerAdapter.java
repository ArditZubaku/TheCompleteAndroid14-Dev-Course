package com.zubaku.viewpagerapp;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import java.util.ArrayList;
import java.util.List;

public class ViewPagerAdapter extends FragmentStateAdapter {

  private final List<Fragment> fragmentsList = new ArrayList<>();

  public ViewPagerAdapter(@NonNull FragmentManager fragmentManager, @NonNull Lifecycle lifecycle) {
    super(fragmentManager, lifecycle);
  }

  @NonNull
  @Override
  public Fragment createFragment(int position) {
    // Responsible for creating and returning a fragment for a specific position with ViewPager2

    return fragmentsList.get(position);
  }

  @Override
  public int getItemCount() {
    return fragmentsList.size();
  }

  public void addFragment(Fragment fragment) {
    fragmentsList.add(fragment);
  }
}
