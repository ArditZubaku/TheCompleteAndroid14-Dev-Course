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
    // If it exists -> returns the existing one
    viewModel = new ViewModelProvider(this).get(MyViewModel.class);

    // Will use data binding instead of setting it here
    //    mainBinding.button.setOnClickListener(v -> viewModel.increaseCounter());

    // Linking MainBinding with the ViewModel
    mainBinding.setViewModel(viewModel);

    // Observing the LiveData
    viewModel
        .getCounter()
        // It knows when to stop observing data (when an activity dies e.x)
        // to ensure there are no memory leaks
        .observe(this, counter -> mainBinding.textView2.setText(String.valueOf(counter)));
  }
}
