package com.example.myapplication;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    };
    public void handleText(View v){
        EditText t = findViewById(R.id.source);
        String input = t.getText().toString(); // returns chars, we need string
        String greeting = "Hello, " + input + "!";
        ((TextView)findViewById(R.id.hello)).setText(greeting);
        Toast.makeText(this, greeting, Toast.LENGTH_LONG).show(); // alert("Alert") in js
        Log.d("info",input);
    }
}
