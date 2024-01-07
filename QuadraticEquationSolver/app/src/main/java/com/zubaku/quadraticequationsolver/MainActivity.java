package com.zubaku.quadraticequationsolver;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;
import com.zubaku.quadraticequationsolver.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {
  ActivityMainBinding mainBinding;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_main);

    mainBinding = DataBindingUtil.setContentView(this, R.layout.activity_main);
    Equation equation = new Equation(mainBinding);
    mainBinding.setEquation(equation);
  }
}
