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

public class RectangleActivity extends AppCompatActivity {
    EditText et_j_rect_length;
    EditText et_j_rect_width;
    TextView tv_j_rect_areaPerimeter;
    Button btn_j_rect_backButton;
    Intent mainActivity;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_rectangle);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        et_j_rect_length = findViewById(R.id.et_v_rect_length);
        et_j_rect_width = findViewById(R.id.et_v_rect_width);
        tv_j_rect_areaPerimeter = findViewById(R.id.tv_v_rect_areaPerimeter);

        btn_j_rect_backButton = findViewById(R.id.btn_v_rect_backButton);
        mainActivity = new Intent(RectangleActivity.this, MainActivity.class);

        textChangeListenerRect();
        backButtonClickListener();
    }

    public void textChangeListenerRect()
    {
        et_j_rect_length.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable editable) {

            }

            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2)
            {
                setAreaPerimeterRect(et_j_rect_length.getText().toString(), et_j_rect_width.getText().toString());
            }
        });

        et_j_rect_width.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable editable) {

            }

            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2)
            {
                setAreaPerimeterRect(et_j_rect_length.getText().toString(), et_j_rect_width.getText().toString());
            }
        });
    }

    public void setAreaPerimeterRect(String lengthS, String widthS)
    {
        if(lengthS.isEmpty() || widthS.isEmpty())
        {
            return;
        }

        double length = Double.parseDouble(lengthS);
        double width  = Double.parseDouble(widthS);

        double area = length * width;

        double perimeter = length + length + width + width;

        tv_j_rect_areaPerimeter.setText("Area = " + area + "\nPerimeter = " + perimeter);
    }

    public void backButtonClickListener()
    {
        btn_j_rect_backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view)
            {
                startActivity(mainActivity);
            }
        });
    }
}