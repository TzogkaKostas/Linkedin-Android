package com.example.linkedin.Repository;

import android.util.Log;

import androidx.lifecycle.MutableLiveData;

import com.example.linkedin.Model.Certification;
import com.example.linkedin.RestAPI.RestApi;
import com.example.linkedin.RestAPI.RestClient;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.util.List;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.HttpException;
import retrofit2.Response;

public class CertificationRepository {
	MutableLiveData<List<Certification>> certifications;
	MutableLiveData<String> saveResponse;

	public CertificationRepository() {
		this.certifications = new MutableLiveData<>();
		this.saveResponse = new MutableLiveData<>();
	}

	public MutableLiveData<List<Certification>> requestCertifications(Integer userId) {

		RestApi apiService = RestClient.getClient().create(RestApi.class);

		apiService.getCertifications(userId).enqueue(new Callback<List<Certification>>() {
			@Override
			public void onResponse(Call<List<Certification>> call, Response<List<Certification>> response) {
				System.out.println("on success");
				certifications.setValue(response.body());
			}

			@Override
			public void onFailure(Call<List<Certification>> call, Throwable t) {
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

		return certifications;
	}

	public MutableLiveData<String> saveCertification(Certification certification) {

		RestApi apiService = RestClient.getClient().create(RestApi.class);

		apiService.saveCertification(certification).enqueue(new Callback<ResponseBody>() {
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

	public MutableLiveData<String> updateCertification(Certification certification) {

		RestApi apiService = RestClient.getClient().create(RestApi.class);

		apiService.updateCertification(certification).enqueue(new Callback<ResponseBody>() {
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

	public MutableLiveData<String> deleteCertification(Integer certificationId) {

		RestApi apiService = RestClient.getClient().create(RestApi.class);

		apiService.deleteCertification(certificationId).enqueue(new Callback<ResponseBody>() {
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
