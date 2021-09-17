package com.example.linkedin;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;

import java.io.Serializable;

public class HomePageActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home_page);

        SharedPreferences prefs =
                this.getSharedPreferences(String.valueOf(R.string.preference_file),
                        Context.MODE_PRIVATE);
        String JWT = prefs.getString(String.valueOf(R.string.JWT), null);
        System.out.println("homepage JWT" + JWT);

        System.out.println("homepage userId" + getMyUserId());

    }

    private Integer getMyUserId() {
        SharedPreferences prefs =
                this.getSharedPreferences(String.valueOf(R.string.preference_file),
                        Context.MODE_PRIVATE);
        return prefs.getInt(String.valueOf(R.string.userId), -1);
    }

	public void onClick(View view) {
        Intent intent = new Intent(this, PersonalActivity.class);
        intent.putExtra("userId", (Serializable) 1);
        startActivity(intent);
	}
}