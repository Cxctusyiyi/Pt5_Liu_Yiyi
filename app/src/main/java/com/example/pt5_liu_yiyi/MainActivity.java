package com.example.pt5_liu_yiyi;

import android.os.Bundle;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    // Mètode per obrir la configuració
    public void obrirConfiguracio(View view) {
        Intent intent = new Intent(this, SettingActivity.class);
        startActivity(intent);
    }

    }
