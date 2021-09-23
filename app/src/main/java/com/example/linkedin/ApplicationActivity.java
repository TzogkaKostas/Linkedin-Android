package com.example.linkedin;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.linkedin.Adapter.RecyclerViewNetworkAdapter;
import com.example.linkedin.Model.PersonalItem;
import com.example.linkedin.Model.User;
import com.example.linkedin.ViewModel.JobViewModel;
import com.example.linkedin.ViewModel.UserViewModel;

import java.util.ArrayList;
import java.util.List;

public class ApplicationActivity extends AppCompatActivity {

	private RecyclerView recyclerView;
	private RecyclerViewNetworkAdapter recyclerViewNetworkAdapter;
	private List<User> applications;
	private Integer jobId;

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_network);
		applications = new ArrayList<>();
		recyclerView = findViewById(R.id.networkRecycleView);

		jobId = (Integer) getIntent().getSerializableExtra("jobId");

		prepareApplications();
	}

	private void prepareApplications() {
		recyclerViewNetworkAdapter =
				new RecyclerViewNetworkAdapter(applications, this);
		recyclerView.setHasFixedSize(true);
		RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(getApplicationContext());
		recyclerView.setLayoutManager(layoutManager);
		recyclerView.setItemAnimator(new DefaultItemAnimator());
		recyclerView.setAdapter(recyclerViewNetworkAdapter);

		prepareApplicationUsers();
	}

	private void prepareApplicationUsers() {
		JobViewModel jobViewModel = new JobViewModel();

		MutableLiveData<List<User>> applicationsLiveData;

		applicationsLiveData = jobViewModel.requestApplications(jobId);

		applicationsLiveData.observeForever( applicationsUsers -> {

			this.applications.add(new User());

			for (User applicationUser : applicationsUsers)
				System.out.println(applicationUser);

			this.applications.addAll(applicationsUsers);

			recyclerViewNetworkAdapter.notifyDataSetChanged();
		});
	}

}
