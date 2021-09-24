package com.example.linkedin;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.linkedin.Adapter.RecyclerViewNotificationAdapter;
import com.example.linkedin.Model.User;
import com.example.linkedin.ViewModel.UserViewModel;

import java.util.ArrayList;
import java.util.List;

public class NotificationActivity extends AppCompatActivity {

	private RecyclerView recyclerView;
	private RecyclerViewNotificationAdapter recyclerViewNotificationAdapter;
	private List<User> requests;
	private Integer userId;

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_notification);
		requests = new ArrayList<>();
		recyclerView = findViewById(R.id.notificationRecycleView);

		userId = (Integer) getIntent().getSerializableExtra("userId");

		prepareNotifications();
	}

	private void prepareNotifications() {
		UserViewModel userViewModel = new UserViewModel();

		MutableLiveData<List<User>> mutableLiveData;

		mutableLiveData = userViewModel.getRequests(userId);


		mutableLiveData.observeForever( users -> {
			if (users == null)
				return;

			requests.addAll(users);

			prepareRecycleView();
		});
	}


	private void prepareRecycleView() {
		recyclerViewNotificationAdapter =
				new RecyclerViewNotificationAdapter(requests, this);
		recyclerView.setHasFixedSize(true);
		RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(getApplicationContext());
		recyclerView.setLayoutManager(layoutManager);
		recyclerView.setItemAnimator(new DefaultItemAnimator());
		recyclerView.setAdapter(recyclerViewNotificationAdapter);

		recyclerViewNotificationAdapter.notifyDataSetChanged();
	}

	private Integer getMyUserId() {

		SharedPreferences prefs = this.getSharedPreferences(String.valueOf(R.string.preference_file),
				Context.MODE_PRIVATE);
		return prefs.getInt(String.valueOf(R.string.userId), -1);
	}

}
