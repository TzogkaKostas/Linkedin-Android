package com.example.linkedin.RestAPI;

import com.example.linkedin.Model.Certification;
import com.example.linkedin.Model.User;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface RestApi {
	@GET("user/certification")
	Call<Certification> getCertification();

	@POST("user/sign-up")
	Call<Void> signUp(@Body User user);

	@POST("login")
	Call<Void> login(@Body User user);
}
