package com.zubaku.viewmodel;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.ViewModelProvider;
import com.zubaku.viewmodel.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {
  /*
   * ViewModel is used for data to survive UI changes (like screen rotations)
   * */
  //  int counter = 0;
  MyViewModel viewModel;
  ActivityMainBinding mainBinding;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_main);

    mainBinding = DataBindingUtil.setContentView(this, R.layout.activity_main);
    //    mainBinding.button.setOnClickListener(
    //        v -> {
    //          counter++;
    //          mainBinding.textView2.setText(String.valueOf(counter));
    //        });

    // If it exists -> returns the existing one
    viewModel = new ViewModelProvider(this).get(MyViewModel.class);

    mainBinding.button.setOnClickListener(
        v -> {
          viewModel.increaseCounter();
          mainBinding.textView2.setText(String.valueOf(viewModel.getCounter()));
        });

    mainBinding.textView2.setText(String.valueOf(viewModel.getCounter()));
  }
}
