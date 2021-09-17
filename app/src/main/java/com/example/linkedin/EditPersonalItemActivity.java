package com.example.linkedin;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.MutableLiveData;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.example.linkedin.Model.Certification;
import com.example.linkedin.Model.Education;
import com.example.linkedin.Model.Experience;
import com.example.linkedin.Model.PersonalItem;
import com.example.linkedin.ViewModel.CertificationViewModel;
import com.example.linkedin.ViewModel.EducationViewModel;
import com.example.linkedin.ViewModel.ExperienceViewModel;

public class EditPersonalItemActivity extends AppCompatActivity {
	public static final int profileType = 0;
	public static final int headerType = 1;
	public static final int experienceType = 2;
	public static final int educationType = 3;
	public static final int certificationType = 4;
	Button deleteButton, backButton, editButton;
	EditText field, field2, startDate, endDate;
	TextView headerView;
	PersonalItem personalItem;

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_edit_personal_item);

		personalItem = (PersonalItem) getIntent().getSerializableExtra("personalItem");

		deleteButton = findViewById(R.id.deleteEditItemButton);
		editButton = findViewById(R.id.editItemEditButton);
		backButton = findViewById(R.id.backEditItemButton);
		headerView = findViewById(R.id.editItemHeaderName);
		headerView.setText(personalItem.getItemTypeAsString());
		field = findViewById(R.id.editField);
		field.setText(personalItem.getField());
		field2 = findViewById(R.id.editField2);
		field2.setText(personalItem.getField2());
		startDate = findViewById(R.id.editStartDate);
		startDate.setText(personalItem.getStartDate());
		endDate = findViewById(R.id.editEndDate);
		endDate.setText(personalItem.getEndDate());
	}

	public void onClickDeleteButton(View view) {
		Toast.makeText(view.getContext(), "click delete", Toast.LENGTH_LONG).show();

		if (personalItem.getItemType() == experienceType)
			deleteExperience(personalItem.getExperience().getExperienceId());
		else if (personalItem.getItemType() == educationType)
			deleteEducation(personalItem.getEducation().getEducationId());
		else if (personalItem.getItemType() == certificationType)
			deleteCertification(personalItem.getCertification().getCertificationId());
	}

	public void onClickEditButton(View view) {

		PersonalItem personalItem = getUpdatedPersonalItem();

		if (personalItem.getItemType() == experienceType)
			updateExperience(personalItem.getExperience());
		else if (personalItem.getItemType() == educationType)
			updateEducation(personalItem.getEducation());
		else if (personalItem.getItemType() == certificationType)
			updateCertification(personalItem.getCertification());
	}

	public void onClickEditBackButton(View view) {
		Toast.makeText(view.getContext(), "click back", Toast.LENGTH_LONG).show();

		Intent intent = new Intent(this, PersonalActivity.class);
		intent.putExtra("userId", getMyUserId());
		startActivity(intent);
	}

	private void updateEducation(Education education) {
		EducationViewModel educationViewModel = new EducationViewModel();

		MutableLiveData<String> saveResponse =
				educationViewModel.updateEducation(education);

		saveResponse.observeForever( response -> {
			if (response.equals("OK")) {
				System.out.println("save successfully!");
				Toast.makeText(this, "save successfully", Toast.LENGTH_LONG).show();
				Intent intent = new Intent(this, PersonalActivity.class);
				startActivity(intent);
			}
			else {
				System.out.println("save failed");
				Toast.makeText(this, "save failed...", Toast.LENGTH_LONG).show();
			}
		});
	}

	private void updateExperience(Experience experience) {
		ExperienceViewModel experienceViewModel = new ExperienceViewModel();

		MutableLiveData<String> saveResponse =
				experienceViewModel.updateExperience(experience);

		saveResponse.observeForever( response -> {
			if (response.equals("OK")) {
				System.out.println("save successfully!");
				Toast.makeText(this, "save successfully", Toast.LENGTH_LONG).show();
				Intent intent = new Intent(this, PersonalActivity.class);
				startActivity(intent);
			}
			else {
				System.out.println("save failed");
				Toast.makeText(this, "save failed...", Toast.LENGTH_LONG).show();
			}
		});
	}

	private void updateCertification(Certification certification) {
		CertificationViewModel certificationViewModel = new CertificationViewModel();

		MutableLiveData<String> saveResponse =
				certificationViewModel.updateCertification(certification);

		saveResponse.observeForever( response -> {
			if (response.equals("OK")) {
				System.out.println("save successfully!");
				Toast.makeText(this, "save successfully", Toast.LENGTH_LONG).show();
				Intent intent = new Intent(this, PersonalActivity.class);
				startActivity(intent);
			}
			else {
				System.out.println("save failed");
				Toast.makeText(this, "save failed...", Toast.LENGTH_LONG).show();
			}
		});
	}

	private void deleteEducation(Integer educationId) {
		EducationViewModel educationViewModel = new EducationViewModel();

		MutableLiveData<String> saveResponse =
				educationViewModel.deleteEducation(educationId);

		saveResponse.observeForever( response -> {
			if (response.equals("OK")) {
				System.out.println("save successfully!");
				Toast.makeText(this, "save successfully", Toast.LENGTH_LONG).show();
					Intent intent = new Intent(this, PersonalActivity.class);
					startActivity(intent);
			}
			else {
				System.out.println("save failed");
				Toast.makeText(this, "save failed...", Toast.LENGTH_LONG).show();
			}
		});
	}

	private void deleteExperience(Integer experienceId) {
		ExperienceViewModel experienceViewModel = new ExperienceViewModel();

		MutableLiveData<String> saveResponse =
				experienceViewModel.deleteExperience(experienceId);

		saveResponse.observeForever( response -> {
			if (response.equals("OK")) {
				System.out.println("save successfully!");
				Toast.makeText(getApplicationContext(), "save successfully",
						Toast.LENGTH_LONG).show();
				Intent intent = new Intent(this, PersonalActivity.class);
				startActivity(intent);
			}
			else {
				System.out.println("save failed");
				Toast.makeText(getApplicationContext(), "save failed...", Toast.LENGTH_LONG).show();
			}
		});
	}

	private void deleteCertification(Integer certificationId) {
		CertificationViewModel certificationViewModel = new CertificationViewModel();

		MutableLiveData<String> saveResponse =
				certificationViewModel.deleteCertification(certificationId);

		saveResponse.observeForever( response -> {
			if (response.equals("OK")) {
				System.out.println("save successfully!");
				Toast.makeText(this, "save successfully", Toast.LENGTH_LONG).show();
				Intent intent = new Intent(this, PersonalActivity.class);
				startActivity(intent);
			}
			else {
				System.out.println("save failed");
				Toast.makeText(this, "save failed...", Toast.LENGTH_LONG).show();
			}
		});
	}

	private PersonalItem getUpdatedPersonalItem() {

		PersonalItem updatedPersonalItem = new PersonalItem(personalItem.getPersonItemId(),
				personalItem.getUserId(), personalItem.getItemType());

		if (!field.getText().toString().equals(personalItem.getField()))
			updatedPersonalItem.setField(field.getText().toString());

		if (!field2.getText().toString().equals(personalItem.getField2()))
			updatedPersonalItem.setField2(field2.getText().toString());

		if (!startDate.getText().toString().equals(personalItem.getStartDate()))
			updatedPersonalItem.setStartDate(startDate.getText().toString());

		if (!endDate.getText().toString().equals(personalItem.getEndDate()))
			updatedPersonalItem.setEndDate(endDate.getText().toString());

		return updatedPersonalItem;
	}

	private Integer getMyUserId()
	{
		return 1;
	}


}