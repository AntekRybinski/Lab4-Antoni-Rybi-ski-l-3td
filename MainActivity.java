package com.example.lab4;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private Context context;
    private final int duration = Toast.LENGTH_SHORT;

    private Button btnExit;
    private EditText txtColorSelected;
    private TextView txtSpyBox;
    private LinearLayout myScreen;

    private static final String PREFNAME = "myPrefFile1";
    private static final String KEY_COLOR = "chosenBackgroundColor";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        context = this;

        txtColorSelected = findViewById(R.id.editText1);
        btnExit = findViewById(R.id.button1);
        txtSpyBox = findViewById(R.id.textView1);
        myScreen = findViewById(R.id.myScreen1);

        btnExit.setOnClickListener(v -> finish());

        txtColorSelected.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) { }

            @Override
            public void afterTextChanged(Editable s) {
                String chosenColor = s.toString().toLowerCase(Locale.US);
                txtSpyBox.setText(chosenColor);
                setBackgroundColor(chosenColor);
            }
        });

        Toast.makeText(context, "onCreate", duration).show();
    }

    @Override
    protected void onStart() {
        super.onStart();
        updateMeUsingSavedStateData();
        Toast.makeText(context, "onStart", duration).show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        Toast.makeText(context, "onResume", duration).show();
    }

    @Override
    protected void onPause() {
        super.onPause();
        saveStateData(txtSpyBox.getText().toString());
        Toast.makeText(context, "onPause", duration).show();
    }

    @Override
    protected void onStop() {
        super.onStop();
        Toast.makeText(context, isFinishing() ? "in the way" : "onStop", duration).show();
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Toast.makeText(context, "onRestart", duration).show();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Toast.makeText(context, "onDestroy", duration).show();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        Toast.makeText(context, "onSaveInstanceState", duration).show();
    }

    // ======================

    private void setBackgroundColor(String chosenColor) {
        if (chosenColor.contains("red"))
            myScreen.setBackgroundColor(0xffff0000);
        else if (chosenColor.contains("green"))
            myScreen.setBackgroundColor(0xff00ff00);
        else if (chosenColor.contains("blue"))
            myScreen.setBackgroundColor(0xff0000ff);
        else
            myScreen.setBackgroundColor(0xffffffff);
    }

    private void saveStateData(String chosenColor) {
        SharedPreferences prefs = getSharedPreferences(PREFNAME, MODE_PRIVATE);
        prefs.edit().putString(KEY_COLOR, chosenColor).apply();
    }

    private void updateMeUsingSavedStateData() {
        SharedPreferences prefs = getSharedPreferences(PREFNAME, MODE_PRIVATE);
        String color = prefs.getString(KEY_COLOR, "white");
        setBackgroundColor(color);
        txtSpyBox.setText(color);
    }
}
