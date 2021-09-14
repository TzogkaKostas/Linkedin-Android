package com.example.linkedin.Repository;

import androidx.lifecycle.MutableLiveData;

import com.example.linkedin.Model.Certification;
import com.example.linkedin.Model.Education;
import com.example.linkedin.RestAPI.RestApi;
import com.example.linkedin.RestAPI.RestClient;

import java.io.IOException;
import java.util.List;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.HttpException;
import retrofit2.Response;

public class EducationRepository {
	MutableLiveData<List<Education>> educations;
	MutableLiveData<String> saveResponse;

	public EducationRepository() {
		this.educations = new MutableLiveData<>();
		this.saveResponse = new MutableLiveData<>();
	}

	public MutableLiveData<List<Education>> requestEducations(Integer userId) {

		RestApi apiService = RestClient.getClient().create(RestApi.class);

		apiService.getEducations(userId).enqueue(new Callback<List<Education>>() {
			@Override
			public void onResponse(Call<List<Education>> call, Response<List<Education>> response) {
				System.out.println("on success");
				educations.setValue(response.body());
			}

			@Override
			public void onFailure(Call<List<Education>> call, Throwable t) {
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

		return educations;
	}

	public MutableLiveData<String> saveEducation(Education education) {

		RestApi apiService = RestClient.getClient().create(RestApi.class);

		System.out.println("edu" + education.toString());

		apiService.saveEducation(education).enqueue(new Callback<ResponseBody>() {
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

	public MutableLiveData<String> updateEducation(Education education) {

		RestApi apiService = RestClient.getClient().create(RestApi.class);

		apiService.updateEducation(education).enqueue(new Callback<ResponseBody>() {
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

	public MutableLiveData<String> deleteEducation(Integer educationId) {

		RestApi apiService = RestClient.getClient().create(RestApi.class);

		apiService.deleteEducation(educationId).enqueue(new Callback<ResponseBody>() {
			@Override
			public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
				if (response.isSuccessful()) {
					saveResponse.setValue("OK");
				} else {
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
