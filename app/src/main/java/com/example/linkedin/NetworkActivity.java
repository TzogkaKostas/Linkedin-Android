package com.example.linkedin;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.linkedin.Adapter.RecyclerViewNetworkAdapter;
import com.example.linkedin.Model.PersonalItem;
import com.example.linkedin.Model.User;
import com.example.linkedin.ViewModel.UserViewModel;

import java.util.ArrayList;
import java.util.List;

public class NetworkActivity extends AppCompatActivity {

	private RecyclerView recyclerView;
	private RecyclerViewNetworkAdapter recyclerViewNetworkAdapter;
	private List<User> networkUsers;
	private String query;
	private Boolean chatFlag;

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_network);
		networkUsers = new ArrayList<>();
		recyclerView = findViewById(R.id.networkRecycleView);

		query = (String) getIntent().getSerializableExtra("query");
		chatFlag = (Boolean) getIntent().getSerializableExtra("chat") != null;


		prepareNetwork();
	}

	private void prepareNetwork() {
		recyclerViewNetworkAdapter =
				new RecyclerViewNetworkAdapter(networkUsers,this);
		recyclerView.setHasFixedSize(true);
		RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(getApplicationContext());
		recyclerView.setLayoutManager(layoutManager);
		recyclerView.setItemAnimator(new DefaultItemAnimator());
		recyclerView.setAdapter(recyclerViewNetworkAdapter);

		prepareNetworkUsers();
	}

	private void prepareNetworkUsers() {
		UserViewModel userViewModel = new UserViewModel();

		MutableLiveData<List<User>> connectionsLiveData;

		System.out.println(chatFlag);

		if (!chatFlag) {
			if (query != null)
				connectionsLiveData = userViewModel.searchUsers(query);
			else
				connectionsLiveData = userViewModel.getConnections(getMyUserId());
		}
		else {
			connectionsLiveData = userViewModel.getChatUsers(getMyUserId());
		}

		connectionsLiveData.observeForever( networkUsersLiveData -> {

			this.networkUsers.add(new User());

			for (User user : networkUsersLiveData)
				System.out.println(user);

			this.networkUsers.addAll(networkUsersLiveData);

			recyclerViewNetworkAdapter.notifyDataSetChanged();
		});
	}

	private Integer getMyUserId() {
		SharedPreferences prefs = this.getSharedPreferences(String.valueOf(R.string.preference_file),
						Context.MODE_PRIVATE);
		return prefs.getInt(String.valueOf(R.string.userId), -1);
	}

}
