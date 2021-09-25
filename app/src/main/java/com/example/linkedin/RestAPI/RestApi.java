package com.example.linkedin.RestAPI;

import com.example.linkedin.Model.Application;
import com.example.linkedin.Model.Certification;
import com.example.linkedin.Model.Chat;
import com.example.linkedin.Model.Comment;
import com.example.linkedin.Model.Connection;
import com.example.linkedin.Model.Education;
import com.example.linkedin.Model.Experience;
import com.example.linkedin.Model.Job;
import com.example.linkedin.Model.Message;
import com.example.linkedin.Model.Post;
import com.example.linkedin.Model.Reaction;
import com.example.linkedin.Model.Request;
import com.example.linkedin.Model.User;

import java.util.List;
import java.util.SplittableRandom;

import okhttp3.MultipartBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.Multipart;
import retrofit2.http.PATCH;
import retrofit2.http.POST;
import retrofit2.http.Part;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface RestApi {
	@POST("user/sign-up")
	Call<Void> signUp(@Body User user);

	@POST("login")
	Call<Void> login(@Body User user);

	@GET("user/{userId}/experiences")
	Call<List<Experience>> getExperiences(@Path("userId") Integer userId);

	@GET("user/{userId}/educations")
	Call<List<Education>> getEducations(@Path("userId") Integer userId);

	@GET("user/{userId}/certifications")
	Call<List<Certification>> getCertifications(@Path("userId") Integer userId);

	@POST("user/certification")
	Call<ResponseBody> saveCertification(@Body Certification certification);

	@POST("user/education")
	Call<ResponseBody> saveEducation(@Body Education education);

	@POST("user/experience")
	Call<ResponseBody> saveExperience(@Body Experience experience);

	@PATCH("user/certification")
	Call<ResponseBody> updateCertification(@Body Certification certification);

	@PATCH("user/education")
	Call<ResponseBody> updateEducation(@Body Education education);

	@PATCH("user/experience")
	Call<ResponseBody> updateExperience(@Body Experience experience);

	@DELETE("user/certification/{certificationId}")
	Call<ResponseBody> deleteCertification(@Path("certificationId") Integer certificationId);

	@DELETE("user/education/{educationId}")
	Call<ResponseBody> deleteEducation(@Path("educationId") Integer educationId);

	@DELETE("user/experience/{experienceId}")
	Call<ResponseBody> deleteExperience(@Path("experienceId") Integer experienceId);

	@GET("user/")
	Call<User> getUser(@Query("username") String username, @Query("password") String password);

	@GET("user/{userId}")
	Call<User> getUser(@Path("userId") Integer userId);

	@POST("user/{userId}/image")
	@Multipart
	Call<ResponseBody> saveUserImage(@Path("userId") Integer userId,
	                                 @Part MultipartBody.Part filePart);

	@GET("network/{userId}/connections")
	Call<List<User>> getConnections(@Path("userId") Integer userId);

	@GET("network/users")
	Call<List<User>> searchUsers(@Query("query") String query);

	@GET("network/connection")
	Call<Boolean> isConnected(@Query("userIdA") Integer userIdA, @Query("userIdB") Integer userIdB);

	@POST("network/request")
	Call<ResponseBody> connectionRequest(@Body Request request);

	@GET("network/{userId}/incoming_requests")
	Call<List<User>> getRequests(@Path("userId") Integer userId);

	@POST("network/connection")
	Call<ResponseBody> saveConnection(@Body Connection connection);

	@POST("network/incoming_request")
	Call<ResponseBody> deleteRequest(@Body Request request);


	@GET("job/{userId}")
	Call<List<Job>> getJobs(@Path("userId") Integer userId);

	@POST("job")
	Call<ResponseBody> saveJob(@Body Job job);

	@POST("job/application")
	Call<ResponseBody> saveApplication(@Body Application application);

	@GET("job")
	Call<List<Job>> getJobsByCreator(@Query("userCreator") Integer userCreator);

	@GET("job/application/{jobId}")
	Call<List<User>> getJobApplications(@Path("jobId") Integer jobId);


	@PATCH("user")
	Call<Void> updateUser(@Body User user);

	@POST("post")
	Call<Void> savePost(@Body Post post);

	@GET("post/{userId}")
	Call<List<Post>> getPosts(@Path("userId") Integer userId);

	@GET("post/{postId}/comments")
	Call<List<Comment>> getComments(@Path("postId") Integer postId);

	@GET("post/{postId}/comments")
	Call<List<User>> getReactionUsers(@Path("postId") Integer postId);

	@POST("post/comment")
	Call<ResponseBody> saveComment(@Body Comment comment);

	@POST("post/reaction")
	Call<ResponseBody> saveReaction(@Body Reaction reaction);

	@POST("chat")
	Call<ResponseBody> saveChat(@Body Chat chat);

	@GET("chat/messages/{userIdA}/{userIdB}")
	Call<List<Message>> getUserMessages(@Path("userIdA") Integer userIdA,
	                                    @Path("userIdB") Integer userIdB);

	@POST("chat/message")
	Call<ResponseBody> saveMessage(@Body Message message);

	@GET("chat/users/{userId}")
	Call<List<User>> getChatUsers(@Path("userId") Integer userId);

}
