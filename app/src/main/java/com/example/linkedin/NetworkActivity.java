package com.example.linkedin;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.linkedin.Adapter.RecyclerViewNetworkAdapter;
import com.example.linkedin.Model.User;
import com.example.linkedin.ViewModel.UserViewModel;

import java.util.ArrayList;
import java.util.List;

public class NetworkActivity extends AppCompatActivity {

	private RecyclerView recyclerView;
	private RecyclerViewNetworkAdapter recyclerViewNetworkAdapter;
	private List<User> connectedUsers;

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_network);
		connectedUsers = new ArrayList<>();
		recyclerView = findViewById(R.id.networkRecycleView);

		prepareConnectedUsers();
	}

	private void prepareConnectedUsers() {
		recyclerViewNetworkAdapter =
				new RecyclerViewNetworkAdapter(connectedUsers,this);
		recyclerView.setHasFixedSize(true);
		RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(getApplicationContext());
		recyclerView.setLayoutManager(layoutManager);
		recyclerView.setItemAnimator(new DefaultItemAnimator());
		recyclerView.setAdapter(recyclerViewNetworkAdapter);

		prepareNetworkUsers();
	}

	private void prepareNetworkUsers() {
		UserViewModel userViewModel = new UserViewModel();

		MutableLiveData<List<User>> connectionsLiveData =
				userViewModel.getConnections(getMyUserId());

		connectionsLiveData.observeForever( connectedUsersLiveData -> {

			System.out.println(connectedUsersLiveData);

			this.connectedUsers.add(new User());

			for (User user : connectedUsersLiveData)
				System.out.println(user);

			this.connectedUsers.addAll(connectedUsersLiveData);

			recyclerViewNetworkAdapter.notifyDataSetChanged();
		});
	}

	private Integer getMyUserId() {

		return 1;

//		SharedPreferences prefs = this.getSharedPreferences(String.valueOf(R.string.preference_file),
//						Context.MODE_PRIVATE);
//		return prefs.getInt(String.valueOf(R.string.userId), -1);
	}

}
