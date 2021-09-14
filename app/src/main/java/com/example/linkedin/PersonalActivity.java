package com.example.linkedin;

import android.content.Intent;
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

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class PersonalActivity extends AppCompatActivity {

	private RecyclerView recyclerView;
	private RecyclerViewPersonalAdapter recyclerViewPersonalItemAdapter;
	private List<PersonalItem> personalItems;

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_personal);
		personalItems = new ArrayList<>();
		recyclerView = (RecyclerView)findViewById(R.id.recycleView);

		recyclerViewPersonalItemAdapter =
				new RecyclerViewPersonalAdapter(personalItems, getMyUser());
		recyclerView.setHasFixedSize(true);
		RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(getApplicationContext());
		recyclerView.setLayoutManager(layoutManager);
		recyclerView.setItemAnimator(new DefaultItemAnimator());
		recyclerView.setAdapter(recyclerViewPersonalItemAdapter);

		prepareItems();
	}

	private void prepareItems(){

		PersonalItem personalItem = new PersonalItem();
		personalItems.add(personalItem);

		prepareExperiences();

		prepareEducations();

		prepareCertifications();

		recyclerViewPersonalItemAdapter.notifyDataSetChanged();
	}

	private void prepareExperiences() {
		ExperienceViewModel experienceViewModel = new ExperienceViewModel();

		MutableLiveData<List<Experience>> mutableLiveData =
				experienceViewModel.getExperiences(getMyUserId());

		mutableLiveData.observeForever( experiences -> {
			personalItems.add(new PersonalItem("Experience"));

			for (Experience experience : experiences) {
				System.out.println(experience);
				personalItems.add(new PersonalItem(experience));
			}

		});
	}

	private void prepareEducations() {
		EducationViewModel educationViewModel = new EducationViewModel();

		MutableLiveData<List<Education>> mutableLiveData =
				educationViewModel.getEducations(getMyUserId());

		mutableLiveData.observeForever( educations -> {
			personalItems.add(new PersonalItem("Education"));

			for (Education education : educations) {
				System.out.println(education);
				personalItems.add(new PersonalItem(education));
			}

		});
	}

	private void prepareCertifications() {
		CertificationViewModel certificationViewModel = new CertificationViewModel();

		MutableLiveData<List<Certification>> mutableLiveData =
				certificationViewModel.getCertifications(getMyUserId());

		mutableLiveData.observeForever( certifications -> {
			personalItems.add(new PersonalItem("Certification"));
			for (Certification certification : certifications) {
				System.out.println(certification);
				personalItems.add(new PersonalItem(certification));
			}

		});
	}

	private User getMyUser() {
		return new User("kostas", "tzogka",
				"engineer", "mellon", 4);
	}

	private Integer getMyUserId()
	{
		return 1;
	}
}