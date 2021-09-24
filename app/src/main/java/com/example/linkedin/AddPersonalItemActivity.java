package com.example.linkedin;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.MutableLiveData;

import com.example.linkedin.Model.Certification;
import com.example.linkedin.Model.Education;
import com.example.linkedin.Model.Experience;
import com.example.linkedin.Model.PersonalItem;
import com.example.linkedin.ViewModel.CertificationViewModel;
import com.example.linkedin.ViewModel.EducationViewModel;
import com.example.linkedin.ViewModel.ExperienceViewModel;

import java.io.Serializable;

public class AddPersonalItemActivity extends AppCompatActivity {
	public static final int profileType = 0;
	public static final int headerType = 1;
	public static final int experienceType = 2;
	public static final int educationType = 3;
	public static final int certificationType = 4;
	Button backButton, editButton;
	EditText field, field2, startDate, endDate;
	TextView headerView;
	PersonalItem personalItem;

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_add_personal_item);

		personalItem = (PersonalItem) getIntent().getSerializableExtra("personalItem");

		editButton = findViewById(R.id.addItemAddButton);
		backButton = findViewById(R.id.backAddItemButton);
		headerView = findViewById(R.id.addItemHeaderName);
		headerView.setText(personalItem.getHeader());
		field = findViewById(R.id.addField);
		field.setHint(personalItem.getItemFieldAsString());
		field2 = findViewById(R.id.addField2);
		field2.setHint(personalItem.getItemField2AsString());
		startDate = findViewById(R.id.addStartDate);
		endDate = findViewById(R.id.addEndDate);
	}

	public void onClickAddButton(View view) {
		PersonalItem personalItem = getNewPersonalItem();

		System.out.println("before save" + personalItem.toString());

		if (personalItem.getItemHeaderAsType() == experienceType)
			saveExperience(personalItem.getExperience());
		else if (personalItem.getItemHeaderAsType() == educationType)
			saveEducation(personalItem.getEducation());
		else if (personalItem.getItemHeaderAsType() == certificationType)
			saveCertification(personalItem.getCertification());
	}

	public void onClickAddBackButton(View view) {
		Toast.makeText(view.getContext(), "click back", Toast.LENGTH_LONG).show();

		Intent intent = new Intent(this, PersonalActivity.class);
		intent.putExtra("userId", getMyUserId());
		startActivity(intent);
	}

	private PersonalItem getNewPersonalItem() {

		PersonalItem newPersonalItem = new PersonalItem(getMyUserId(),
				personalItem.getItemHeaderAsType());

		newPersonalItem.setHeader(personalItem.getHeader());

		newPersonalItem.setField(field.getText().toString());

		newPersonalItem.setField2(field2.getText().toString());

		newPersonalItem.setStartDate(startDate.getText().toString());

		newPersonalItem.setEndDate(endDate.getText().toString());

		return newPersonalItem;
	}

	private void saveEducation(Education education) {
		EducationViewModel educationViewModel = new EducationViewModel();

		MutableLiveData<String> saveResponse =
				educationViewModel.saveEducation(education);

		saveResponse.observeForever( response -> {
			if (response.equals("OK")) {
				System.out.println("save successfully!");
				Toast.makeText(this, "save successfully", Toast.LENGTH_LONG).show();
				Intent intent = new Intent(this, PersonalActivity.class);
				intent.putExtra("userId", (Serializable) getMyUserId());
				startActivity(intent);
			}
			else {
				System.out.println("save failed");
				Toast.makeText(this, "save failed...", Toast.LENGTH_LONG).show();
			}
		});
	}

	private void saveExperience(Experience experience) {
		ExperienceViewModel experienceViewModel = new ExperienceViewModel();

		MutableLiveData<String> saveResponse =
				experienceViewModel.saveExperience(experience);

		saveResponse.observeForever( response -> {
			if (response.equals("OK")) {
				System.out.println("save successfully!");
				Toast.makeText(this, "save successfully", Toast.LENGTH_LONG).show();
				Intent intent = new Intent(this, PersonalActivity.class);
				intent.putExtra("userId", (Serializable) getMyUserId());
				startActivity(intent);
			}
			else {
				System.out.println("save failed");
				Toast.makeText(this, "save failed...", Toast.LENGTH_LONG).show();
			}
		});
	}

	private void saveCertification(Certification certification) {
		CertificationViewModel certificationViewModel = new CertificationViewModel();

		MutableLiveData<String> saveResponse =
				certificationViewModel.saveCertification(certification);

		saveResponse.observeForever( response -> {
			if (response.equals("OK")) {
				System.out.println("save successfully!");
				Toast.makeText(this, "save successfully", Toast.LENGTH_LONG).show();
				Intent intent = new Intent(this, PersonalActivity.class);
				intent.putExtra("userId", (Serializable) getMyUserId());
				startActivity(intent);
			}
			else {
				System.out.println("save failed");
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
