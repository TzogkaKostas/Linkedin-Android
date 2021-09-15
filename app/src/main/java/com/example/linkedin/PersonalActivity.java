package com.example.linkedin;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.linkedin.Adapter.RecyclerViewPersonalAdapter;
import com.example.linkedin.Model.Certification;
import com.example.linkedin.Model.Education;
import com.example.linkedin.Model.Experience;
import com.example.linkedin.Model.PersonalItem;
import com.example.linkedin.Model.User;
import com.example.linkedin.ViewModel.CertificationViewModel;
import com.example.linkedin.ViewModel.EducationViewModel;
import com.example.linkedin.ViewModel.ExperienceViewModel;
import com.example.linkedin.ViewModel.UserViewModel;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class PersonalActivity extends AppCompatActivity {

	private RecyclerView recyclerView;
	private RecyclerViewPersonalAdapter recyclerViewPersonalItemAdapter;
	private List<PersonalItem> personalItems;
	private User user;

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_personal);
		personalItems = new ArrayList<>();
		recyclerView = (RecyclerView)findViewById(R.id.recycleView);

		requestUser();
	}

	private void preparePersonalPage() {
		recyclerViewPersonalItemAdapter =
				new RecyclerViewPersonalAdapter(personalItems, this.user);
		recyclerView.setHasFixedSize(true);
		RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(getApplicationContext());
		recyclerView.setLayoutManager(layoutManager);
		recyclerView.setItemAnimator(new DefaultItemAnimator());
		recyclerView.setAdapter(recyclerViewPersonalItemAdapter);

		preparePersonalItems();
	}

	private void preparePersonalItems(){
		PersonalItem personalItem = new PersonalItem();
		personalItems.add(personalItem);

		prepareExperiences();
	}

	private void prepareExperiences() {
		ExperienceViewModel experienceViewModel = new ExperienceViewModel();

		MutableLiveData<List<Experience>> mutableLiveData =
				experienceViewModel.getExperiences(getMyUserId());

		mutableLiveData.observeForever( experiences -> {
			personalItems.add(new PersonalItem("Experience"));

			if (experiences == null)
				return;

			for (Experience experience : experiences) {
				System.out.println(experience);
				personalItems.add(new PersonalItem(experience));
			}

			prepareEducations();
		});
	}

	private void prepareEducations() {
		EducationViewModel educationViewModel = new EducationViewModel();

		MutableLiveData<List<Education>> mutableLiveData =
				educationViewModel.getEducations(getMyUserId());

		mutableLiveData.observeForever( educations -> {
			personalItems.add(new PersonalItem("Education"));

			if (educations == null)
				return;

			for (Education education : educations) {
				System.out.println(education);
				personalItems.add(new PersonalItem(education));
			}

			prepareCertifications();
		});
	}

	private void prepareCertifications() {
		CertificationViewModel certificationViewModel = new CertificationViewModel();

		MutableLiveData<List<Certification>> mutableLiveData =
				certificationViewModel.getCertifications(getMyUserId());

		mutableLiveData.observeForever( certifications -> {
			personalItems.add(new PersonalItem("Certification"));

			if (certifications == null)
				return;

			for (Certification certification : certifications) {
				System.out.println(certification);
				personalItems.add(new PersonalItem(certification));
			}

			recyclerViewPersonalItemAdapter.notifyDataSetChanged();
		});
	}

	public void requestUser() {
		UserViewModel userViewModel = new UserViewModel();

		MutableLiveData<User> mutableLiveDataUser =
				userViewModel.getUser(getMyUserId());

		mutableLiveDataUser.observeForever( user -> {
			System.out.println("observe" + user);
			if (user == null) {
				System.out.println("personal - Didn't retrieve user");
				Toast.makeText(this, "Internal error", Toast.LENGTH_SHORT).show();
				return;
			}
			this.user = user;
			preparePersonalPage();
		});
	}

	private Integer getMyUserId() {

		return 1;

//		SharedPreferences prefs = this.getSharedPreferences(String.valueOf(R.string.preference_file),
//						Context.MODE_PRIVATE);
//		return prefs.getInt(String.valueOf(R.string.userId), -1);
	}
}