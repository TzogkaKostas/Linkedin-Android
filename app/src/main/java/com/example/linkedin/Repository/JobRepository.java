package com.example.linkedin.Repository;

import androidx.lifecycle.MutableLiveData;

import com.example.linkedin.Model.Application;
import com.example.linkedin.Model.Certification;
import com.example.linkedin.Model.Job;
import com.example.linkedin.Model.User;
import com.example.linkedin.RestAPI.RestApi;
import com.example.linkedin.RestAPI.RestClient;


import java.io.IOException;
import java.util.List;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.HttpException;
import retrofit2.Response;

public class JobRepository {
	MutableLiveData<List<Job>> jobs;
	MutableLiveData<List<User>> users;
	MutableLiveData<String> saveResponse;

	public JobRepository() {
		this.jobs = new MutableLiveData<>();
		this.saveResponse = new MutableLiveData<>();
		this.users = new MutableLiveData<>();
	}

	public MutableLiveData<List<Job>> requestJobs(Integer userId) {

		RestApi apiService = RestClient.getClient().create(RestApi.class);

		apiService.getJobs(userId).enqueue(new Callback<List<Job>>() {
			@Override
			public void onResponse(Call<List<Job>> call, Response<List<Job>> response) {
				System.out.println("on success");
				jobs.setValue(response.body());
			}

			@Override
			public void onFailure(Call<List<Job>> call, Throwable t) {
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

		return jobs;
	}

	public MutableLiveData<String> saveJob(Job job) {

		RestApi apiService = RestClient.getClient().create(RestApi.class);

		apiService.saveJob(job).enqueue(new Callback<ResponseBody>() {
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

	public MutableLiveData<String> saveApplication(Application application) {

		RestApi apiService = RestClient.getClient().create(RestApi.class);

		apiService.saveApplication(application).enqueue(new Callback<ResponseBody>() {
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

	public MutableLiveData<List<Job>> requestJobsByCreator(Integer userId) {

		RestApi apiService = RestClient.getClient().create(RestApi.class);

		apiService.getJobsByCreator(userId).enqueue(new Callback<List<Job>>() {
			@Override
			public void onResponse(Call<List<Job>> call, Response<List<Job>> response) {
				System.out.println("on success");
				jobs.setValue(response.body());
			}

			@Override
			public void onFailure(Call<List<Job>> call, Throwable t) {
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

		return jobs;
	}

	public MutableLiveData<List<User>> requestApplications(Integer jobId) {

		RestApi apiService = RestClient.getClient().create(RestApi.class);

		apiService.getJobApplications(jobId).enqueue(new Callback<List<User>>() {
			@Override
			public void onResponse(Call<List<User>> call, Response<List<User>> response) {
				System.out.println("on success");
				users.setValue(response.body());
			}

			@Override
			public void onFailure(Call<List<User>> call, Throwable t) {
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

		return users;
	}

}
