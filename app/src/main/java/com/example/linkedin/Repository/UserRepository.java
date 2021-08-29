package com.example.linkedin.Repository;


import androidx.lifecycle.MutableLiveData;

import com.example.linkedin.Model.User;
import com.example.linkedin.RestAPI.RestApi;
import com.example.linkedin.RestAPI.RestClient;

import retrofit2.Callback;
import retrofit2.Call;
import retrofit2.HttpException;
import retrofit2.Response;

public class UserRepository {
	MutableLiveData<String> mutableLiveResponse;

	public UserRepository() {
		mutableLiveResponse = new MutableLiveData<>();
	}

	public MutableLiveData<String> getUserJWT(User user) {

		RestApi apiService = RestClient.getClient().create(RestApi.class);

		apiService.login(user).enqueue(new Callback<Void>() {
			@Override
			public void onResponse(Call<Void> call, Response<Void> response) {
				if ( response.isSuccessful() &&
						response.headers().get("Authorization") != null) {
					mutableLiveResponse.setValue(response.headers().get("Authorization").
							substring("Bearer ".length()));
				}
				else {
					mutableLiveResponse.setValue("");
				}
			}

			@Override
			public void onFailure(Call<Void> call, Throwable t) {
				if (t instanceof HttpException) {
					HttpException response = (HttpException)t;
					System.out.println(response.message());
				}
			}
		});

		return mutableLiveResponse;
	}

	public MutableLiveData<String> signUp(User user) {

		RestApi apiService = RestClient.getClient().create(RestApi.class);

		apiService.signUp(user).enqueue(new Callback<Void>() {
			@Override
			public void onResponse(Call<Void> call, Response<Void> response) {
				if (response.isSuccessful()) {
					mutableLiveResponse.setValue("OK");
				}
				else {
					mutableLiveResponse.setValue("NOK");
				}
			}

			@Override
			public void onFailure(Call<Void> call, Throwable t) {
				if (t instanceof HttpException) {
					HttpException response = (HttpException)t;
					System.out.println(response.message());
				}
			}
		});

		return mutableLiveResponse;
	}
}
