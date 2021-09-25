package com.example.linkedin;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.MutableLiveData;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.linkedin.Model.User;
import com.example.linkedin.RestAPI.RestClient;
import com.example.linkedin.ViewModel.UserViewModel;

public class MainActivity extends AppCompatActivity {
    Button loginButton, signUpButton;
    EditText email, password;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        loginButton = findViewById(R.id.loginButton);
        signUpButton = findViewById(R.id.loginJoinButton);
        email = findViewById(R.id.loginEmail);
        password = findViewById(R.id.loginPassword);
    }

    public void onClickLoginButton(View view) {
        UserViewModel userViewModel = new UserViewModel();

        requestJWT(userViewModel);
    }

    public void requestJWT(UserViewModel userViewModel) {
        MutableLiveData<String> mutableLiveDataJWT =
                userViewModel.getUserJWT(new User(email.getText().toString(),
                        password.getText().toString()));

        mutableLiveDataJWT.observeForever( JWT -> {
            System.out.println("JWT:" + JWT);

            if (JWT.equals("")) {
                System.out.println("Invalid Email/Password - Didn't retrieve JWT");
                Toast.makeText(this, "Invalid Email/Password", Toast.LENGTH_SHORT).show();
                return;
            }

            requestUser(userViewModel, JWT);

        });
    }

    public void requestUser(UserViewModel userViewModel, String JWT) {
        MutableLiveData<User> mutableLiveDataUser =
                userViewModel.getUser(email.getText().toString(), password.getText().toString());

        mutableLiveDataUser.observeForever( user -> {

            if (user == null) {
                System.out.println("shall not happen - Didn't retrieve user");
                Toast.makeText(this, "Internal error", Toast.LENGTH_SHORT).show();
                return;
            }

            saveUserId(user.getUserId());
            saveJWT(JWT);
            Intent intent = new Intent(this, HomePageActivity.class);
            startActivity(intent);
        });
    }

    public void saveJWT(String userJWT) {

        RestClient.setJWT(userJWT);

        SharedPreferences sharedPref =
                getSharedPreferences(String.valueOf(R.string.preference_file),
                        Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPref.edit();
        editor.putString(String.valueOf(R.string.JWT), userJWT);
        editor.apply();
    }

    public void saveUserId(Integer userId) {
        SharedPreferences sharedPref =
                getSharedPreferences(String.valueOf(R.string.preference_file),
                        Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPref.edit();
        editor.putInt(String.valueOf(R.string.userId), userId);
        editor.apply();
    }

    public void onClickSignUpButton(View view) {
        Intent intent = new Intent(this, SignUpActivity.class);
        startActivity(intent);
    }
}