package com.example.linkedin.Adapter;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;

import com.example.linkedin.AddPersonalItemActivity;
import com.example.linkedin.ChatActivity;
import com.example.linkedin.EditPersonalItemActivity;
import com.example.linkedin.HomePageActivity;
import com.example.linkedin.Model.Experience;
import com.example.linkedin.Model.PersonalItem;
import com.example.linkedin.Model.Request;
import com.example.linkedin.Model.User;
import com.example.linkedin.PersonalActivity;
import com.example.linkedin.R;
import com.example.linkedin.RestAPI.ImageLoader;
import com.example.linkedin.ViewModel.ExperienceViewModel;
import com.example.linkedin.ViewModel.UserViewModel;

import java.io.Serializable;
import java.util.List;

public class RecyclerViewPersonalAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
	private static final int TYPE_PROFILE = 0;
	private static final int TYPE_HEADER = 1;
	private static final int TYPE_ITEM = 2;
	private PersonalActivity personalActivity;

	private List<PersonalItem> personalItems;
	private User user;
	private Boolean isConnected;

	public RecyclerViewPersonalAdapter(List<PersonalItem> personalItems, User user,
	                                   Boolean isConnected, PersonalActivity personalActivity){
		this.personalItems = personalItems;
		this.user = user;
		this.personalActivity = personalActivity;
		this.isConnected = isConnected;
	}

	@Override
	public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

		LayoutInflater inflater = LayoutInflater.from(parent.getContext());
		if (viewType == TYPE_HEADER) {
			View v = inflater.inflate(R.layout.personal_item_header, parent, false);
			return new HeaderViewHolder(v);
		} else if (viewType == TYPE_ITEM){
			View v = inflater.inflate(R.layout.personal_item_row, parent, false);
			return new ItemViewHolder(v);
		}
		else {
			View v = inflater.inflate(R.layout.personal_profile, parent, false);
			return new ProfileViewHolder(v);
		}
	}


	@Override
	public void onBindViewHolder(RecyclerView.ViewHolder holder,
	                             final int position) {
		final PersonalItem personalItem = personalItems.get(position);

		if (holder instanceof HeaderViewHolder) {
			HeaderViewHolder headerViewHolder = (HeaderViewHolder) holder;
			headerViewHolder.header.setText(personalItem.getHeader());

			System.out.println(isMyProfile());
			System.out.println(getMyUserId() + user.toString());

			if (!isMyProfile()) {
				headerViewHolder.headerLinearLayout.
						removeView(headerViewHolder.headerLinearLayout.findViewById(R.id.headerButton));
				return;
			}

			headerViewHolder.headerButton.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View view) {
					Intent intent = new Intent(view.getContext(), AddPersonalItemActivity.class);
					intent.putExtra("personalItem", (Serializable) personalItem);
					view.getContext().startActivity(intent);
				}
			});
			return;
		}

		if (holder instanceof ProfileViewHolder) {
			ProfileViewHolder profileViewHolder = (ProfileViewHolder) holder;
			profileViewHolder.working.setText(user.getWorkingPosition() + " at " + user.getWorkingPlace());

			if (isMyProfile()) {
				profileViewHolder.profileLayout.
						removeView(profileViewHolder.profileLayout.findViewById(R.id.profileChatButton));
			}

			if (isConnected != null && isConnected) {
				profileViewHolder.chatButton.setOnClickListener(new View.OnClickListener() {
					@Override
					public void onClick(View view) {
						Intent intent = new Intent(view.getContext(), ChatActivity.class);
						intent.putExtra("chatUserId", (Serializable) user.getUserId());
						view.getContext().startActivity(intent);
					}
				});
			}
			else {
				profileViewHolder.chatButton.setText("Connect");
				profileViewHolder.chatButton.setOnClickListener(new View.OnClickListener() {
					@Override
					public void onClick(View view) {
						sendConnectionRequest(new Request(getMyUserId(), user.getUserId()));
					}
				});
			}

			ImageLoader.loadProfileImage(profileViewHolder, user.getUserId());

			if (!isMyProfile())
				return;

			profileViewHolder.image.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View view) {
					Intent pickPhoto = new Intent(Intent.ACTION_PICK,
							MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
					personalActivity.startActivityForResult(pickPhoto,
							1);//one can be replaced with any action code
				}
			});

			return;
		}

		ItemViewHolder itemViewHolder = (ItemViewHolder)holder;

		itemViewHolder.field.setText(personalItem.getField());
		itemViewHolder.field2.setText(personalItem.getField2());
		itemViewHolder.startDate.setText(personalItem.getStartDate() + "  -");
		itemViewHolder.endDate.setText(personalItem.getEndDate());

		if (!isMyProfile())
			return;

		itemViewHolder.relativeLayout.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View view) {
				Intent intent = new Intent(view.getContext(), EditPersonalItemActivity.class);
				intent.putExtra("personalItem", (Serializable) personalItem);
				view.getContext().startActivity(intent);
			}
		});
	}

	private void sendConnectionRequest(Request request) {
		UserViewModel userViewModel = new UserViewModel();

		MutableLiveData<String> saveResponse =
				userViewModel.connectionRequest(request);

		saveResponse.observeForever( response -> {
			if (response.equals("OK")) {
				System.out.println("request was sent successfully!");
				Toast.makeText(personalActivity, "request was sent successfully", Toast.LENGTH_LONG).show();
			}
			else {
				System.out.println("save failed");
				Toast.makeText(personalActivity, "save failed...", Toast.LENGTH_LONG).show();
			}
		});
	}

	@Override
	public int getItemCount() {
		return personalItems.size();
	}

	@Override
	public int getItemViewType(int position) {
		if (isPositionProfile(position))
			return TYPE_PROFILE;

		if (isPositionHeader(position))
			return TYPE_HEADER;

		return TYPE_ITEM;
	}

	private boolean isPositionHeader(int position) {
		return personalItems.get(position).isHeaderType();
	}

	private boolean isPositionProfile(int position) {
		return personalItems.get(position).isProfileType();
	}

	class ItemViewHolder extends RecyclerView.ViewHolder{

		public TextView field;
		public TextView field2;
		public TextView startDate;
		public TextView endDate;
		private RelativeLayout relativeLayout;

		public ItemViewHolder(View itemView) {
			super(itemView);
			field = itemView.findViewById(R.id.field1);
			field2 = itemView.findViewById(R.id.field2);
			startDate = itemView.findViewById(R.id.itemStartDate);
			endDate = itemView.findViewById(R.id.itemEndDate);
			relativeLayout =  itemView.findViewById(R.id.itemRelativeLayout);
		}
	}

	class HeaderViewHolder extends RecyclerView.ViewHolder{

		public TextView header;
		public Button headerButton;
		public LinearLayout headerLinearLayout;

		public HeaderViewHolder(View itemView) {
			super(itemView);
			header = itemView.findViewById(R.id.itemHeader);
			headerButton = itemView.findViewById(R.id.headerButton);
			headerLinearLayout = itemView.findViewById(R.id.itemHeaderRelativeLayout);
		}
	}

	public class ProfileViewHolder extends RecyclerView.ViewHolder{

		public TextView working;
		public ImageView image;
		public Button chatButton;
		public RelativeLayout profileLayout;

		public ProfileViewHolder(View itemView) {
			super(itemView);
			working = itemView.findViewById(R.id.personalWorking);
			image = itemView.findViewById(R.id.personalImage);
			chatButton = itemView.findViewById(R.id.profileChatButton);
			profileLayout = itemView.findViewById(R.id.profileRelativeLayout);
		}
	}

	private Integer getMyUserId() {

		SharedPreferences prefs = personalActivity.getSharedPreferences(String.valueOf(R.string.preference_file),
						Context.MODE_PRIVATE);
		return prefs.getInt(String.valueOf(R.string.userId), -1);
	}

	private boolean isMyProfile() {
		return getMyUserId().equals(user.getUserId());
	}

}
