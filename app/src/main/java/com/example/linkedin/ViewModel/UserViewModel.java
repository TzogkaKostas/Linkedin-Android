package com.example.linkedin.ViewModel;


import java.io.File;
import java.util.List;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.linkedin.Model.Certification;
import com.example.linkedin.Model.Chat;
import com.example.linkedin.Model.Connection;
import com.example.linkedin.Model.Message;
import com.example.linkedin.Model.Request;
import com.example.linkedin.Model.User;
import com.example.linkedin.Repository.UserRepository;

import okhttp3.MultipartBody;
import okhttp3.ResponseBody;


public class UserViewModel extends ViewModel {

	private UserRepository userRepository;
	private MutableLiveData<String> mutableLiveData;
	private MutableLiveData<User> userResponse;
	private MutableLiveData<Boolean> isConnectedResponse;
	private MutableLiveData<ResponseBody> imageResponse, connectionRequestResponse;
	private MutableLiveData<String> saveResponse;
	private MutableLiveData<Chat> chatResponse;
	MutableLiveData<List<User>> connections;
	MutableLiveData<List<Message>> messages;

	public UserViewModel(){
		userRepository = new UserRepository();
	}

	public MutableLiveData<String> getUserJWT(User user) {
		mutableLiveData = userRepository.getUserJWT(user);

		return mutableLiveData;
	}

	public MutableLiveData<String> signUp(User user) {
		mutableLiveData = userRepository.signUp(user);

		return mutableLiveData;
	}

	public MutableLiveData<String> updateUser(User user) {
		mutableLiveData = userRepository.updateUser(user);

		return mutableLiveData;
	}

	public MutableLiveData<User> getUser(String username, String password) {
		userResponse = userRepository.getUser(username, password);

		return userResponse;
	}

	public MutableLiveData<User> getUser(Integer userId) {
		userResponse = userRepository.getUser(userId);

		return userResponse;
	}

	public MutableLiveData<ResponseBody> saveUserImage(Integer userId, MultipartBody.Part part) {
		imageResponse = userRepository.saveUserImage(userId, part);

		return imageResponse;
	}

	public MutableLiveData<List<User>> getConnections(Integer userId) {
		connections = userRepository.requestConnections(userId);
		return connections;
	}

	public MutableLiveData<List<User>> searchUsers(String query) {
		connections = userRepository.searchUsers(query);
		return connections;
	}

	public MutableLiveData<Boolean> isConnected(Integer userIdA, Integer userIdB) {
		isConnectedResponse = userRepository.isConnected(userIdA, userIdB);

		return isConnectedResponse;
	}

	public MutableLiveData<String> connectionRequest(Request request) {
		mutableLiveData = userRepository.connectionRequest(request);
		return mutableLiveData;
	}

	public MutableLiveData<String> saveChat(Chat chat) {
		mutableLiveData = userRepository.saveChat(chat);

		return mutableLiveData;
	}

	public MutableLiveData<List<Message>> getMessages(Integer userIdA, Integer userIdB) {
		messages = userRepository.getMessages(userIdA, userIdB);

		return messages;
	}

	public MutableLiveData<String> saveMessage(Message message) {
		mutableLiveData = userRepository.saveMessage(message);

		return mutableLiveData;
	}


	public MutableLiveData<List<User>> getChatUsers(Integer userId) {
		connections = userRepository.getChatUsers(userId);
		return connections;
	}

	public MutableLiveData<List<User>> getRequests(Integer userId) {
		connections = userRepository.getRequests(userId);
		return connections;
	}

	public MutableLiveData<String> saveConnection(Connection connection) {
		mutableLiveData = userRepository.saveConnection(connection);

		return mutableLiveData;
	}

	public MutableLiveData<String> deleteRequest(Request request) {
		mutableLiveData = userRepository.deleteRequest(request);

		return mutableLiveData;
	}

}