package com.example.areaperimetercalculatorwithintents;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class CircleActivity extends AppCompatActivity
{
    EditText et_j_circle_radius;
    TextView tv_j_circle_areaPerimeter;

    Button btn_j_circle_backButton;
    Intent mainActivity;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_circle);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        et_j_circle_radius = findViewById(R.id.et_v_circle_radius);
        tv_j_circle_areaPerimeter = findViewById(R.id.tv_v_circle_areaPerimeter);

        btn_j_circle_backButton = findViewById(R.id.btn_v_circle_backButton);
        mainActivity = new Intent(CircleActivity.this, MainActivity.class);

        textChangeListenerCircle();
        backButtonOnClickListener();
    }

    public void textChangeListenerCircle()
    {
        et_j_circle_radius.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable editable) {

            }

            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2)
            {
                setAreaPerimeterCircle(et_j_circle_radius.getText().toString());
            }
        });
    }

    public void setAreaPerimeterCircle(String radiusS)
    {
        if(radiusS.isEmpty())
        {
            return;
        }

        double radius = Double.parseDouble(radiusS);
        double pi = Math.PI;

        double area = pi * Math.pow(radius, 2);
        double perimeter = 2 * pi * radius;

        tv_j_circle_areaPerimeter.setText("Area = " + area + "\nPerimeter = " + perimeter);
    }

    public void backButtonOnClickListener()
    {
        btn_j_circle_backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view)
            {
                startActivity(mainActivity);
            }
        });
    }
}