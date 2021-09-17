package com.example.linkedin.ViewModel;


import java.io.File;
import java.util.List;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.linkedin.Model.Certification;
import com.example.linkedin.Model.User;
import com.example.linkedin.Repository.UserRepository;

import okhttp3.MultipartBody;
import okhttp3.ResponseBody;


public class UserViewModel extends ViewModel {

	private UserRepository userRepository;
	private MutableLiveData<String> mutableLiveData;
	private MutableLiveData<User> userResponse;
	private MutableLiveData<ResponseBody> imageResponse;
	MutableLiveData<List<User>> connections;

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

}