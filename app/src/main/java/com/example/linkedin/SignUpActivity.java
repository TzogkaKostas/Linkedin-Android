package com.example.linkedin;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.MutableLiveData;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.linkedin.Model.User;
import com.example.linkedin.ViewModel.UserViewModel;

public class SignUpActivity extends AppCompatActivity {
	Button signUpButton, signInButton;
	EditText firstName, lastName, email, password, password2, workingPosition, workingPlace;

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_sign_up);

		signUpButton = findViewById(R.id.signUpButton);
		signInButton = findViewById(R.id.signInButton);
		firstName = findViewById(R.id.signUpFirstName);
		lastName = findViewById(R.id.signUpLastName);
		email = findViewById(R.id.signUpEmail);
		password = findViewById(R.id.signUpPassword);
		password2 = findViewById(R.id.signUpPassword2);
		workingPosition = findViewById(R.id.signUpWorkingPosition);
		workingPlace = findViewById(R.id.signUpWorkingPlace);
	}

	public void onClickSignInButton(View view) {
		Intent intent = new Intent(this, MainActivity.class);
		startActivity(intent);
	}

	public void onClickSignUpButton(View view) {
		if (!isFormValidated())
			return;

		UserViewModel userViewModel = new UserViewModel();

		MutableLiveData<String> mutableLiveDataJWT =
				userViewModel.signUp(new User(
						email.getText().toString(),
						password.getText().toString(),
						firstName.getText().toString(),
						lastName.getText().toString(),
						workingPosition.getText().toString(),
						workingPlace.getText().toString()
						));

		mutableLiveDataJWT.observeForever( response -> {
			if (response.equals("NOK")) {
				System.out.println("Sign Up failed - Emails Already exists");
				Toast.makeText(this, "Sign Up failed - Emails Already exists",
						Toast.LENGTH_SHORT).show();
				return;
			}

			Intent intent = new Intent(this, MainActivity.class);
			startActivity(intent);
		});
	}

	public boolean isFormValidated()
	{
		if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email.getText()).matches()) {
			Toast.makeText(this, "Email is not valid.", Toast.LENGTH_SHORT).show();
			return false;
		}

		if (!password.getText().toString().equals(password2.getText().toString())) {
			Toast.makeText(this, "Passwords don't match.", Toast.LENGTH_SHORT).show();
			return false;
		}

		return true;
	}

}