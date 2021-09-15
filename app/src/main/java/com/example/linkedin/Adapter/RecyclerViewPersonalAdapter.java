package com.example.linkedin.Adapter;

import android.content.Intent;
import android.net.Uri;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.RecyclerView;

import com.example.linkedin.AddPersonalItemActivity;
import com.example.linkedin.EditPersonalItemActivity;
import com.example.linkedin.HomePageActivity;
import com.example.linkedin.Model.PersonalItem;
import com.example.linkedin.Model.User;
import com.example.linkedin.PersonalActivity;
import com.example.linkedin.R;
import com.squareup.picasso.Picasso;

import java.io.Serializable;
import java.util.List;

public class RecyclerViewPersonalAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
	private static final int TYPE_PROFILE = 0;
	private static final int TYPE_HEADER = 1;
	private static final int TYPE_ITEM = 2;

	private List<PersonalItem> personalItems;
	private User user;

	public RecyclerViewPersonalAdapter(List<PersonalItem> personalItems, User user){
		this.personalItems = personalItems;
		this.user = user;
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

			profileViewHolder.backButton.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View view) {
					Intent intent = new Intent(view.getContext(), HomePageActivity.class);
					view.getContext().startActivity(intent);
				}
			});

			loadProfileImage(profileViewHolder);

			return;
		}

		ItemViewHolder itemViewHolder = (ItemViewHolder)holder;

		itemViewHolder.field.setText(personalItem.getField());
		itemViewHolder.field2.setText(personalItem.getField2());
		itemViewHolder.startDate.setText(personalItem.getStartDate() + "  -");
		itemViewHolder.endDate.setText(personalItem.getEndDate());

		itemViewHolder.relativeLayout.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View view) {
				Toast.makeText(view.getContext(), "click on item: " + personalItem.getField(),
						Toast.LENGTH_LONG).show();

				Intent intent = new Intent(view.getContext(), EditPersonalItemActivity.class);
				intent.putExtra("personalItem", (Serializable) personalItem);
				view.getContext().startActivity(intent);
			}
		});
	}


	private void loadProfileImage(ProfileViewHolder profileViewHolder) {
		if (getMyUserImageId() == null)
			return;
		//			String imageUri = "https://10.0.2.2:8181/user/image/1";
		String imageUri = "http://10.0.2.2:8080/user/image/1";
		Picasso.get().load(imageUri).into(profileViewHolder.image);

//			Picasso.Builder builder = new Picasso.Builder(profileViewHolder.image.getContext());
//			builder.listener(new Picasso.Listener()
//			{
//				@Override
//				public void onImageLoadFailed(Picasso picasso, Uri uri, Exception exception)
//				{
//					exception.printStackTrace();
//					System.out.println(uri);
//				}
//			});
//			builder.build().load(imageUri).into(profileViewHolder.image);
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

		public HeaderViewHolder(View itemView) {
			super(itemView);
			header = itemView.findViewById(R.id.itemHeader);
			headerButton = itemView.findViewById(R.id.headerButton);
		}
	}

	class ProfileViewHolder extends RecyclerView.ViewHolder{

		public TextView working;
		public ImageView image;
		public Button backButton;

		public ProfileViewHolder(View itemView) {
			super(itemView);
			working = itemView.findViewById(R.id.personalWorking);
			image = itemView.findViewById(R.id.personalImage);
			backButton = itemView.findViewById(R.id.profileBackButton);
		}
	}

	private Integer getMyUserImageId() {
		return 1;
	}

}
