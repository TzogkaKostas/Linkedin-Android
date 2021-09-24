package com.example.linkedin;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.linkedin.Adapter.RecyclerViewJobAdapter;
import com.example.linkedin.Model.Job;
import com.example.linkedin.Model.User;
import com.example.linkedin.ViewModel.JobViewModel;

import java.util.ArrayList;
import java.util.List;

public class ChatActivity extends AppCompatActivity {

//	private RecyclerView recyclerView;
//	private RecyclerViewJobAdapter recyclerViewJobAdapter;
//	private List<Job> personalJobs;
//	private Boolean areMyJobs;
//
//	@Override
//	protected void onCreate(Bundle savedInstanceState) {
//		super.onCreate(savedInstanceState);
//		setContentView(R.layout.activity_job);
//		personalJobs = new ArrayList<>();
//		recyclerView = findViewById(R.id.jobRecycleView);
//
//		areMyJobs = (Boolean) getIntent().getSerializableExtra("areMyJobs");
//		areMyJobs = areMyJobs != null;
//
//		prepareJobs();
//	}
//
//	private void prepareJobs() {
//		JobViewModel jobViewModel = new JobViewModel();
//
//		MutableLiveData<List<Job>> mutableLiveData;
//
//		if (areMyJobs)
//			mutableLiveData = jobViewModel.requestJobsByCreator(getMyUserId());
//		else
//			mutableLiveData = jobViewModel.requestJobs(getMyUserId());
//
//
//		mutableLiveData.observeForever( jobs -> {
//			personalJobs.add(new Job());
//
//			if (jobs == null)
//				return;
//
//			for (Job job : jobs) {
//				System.out.println(job);
//				personalJobs.add(job);
//			}
//
//			prepareRecycleView();
//		});
//	}
//
//
//	private void prepareRecycleView() {
//		recyclerViewJobAdapter =
//				new RecyclerViewJobAdapter(personalJobs, areMyJobs, this);
//		recyclerView.setHasFixedSize(true);
//		RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(getApplicationContext());
//		recyclerView.setLayoutManager(layoutManager);
//		recyclerView.setItemAnimator(new DefaultItemAnimator());
//		recyclerView.setAdapter(recyclerViewJobAdapter);
//
//		recyclerViewJobAdapter.notifyDataSetChanged();
//	}
//
//	private Integer getMyUserId() {
//
//		SharedPreferences prefs = this.getSharedPreferences(String.valueOf(R.string.preference_file),
//				Context.MODE_PRIVATE);
//		return prefs.getInt(String.valueOf(R.string.userId), -1);
//	}

}
