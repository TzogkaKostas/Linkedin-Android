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

import com.example.linkedin.Model.Job;
import com.example.linkedin.ViewModel.JobViewModel;

public class AddJobItemActivity  extends AppCompatActivity {
	Button addButton;
	EditText title, company, location;

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_add_job);

		addButton = findViewById(R.id.jobAddItemButton);
		title = findViewById(R.id.jobAddItemTitle);
		company = findViewById(R.id.jobAddItemCompany);
		location = findViewById(R.id.jobAddItemLocation);

	}

	public void onClickAddJobItemButton(View view) {
		Job newJob = new Job(title.getText().toString(), company.getText().toString(),
				location.getText().toString(), getMyUserId());

		System.out.println("before save" + newJob.toString());

		saveJob(newJob);
	}

	private void saveJob(Job job) {
		JobViewModel jobViewModel = new JobViewModel();

		MutableLiveData<String> saveResponse =
				jobViewModel.saveJob(job);

		saveResponse.observeForever( response -> {
			if (response.equals("OK")) {
				System.out.println("save job successfully!");
				Toast.makeText(this, "save successfully", Toast.LENGTH_LONG).show();
				Intent intent = new Intent(this, JobActivity.class);
				startActivity(intent);
			}
			else {
				System.out.println("save job failed");
				Toast.makeText(this, "save failed...", Toast.LENGTH_LONG).show();
			}
		});
	}


	private Integer getMyUserId() {

		SharedPreferences prefs = this.getSharedPreferences(String.valueOf(R.string.preference_file),
						Context.MODE_PRIVATE);
		return prefs.getInt(String.valueOf(R.string.userId), -1);
	}

}
