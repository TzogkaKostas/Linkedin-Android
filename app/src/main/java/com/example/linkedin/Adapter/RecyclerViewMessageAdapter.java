package com.example.linkedin.Adapter;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;

import com.example.linkedin.AddPersonalItemActivity;
import com.example.linkedin.ChatActivity;
import com.example.linkedin.Model.Message;
import com.example.linkedin.PersonalActivity;
import com.example.linkedin.R;
import com.example.linkedin.ViewModel.UserViewModel;

import java.io.Serializable;
import java.util.List;

public class RecyclerViewMessageAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
	private static final int TYPE_MESSAGE = 0;
	private static final int TYPE_SEND = 1;
	private ChatActivity chatActivity;
	private List<Message> messages;
	private Integer chatUserId;

	public RecyclerViewMessageAdapter(List<Message> messages, Integer chatUserId, ChatActivity chatActivity) {
		this.messages = messages;
		this.chatActivity = chatActivity;
		this.chatUserId = chatUserId;
	}

	@Override
	public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

		LayoutInflater inflater = LayoutInflater.from(parent.getContext());
		if (viewType == TYPE_MESSAGE) {
			View v = inflater.inflate(R.layout.activity_chat_message, parent, false);
			return new RecyclerViewMessageAdapter.ChatMessageHolder(v);
		} else {
			View v = inflater.inflate(R.layout.activity_chat_new_message, parent, false);
			return new RecyclerViewMessageAdapter.ChatSendHolder(v);
		}
	}

	@Override
	public void onBindViewHolder(RecyclerView.ViewHolder holder,
	                             final int position) {

		final Message message = messages.get(position);

		if (holder instanceof RecyclerViewMessageAdapter.ChatMessageHolder) {
			RecyclerViewMessageAdapter.ChatMessageHolder recyclerViewMessageAdapter =
					(RecyclerViewMessageAdapter.ChatMessageHolder) holder;

			recyclerViewMessageAdapter.message.setText(message.getMessageText());
			if (message.getUserIdSender().equals(getMyUserId())) {
				recyclerViewMessageAdapter.message.setGravity(Gravity.RIGHT);
			}

			return;
		}

		if (holder instanceof RecyclerViewMessageAdapter.ChatSendHolder) {
			RecyclerViewMessageAdapter.ChatSendHolder chatSendHolder =
					(RecyclerViewMessageAdapter.ChatSendHolder) holder;
			chatSendHolder.sendButton.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View view) {
					saveMessage(chatSendHolder.newMessage.getText().toString());
					Intent intent = new Intent(view.getContext(), ChatActivity.class);
					intent.putExtra("chatUserId", (Serializable) chatUserId);
					view.getContext().startActivity(intent);
				}
			});
			return;
		}


	}

	private void saveMessage(String newMessage) {
		UserViewModel userViewModel = new UserViewModel();

		MutableLiveData<String> saveResponse =
				userViewModel.saveMessage(new Message(newMessage,
						getMyUserId(), chatUserId));

		saveResponse.observeForever( response -> {
			if (response.equals("OK")) {
				System.out.println("save successfully!");
				Toast.makeText(chatActivity, "save successfully", Toast.LENGTH_LONG).show();
//				Intent intent = new Intent(this, PersonalActivity.class);
//				intent.putExtra("userId", (Serializable) getMyUserId());
//				startActivity(intent);
			}
			else {
				System.out.println("save failed");
				Toast.makeText(chatActivity, "save failed...", Toast.LENGTH_LONG).show();
			}
		});
	}

	@Override
	public int getItemViewType(int position)
	{
		return messages.size() - 1 == position ? TYPE_SEND : TYPE_MESSAGE;
	}

	@Override
	public int getItemCount() {
		return messages.size();
	}

	class ChatMessageHolder extends RecyclerView.ViewHolder{

		public TextView message;

		public ChatMessageHolder(View itemView) {
			super(itemView);
			message = itemView.findViewById(R.id.chatMessageText);
		}
	}

	class ChatSendHolder extends RecyclerView.ViewHolder{

		public EditText newMessage;
		public Button sendButton;

		public ChatSendHolder(View itemView) {
			super(itemView);
			newMessage = itemView.findViewById(R.id.chatSendMessageText);
			sendButton = itemView.findViewById(R.id.chatSendMessageButton);
		}
	}

	private Integer getMyUserId() {
		SharedPreferences prefs =
				chatActivity.getSharedPreferences(String.valueOf(R.string.preference_file),
						Context.MODE_PRIVATE);
		return prefs.getInt(String.valueOf(R.string.userId), -1);
	}

}
