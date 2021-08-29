package com.example.linkedin;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;

public class HomePageActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home_page);

        SharedPreferences prefs =
                this.getSharedPreferences(String.valueOf(R.string.preference_file),
                        Context.MODE_PRIVATE);
        String JWT = prefs.getString(String.valueOf(R.string.JWT), null);
        System.out.println(JWT);

    }



}