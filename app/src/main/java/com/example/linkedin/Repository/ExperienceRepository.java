package com.example.linkedin.Repository;

import androidx.lifecycle.MutableLiveData;

import com.example.linkedin.Model.Education;
import com.example.linkedin.Model.Experience;
import com.example.linkedin.RestAPI.RestApi;
import com.example.linkedin.RestAPI.RestClient;

import java.io.IOException;
import java.util.List;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.HttpException;
import retrofit2.Response;

public class ExperienceRepository {
	MutableLiveData<List<Experience>> mutableLiveResponse;
	MutableLiveData<String> saveResponse;


	public ExperienceRepository() {
		this.mutableLiveResponse = new MutableLiveData<>();
		this.saveResponse = new MutableLiveData<>();
	}

	public MutableLiveData<List<Experience>> requestExperiences(Integer userId) {

		RestApi apiService = RestClient.getClient().create(RestApi.class);

		apiService.getExperiences(userId).enqueue(new Callback<List<Experience>>() {
			@Override
			public void onResponse(Call<List<Experience>> call, Response<List<Experience>> response) {
				System.out.println("on success");
				mutableLiveResponse.setValue(response.body());
			}

			@Override
			public void onFailure(Call<List<Experience>> call, Throwable t) {
				System.out.println("on failure");
				if (t.getCause() != null)
					System.out.println("on failure" + t.getCause().toString());

				if (t instanceof HttpException) {
					HttpException response = (HttpException)t;
					int code = response.code();
					System.out.println(response.message());
					System.out.println(code);
				}
			}
		});

		return mutableLiveResponse;
	}

	public MutableLiveData<String> saveExperience(Experience experience) {

		RestApi apiService = RestClient.getClient().create(RestApi.class);

		apiService.saveExperience(experience).enqueue(new Callback<ResponseBody>() {
			@Override
			public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
				if (response.isSuccessful()) {
					saveResponse.setValue("OK");
				}
				else {
					saveResponse.setValue("NOK");
					try {
						System.out.println(response.errorBody().string());
					} catch (IOException e) {
						e.printStackTrace();
					}
				}
			}

			@Override
			public void onFailure(Call<ResponseBody> call, Throwable t) {
				System.out.println("failure: " + t.getMessage());
			}
		});

		return saveResponse;
	}

	public MutableLiveData<String> updateExperience(Experience experience) {

		RestApi apiService = RestClient.getClient().create(RestApi.class);

		apiService.updateExperience(experience).enqueue(new Callback<ResponseBody>() {
			@Override
			public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
				if (response.isSuccessful()) {
					saveResponse.setValue("OK");
				}
				else {
					saveResponse.setValue("NOK");
					try {
						System.out.println(response.errorBody().string());
					} catch (IOException e) {
						e.printStackTrace();
					}
				}
			}

			@Override
			public void onFailure(Call<ResponseBody> call, Throwable t) {
				System.out.println("failure: " + t.getMessage());
			}
		});

		return saveResponse;
	}

	public MutableLiveData<String> deleteExperience(Integer experienceId) {

		RestApi apiService = RestClient.getClient().create(RestApi.class);

		apiService.deleteExperience(experienceId).enqueue(new Callback<ResponseBody>() {
			@Override
			public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
				if (response.isSuccessful()) {
					saveResponse.setValue("OK");
				}
				else {
					saveResponse.setValue("NOK");
					try {
						System.out.println(response.errorBody().string());
					} catch (IOException e) {
						e.printStackTrace();
					}
				}
			}

			@Override
			public void onFailure(Call<ResponseBody> call, Throwable t) {
				System.out.println("failure: " + t.getMessage());
			}
		});

		return saveResponse;
	}

}
