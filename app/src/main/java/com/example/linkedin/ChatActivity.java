package com.example.linkedin;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.linkedin.Adapter.RecyclerViewJobAdapter;
import com.example.linkedin.Adapter.RecyclerViewMessageAdapter;
import com.example.linkedin.Model.Chat;
import com.example.linkedin.Model.Education;
import com.example.linkedin.Model.Job;
import com.example.linkedin.Model.Message;
import com.example.linkedin.Model.User;
import com.example.linkedin.ViewModel.EducationViewModel;
import com.example.linkedin.ViewModel.JobViewModel;
import com.example.linkedin.ViewModel.UserViewModel;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class ChatActivity extends AppCompatActivity {

	private RecyclerView recyclerView;
	private RecyclerViewMessageAdapter recyclerViewMessageAdapter;
	private List<Message> personalMessages;
	private Integer chatUserId;

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_chat);
		personalMessages = new ArrayList<>();
		recyclerView = findViewById(R.id.chatRecycleView);

		chatUserId = (Integer) getIntent().getSerializableExtra("chatUserId");

		createChat();
	}

	private void createChat() {
		UserViewModel userViewModel = new UserViewModel();

		MutableLiveData<String> mutableLiveData;

		mutableLiveData = userViewModel.saveChat(new Chat(getMyUserId(), chatUserId));

		mutableLiveData.observeForever( chatResponse -> {
			if (chatResponse.equals("OK")) {
				System.out.println("save successfully!");
				Toast.makeText(this, "save successfully", Toast.LENGTH_LONG).show();
				prepareMessages();

			}
			else {
				System.out.println("save failed");
				Toast.makeText(this, "save failed...", Toast.LENGTH_LONG).show();
			}
		});
	}

	private void prepareMessages() {
		UserViewModel userViewModel = new UserViewModel();

		MutableLiveData<List<Message>> mutableLiveData;

		mutableLiveData = userViewModel.getMessages(getMyUserId(), chatUserId);

		mutableLiveData.observeForever( liveMessages -> {
			if (liveMessages != null) {
				this.personalMessages.addAll(liveMessages);
			}

			this.personalMessages.add(new Message());

			prepareRecycleView();
		});
	}


	private void prepareRecycleView() {
		recyclerViewMessageAdapter =
				new RecyclerViewMessageAdapter(personalMessages, chatUserId, this);
		recyclerView.setHasFixedSize(true);
		RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(getApplicationContext());
		recyclerView.setLayoutManager(layoutManager);
		recyclerView.setItemAnimator(new DefaultItemAnimator());
		recyclerView.setAdapter(recyclerViewMessageAdapter);

		recyclerViewMessageAdapter.notifyDataSetChanged();
	}


		private Integer getMyUserId() {

		SharedPreferences prefs = this.getSharedPreferences(String.valueOf(R.string.preference_file),
				Context.MODE_PRIVATE);
		return prefs.getInt(String.valueOf(R.string.userId), -1);
	}

}
