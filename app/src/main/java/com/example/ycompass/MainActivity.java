package com.example.ycompass;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText prelim, midterm, prefinal, fin;
    Button btnCompute, btnClear;
    TextView txtAverage, txtResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        prelim = findViewById(R.id.Prelim);
        midterm = findViewById(R.id.Midterm);
        prefinal = findViewById(R.id.Prefinal);
        fin = findViewById(R.id.Final);

        btnCompute = findViewById(R.id.btnCompute);
        btnClear = findViewById(R.id.btnClear);

        txtAverage = findViewById(R.id.txtAverage);
        txtResult = findViewById(R.id.txtResult);

        btnCompute.setOnClickListener(v -> {

            double p = Double.parseDouble(prelim.getText().toString());
            double m = Double.parseDouble(midterm.getText().toString());
            double pf = Double.parseDouble(prefinal.getText().toString());
            double f = Double.parseDouble(fin.getText().toString());


            double average = (p*.20) +(m*.20) + (pf*.20) + (f*.40) ;


            txtAverage.setText(getString(R.string.average_text, average));


            String result = (average >= 60) ? "PASSED" : "FAILED";


            txtResult.setText(getString(R.string.result_text, result));
        });

        btnClear.setOnClickListener(v -> {

            prelim.setText("");
            midterm.setText("");
            prefinal.setText("");
            fin.setText("");


            txtAverage.setText(getString(R.string.average_clear));
            txtResult.setText(getString(R.string.result_clear));
        });
    }
}
