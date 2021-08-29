package com.example.linkedin.Repository;

import com.example.linkedin.Model.Certification;
import com.example.linkedin.RestAPI.RestApi;
import com.example.linkedin.RestAPI.RestClient;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.HttpException;
import retrofit2.Response;

public class CertificationRepository {
	Certification certification;
	public Certification requestCertification() {

		RestApi apiService = RestClient.getClient().create(RestApi.class);

		apiService.getCertification().enqueue(new Callback<Certification>() {
			@Override
			public void onResponse(Call<Certification> call, Response<Certification> response) {
				System.out.println("on success??");
				if (response.isSuccessful() && response.body()!=null ) {
					System.out.println("on success");
					certification = response.body();
					System.out.println(certification.toString());
				}
			}

			@Override
			public void onFailure(Call<Certification> call, Throwable t) {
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

		return certification;
	}
}
