package com.example.linkedin.Adapter;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.SearchView;
import android.widget.TextView;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

import com.example.linkedin.HomePageActivity;
import com.example.linkedin.Model.User;
import com.example.linkedin.NetworkActivity;
import com.example.linkedin.PersonalActivity;
import com.example.linkedin.R;
import com.example.linkedin.RestAPI.ImageLoader;

import java.io.Serializable;
import java.util.List;

public class RecyclerViewNetworkAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
	private static final int TYPE_SEARCH = 0;
	private static final int TYPE_USER = 1;
	private NetworkActivity networkActivity;

	private List<User> connectedUsers;

	public RecyclerViewNetworkAdapter(List<User> connectedUsers, NetworkActivity networkActivity) {
		this.connectedUsers = connectedUsers;
		this.networkActivity = networkActivity;
	}

	@Override
	public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

		LayoutInflater inflater = LayoutInflater.from(parent.getContext());
		if (viewType == TYPE_SEARCH) {
			View v = inflater.inflate(R.layout.activity_network_search, parent, false);
			return new RecyclerViewNetworkAdapter.SearchViewHolder(v);
		} else {
			View v = inflater.inflate(R.layout.activity_network_user, parent, false);
			return new RecyclerViewNetworkAdapter.NetworkUserViewHolder(v);
		}
	}

	@Override
	public void onBindViewHolder(RecyclerView.ViewHolder holder,
	                             final int position) {

		if (holder instanceof RecyclerViewNetworkAdapter.SearchViewHolder) {
			RecyclerViewNetworkAdapter.SearchViewHolder searchViewHolder =
					(RecyclerViewNetworkAdapter.SearchViewHolder) holder;
			searchViewHolder.searchButton.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View view) {
					System.out.println("search for item...TODO");
//					Intent intent = new Intent(view.getContext(), AddPersonalItemActivity.class);
//					intent.putExtra("personalItem", (Serializable) personalItem);
//					view.getContext().startActivity(intent);
				}
			});
			return;
		}

		final User user = connectedUsers.get(position);

		if (holder instanceof RecyclerViewNetworkAdapter.NetworkUserViewHolder) {
			RecyclerViewNetworkAdapter.NetworkUserViewHolder networkUserViewHolder =
					(RecyclerViewNetworkAdapter.NetworkUserViewHolder) holder;

			networkUserViewHolder.working.setText(user.getWorkingPosition() + " at " + user.getWorkingPlace());
			networkUserViewHolder.name.setText(user.getName() + " " + user.getSurname());

			networkUserViewHolder.constraintLayout.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View view) {
					Intent intent = new Intent(view.getContext(), PersonalActivity.class);
					intent.putExtra("userId", (Serializable) user.getUserId());
					view.getContext().startActivity(intent);
				}
			});
//
			ImageLoader.loadNetworkUserImage(networkUserViewHolder, user.getUserId());
		}
	}

	@Override
	public int getItemCount() {
		return connectedUsers.size();
	}

	@Override
	public int getItemViewType(int position) {
		return position > 0 ? TYPE_USER : TYPE_SEARCH;
	}

	class SearchViewHolder extends RecyclerView.ViewHolder{

		public SearchView searchText;
		public Button searchButton;

		public SearchViewHolder(View itemView) {
			super(itemView);
			searchText = itemView.findViewById(R.id.networkSearchText);
			searchButton = itemView.findViewById(R.id.networkSearchButton);
		}
	}

	public class NetworkUserViewHolder extends RecyclerView.ViewHolder{

		public ImageView image;
		public TextView name;
		public TextView working;
		public ConstraintLayout constraintLayout;

		public NetworkUserViewHolder(View itemView) {
			super(itemView);
			image = itemView.findViewById(R.id.networkUserImage);
			name = itemView.findViewById(R.id.networkUserName);
			working = itemView.findViewById(R.id.networkUserWorking);
			constraintLayout = itemView.findViewById(R.id.networkRelativeLayout);
		}
	}

	private Integer getMyUserId() {

		return 1;

//		SharedPreferences prefs =
//				networkActivity.getSharedPreferences(String.valueOf(R.string.preference_file),
//						Context.MODE_PRIVATE);
//		return prefs.getInt(String.valueOf(R.string.userId), -1);
	}

}
