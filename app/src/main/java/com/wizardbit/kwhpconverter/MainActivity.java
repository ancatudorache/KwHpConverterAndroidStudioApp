package com.wizardbit.kwhpconverter;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioButton;

import com.google.android.material.snackbar.Snackbar;

public class MainActivity extends AppCompatActivity {

    RadioButton kwRadioButton;
    RadioButton hpRadioButton;
    EditText valueEditText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        kwRadioButton = findViewById(R.id.kwRadioButton);
        hpRadioButton = findViewById(R.id.hpRadioButton);
        valueEditText=findViewById(R.id.valueEditText);
    }

    public void convertButtonClick(View view) {
        boolean kwChecked = kwRadioButton.isChecked();

        double value = Double.parseDouble(valueEditText.getText().toString());
        String message;

        if(kwChecked){
            double result = kwToHp(value);
            message = value + "KW = " + result + "HP";
        } else {
            double result = hpToKw(value);
            message = value + "HP = " + result + "KW";
        }


        final Snackbar mySnackbar = Snackbar.make(findViewById(android.R.id.content), message, Snackbar.LENGTH_INDEFINITE);
        mySnackbar.setAction("OK", view1 -> mySnackbar.dismiss());
        mySnackbar.show();
    }

    private double kwToHp(double kw) {
        return kw / 0.745699872;
    }

    private double hpToKw(double hp) {
        return hp * 0.745699872;
    }
}