package com.example.areaperimetercalculatorwithintents;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity
{
    Spinner sp_j_main_shapes;
    ArrayAdapter<String> spinnerAdapter;
    Button btn_j_main_goToCalculator;

    Intent squareActivity;
    Intent rectActivity;
    Intent circleActivity;
    Intent triActivity;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        sp_j_main_shapes = findViewById(R.id.sp_v_main_shapes);
        btn_j_main_goToCalculator = findViewById(R.id.btn_v_main_goToCalculator);

        String[] shapes = new String[]{"Square", "Rectangle", "Circle", "Triangle"};

        spinnerAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, shapes);

        sp_j_main_shapes.setAdapter(spinnerAdapter);

        squareActivity = new Intent(MainActivity.this, SquareActivity.class);
        rectActivity = new Intent(MainActivity.this, RectangleActivity.class);
        circleActivity = new Intent(MainActivity.this, CircleActivity.class);
        triActivity = new Intent(MainActivity.this, TriangleActivity.class);

        setupSpinnerChangeListener();
    }

    public void setupSpinnerChangeListener()
    {
        sp_j_main_shapes.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id)
            {
                if(position == 0)
                {
                    buttonClickListenerGoToCalculator(squareActivity);
                }
                else if(position == 1)
                {
                    buttonClickListenerGoToCalculator(rectActivity);
                }
                else if(position == 2)
                {
                    buttonClickListenerGoToCalculator(circleActivity);
                }
                else if(position == 3)
                {
                    buttonClickListenerGoToCalculator(triActivity);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });
    }

    public void buttonClickListenerGoToCalculator(Intent activity)
    {

        btn_j_main_goToCalculator.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view)
            {
                startActivity(activity);
            }
        });
    }


}