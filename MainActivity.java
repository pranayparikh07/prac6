package com.example.simpleform;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.*;

public class MainActivity extends AppCompatActivity {

    EditText etName, etEmail;
    RadioGroup radioGroup;
    RadioButton radioMale, radioFemale;
    CheckBox checkSports, checkMusic;
    Button btnSubmit;
    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        radioGroup = findViewById(R.id.radioGroup);
        radioMale = findViewById(R.id.radioMale);
        radioFemale = findViewById(R.id.radioFemale);
        checkSports = findViewById(R.id.checkSports);
        checkMusic = findViewById(R.id.checkMusic);
        btnSubmit = findViewById(R.id.btnSubmit);
        tvResult = findViewById(R.id.tvResult);

        btnSubmit.setOnClickListener(v -> {
            String name = etName.getText().toString();
            String email = etEmail.getText().toString();

            String gender = "";
            if (radioMale.isChecked()) gender = "Male";
            else if (radioFemale.isChecked()) gender = "Female";

            String hobbies = "";
            if (checkSports.isChecked()) hobbies += "Sports ";
            if (checkMusic.isChecked()) hobbies += "Music ";

            String result = "Name: " + name + "\nEmail: " + email +
                    "\nGender: " + gender + "\nHobbies: " + hobbies;

            tvResult.setText(result);
        });
    }
}
