package com.example.linkedin;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.MutableLiveData;

import com.example.linkedin.Model.User;
import com.example.linkedin.ViewModel.UserViewModel;





public class SettingsActivity extends AppCompatActivity {
    Button ChangeFieldsButton;
    EditText username, password;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);
        username = findViewById(R.id.ChangeCredentialsEmail);
        password = findViewById(R.id.ChangeCredentialsPassword);
    }

    public void onClickChangeCredentialsButton(View view) {
        UserViewModel userViewModel = new UserViewModel();


        ///// First check if credentials supplied are valid:

        //(Commented to remove authentication:)

//        MutableLiveData<String> mutableLiveDataJWT =
//                userViewModel.getUserJWT(new User(username.getText().toString(),
//                        password.getText().toString()));
//
//        mutableLiveDataJWT.observeForever( JWT -> {
//            System.out.println("JWT:" + JWT);
//
//            if (JWT.equals("")) {
//                System.out.println("Invalid Email/Password - Didn't retrieve JWT");
//                Toast.makeText(this, "Invalid Email/Password", Toast.LENGTH_SHORT).show();
//                return;
//            }

        ////// If code reached here, means that the Credentials are valid! So, advance to change user email first:

        //username.setText("new mail");
        MutableLiveData<String> mutableLiveDataUpdateUser =
                userViewModel.updateUser (new User(
                        1,
                        username.getText().toString(),
                        password.getText().toString()));

        mutableLiveDataUpdateUser.observeForever( response -> {
            if (response.equals("NOK")) {
                System.out.println("failed to update");
                Toast.makeText(this, "failed to update",
                        Toast.LENGTH_SHORT).show();
                return;
            }
            Intent intent = new Intent(this, HomePageActivity.class);
            startActivity(intent);
        });
        //       });
    }

    public void saveJWT(String userJWT) {
        SharedPreferences sharedPref =
                getSharedPreferences(String.valueOf(R.string.preference_file),
                        Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPref.edit();
        editor.putString(String.valueOf(R.string.JWT), userJWT);
        editor.apply();
    }

}