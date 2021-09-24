package com.example.linkedin.Adapter;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;

import com.example.linkedin.HomePageActivity;
import com.example.linkedin.Model.Chat;
import com.example.linkedin.Model.Connection;
import com.example.linkedin.Model.Request;
import com.example.linkedin.Model.User;
import com.example.linkedin.NotificationActivity;
import com.example.linkedin.PersonalActivity;
import com.example.linkedin.R;
import com.example.linkedin.ViewModel.UserViewModel;

import java.io.Serializable;
import java.util.List;

public class RecyclerViewNotificationAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
	private static final int TYPE_REQUEST = 0;
	private static final int TYPE_POST = 1;
	private NotificationActivity notificationActivity;
	private List<User> users;

	public RecyclerViewNotificationAdapter(List<User> users, NotificationActivity notificationActivity) {
		this.users = users;
		this.notificationActivity = notificationActivity;
	}

	@Override
	public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

		LayoutInflater inflater = LayoutInflater.from(parent.getContext());
		if (viewType == TYPE_REQUEST) {
			View v = inflater.inflate(R.layout.activity_notification_request, parent, false);
			return new RecyclerViewNotificationAdapter.RequestViewHolder(v);
		} else {
			View v = inflater.inflate(R.layout.activity_notification_request, parent, false);
			return new RecyclerViewNotificationAdapter.RequestViewHolder(v);
		}
	}

	@Override
	public void onBindViewHolder(RecyclerView.ViewHolder holder,
	                             final int position) {

		final User user = users.get(position);

		if (holder instanceof RecyclerViewNotificationAdapter.RequestViewHolder) {
			RecyclerViewNotificationAdapter.RequestViewHolder requestViewHolder =
					(RecyclerViewNotificationAdapter.RequestViewHolder) holder;

			requestViewHolder.notificationText.setText(user.getName() + " " + user.getSurname() +
					" sent a connection request");

			requestViewHolder.constraintLayout.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View view) {
					Intent intent = new Intent(view.getContext(), PersonalActivity.class);
					intent.putExtra("userId", (Serializable) user.getUserId());
					view.getContext().startActivity(intent);
				}
			});

			requestViewHolder.acceptButton.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View view) {
					saveConnection(user.getUserId());
					Intent intent = new Intent(view.getContext(), HomePageActivity.class);
					view.getContext().startActivity(intent);
				}
			});

			requestViewHolder.declineButton.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View view) {
					deleteRequest(user.getUserId());
					Intent intent = new Intent(view.getContext(), HomePageActivity.class);
					view.getContext().startActivity(intent);
				}
			});

			return;
		}
	}

	private void saveConnection(Integer userId) {
		UserViewModel userViewModel = new UserViewModel();

		MutableLiveData<String> mutableLiveData;

		mutableLiveData = userViewModel.saveConnection(new Connection(userId, getMyUserId()));

		mutableLiveData.observeForever( chatResponse -> {
			if (chatResponse.equals("OK")) {
				System.out.println("save successfully!");
				Toast.makeText(notificationActivity, "save successfully", Toast.LENGTH_LONG).show();
			}
			else {
				System.out.println("save failed");
				Toast.makeText(notificationActivity, "save failed...", Toast.LENGTH_LONG).show();
			}
		});
	}


	private void deleteRequest(Integer userId) {
		UserViewModel userViewModel = new UserViewModel();

		MutableLiveData<String> mutableLiveData;

		mutableLiveData = userViewModel.deleteRequest(new Request(userId, getMyUserId()));

		mutableLiveData.observeForever( requestResponse -> {
			if (requestResponse.equals("OK")) {
				System.out.println("delete successfully!");
				Toast.makeText(notificationActivity, "delete successfully", Toast.LENGTH_LONG).show();
			}
			else {
				System.out.println("delete failed");
				Toast.makeText(notificationActivity, "delete failed...", Toast.LENGTH_LONG).show();
			}
		});
	}

	@Override
	public int getItemViewType(int position)
	{
		return TYPE_REQUEST;
	}

	@Override
	public int getItemCount() {
		return users.size();
	}

	class RequestViewHolder extends RecyclerView.ViewHolder{

		public TextView notificationText;
		public Button acceptButton, declineButton;
		public ConstraintLayout constraintLayout;

		public RequestViewHolder(View itemView) {
			super(itemView);
			notificationText = itemView.findViewById(R.id.notificationText);
			acceptButton = itemView.findViewById(R.id.requestAcceptButton);
			declineButton = itemView.findViewById(R.id.requestDeclineButton);
			constraintLayout = itemView.findViewById(R.id.notificationRequestLayout);
		}
	}


	private Integer getMyUserId() {
		SharedPreferences prefs =
				notificationActivity.getSharedPreferences(String.valueOf(R.string.preference_file),
						Context.MODE_PRIVATE);
		return prefs.getInt(String.valueOf(R.string.userId), -1);
	}

}
