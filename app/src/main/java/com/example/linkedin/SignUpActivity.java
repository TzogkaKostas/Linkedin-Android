package com.example.linkedin;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class SignUpActivity extends AppCompatActivity {
	Button signUpButton, signInButton;
	EditText firstName, lastName, email, password, password2, phoneNumber;

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_sign_up);

		signUpButton = (Button)findViewById(R.id.signUpButton);
		signInButton = (Button)findViewById(R.id.signInButton);
		firstName = (EditText)findViewById(R.id.signUpFirstName);
		lastName = (EditText)findViewById(R.id.signUpLastName);
		email = (EditText)findViewById(R.id.signUpEmail);
		password = (EditText)findViewById(R.id.signUpPassword);
		password2 = (EditText)findViewById(R.id.signUpPassword2);
		phoneNumber = (EditText)findViewById(R.id.signUpPhone);
	}

	public void onClickSignInButton(View view) {
		Intent intent = new Intent(this, MainActivity.class);
		startActivity(intent);
	}

	public void onClickSignUpButton(View view) {
		if (!isFormValidated())
			return;

		if (signUpUser() < 0)
		{
			System.out.println("error in save user");
		}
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

	public int signUpUser()
	{
		return 1;
	}


}