package com.zubaku.quadraticequationsolver;

import android.view.View;
import androidx.databinding.BaseObservable;
import androidx.databinding.Bindable;
import com.zubaku.quadraticequationsolver.databinding.ActivityMainBinding;

// Data Source class
// Extend BaseObservable class to provide the notifyPropertyChanged method which allows to notify
// the data binding library when a property changes
public class Equation extends BaseObservable {
  String a, b, c;

  ActivityMainBinding binding;

  public Equation(ActivityMainBinding binding) {
    this.binding = binding;
  }

  public Equation() {}

  // TODO: Why is the annotation being put on the method not on the property?
  @Bindable
  public String getA() {
    return a;
  }

  public void setA(String a) {
    this.a = a;
  }

  @Bindable
  public String getB() {
    return b;
  }

  public void setB(String b) {
    this.b = b;
  }

  @Bindable
  public String getC() {
    return c;
  }

  public void setC(String c) {
    this.c = c;
  }

  // View parameter -> in order to link it with the data binding library
  public void solveEquation(View view) {
    int a = Integer.parseInt(getA());
    int b = Integer.parseInt(getB());
    int c = Integer.parseInt(getC());

    // Calculating the discriminant
    double discriminant = Math.pow(b, 2) - 4 * a * c;

    // Finding the solutions (roots)
    double x1, x2;

    if (discriminant > 0) {
      // => Two real and distinct roots
      x1 = (-b + Math.sqrt(discriminant)) / (2 * a);
      x2 = (-b - Math.sqrt(discriminant)) / (2 * a);

      // Display the results in the textview
      binding.textView.setText(String.format("X1=%s, X2=%s", x1, x2));
    } else if (discriminant < 0) {
      binding.textView.setText(R.string.no_real_roots_complex_roots);
    } else {
      // One real solution (double root)
      x1 = (double) -b / (2 * a);
      binding.textView.setText(String.format("X1=X2=%s", x1));
    }
  }
}
