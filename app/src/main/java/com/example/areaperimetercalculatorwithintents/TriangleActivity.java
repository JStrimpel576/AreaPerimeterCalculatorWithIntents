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

public class TriangleActivity extends AppCompatActivity {

    EditText et_j_tri_sideA;
    EditText et_j_tri_sideB;
    EditText et_j_tri_base;
    EditText et_j_tri_height;
    TextView tv_j_tri_areaPerimeter;

    Button btn_j_tri_backButton;
    Intent mainActivity;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_triangle);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        et_j_tri_sideA = findViewById(R.id.et_v_tri_sideA);
        et_j_tri_sideB = findViewById(R.id.et_v_tri_sideB);
        et_j_tri_base = findViewById(R.id.et_v_tri_base);
        et_j_tri_height = findViewById(R.id.et_v_tri_height);
        tv_j_tri_areaPerimeter = findViewById(R.id.tv_v_tri_areaPerimeter);

        btn_j_tri_backButton = findViewById(R.id.btn_v_tri_backButton);
        mainActivity = new Intent(TriangleActivity.this, MainActivity.class);

        textChangeListenerTri();
        backButtonClickListener();
    }

    public void textChangeListenerTri()
    {
        et_j_tri_sideA.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable editable)
            {

            }

            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2)
            {
                setAreaPerimeterTri(et_j_tri_sideA.getText().toString(), et_j_tri_sideB.getText().toString(), et_j_tri_base.getText().toString(), et_j_tri_height.getText().toString());
            }
        });

        et_j_tri_sideB.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable editable) {

            }

            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2)
            {
                setAreaPerimeterTri(et_j_tri_sideA.getText().toString(), et_j_tri_sideB.getText().toString(), et_j_tri_base.getText().toString(), et_j_tri_height.getText().toString());
            }
        });

        et_j_tri_base.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable editable) {

            }

            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2)
            {
                setAreaPerimeterTri(et_j_tri_sideA.getText().toString(), et_j_tri_sideB.getText().toString(), et_j_tri_base.getText().toString(), et_j_tri_height.getText().toString());
            }
        });

        et_j_tri_height.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable editable) {

            }

            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2)
            {
                setAreaPerimeterTri(et_j_tri_sideA.getText().toString(), et_j_tri_sideB.getText().toString(), et_j_tri_base.getText().toString(), et_j_tri_height.getText().toString());
            }
        });
    }

    public void setAreaPerimeterTri(String sideAS, String sideBS, String baseS, String heightS)
    {
        if(sideAS.isEmpty() || sideBS.isEmpty() || baseS.isEmpty() || heightS.isEmpty())
        {
            return;
        }

        double sideA = Double.parseDouble(sideAS);
        double sideB = Double.parseDouble(sideBS);
        double base = Double.parseDouble(baseS);
        double height = Double.parseDouble(heightS);

        double area = 0.5 * base * height;
        double perimeter = sideA + sideB + base;

        tv_j_tri_areaPerimeter.setText("Area = " + area + "\nPerimeter = " + perimeter);
    }

    public void backButtonClickListener()
    {
        btn_j_tri_backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view)
            {
                startActivity(mainActivity);
            }
        });
    }
}