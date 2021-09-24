package com.example.linkedin.Repository;


import androidx.lifecycle.MutableLiveData;

import com.example.linkedin.Model.Chat;
import com.example.linkedin.Model.Connection;
import com.example.linkedin.Model.Message;
import com.example.linkedin.Model.Request;
import com.example.linkedin.Model.User;
import com.example.linkedin.RestAPI.RestApi;
import com.example.linkedin.RestAPI.RestClient;

import java.io.IOException;
import java.util.List;

import okhttp3.MultipartBody;
import okhttp3.ResponseBody;
import retrofit2.Callback;
import retrofit2.Call;
import retrofit2.HttpException;
import retrofit2.Response;

public class UserRepository {
	MutableLiveData<String> saveResponse;
	MutableLiveData<Chat> chatResponse;
	MutableLiveData<Boolean> isConnectedResponse;
	MutableLiveData<User> userResponse;
	MutableLiveData<ResponseBody> imageResponse;
	MutableLiveData<List<User>> connections;
	MutableLiveData<List<Message>> messages;

	public UserRepository() {
		saveResponse = new MutableLiveData<>();
		userResponse = new MutableLiveData<>();
		chatResponse = new MutableLiveData<>();
		imageResponse = new MutableLiveData<>();
		connections = new MutableLiveData<>();
		messages = new MutableLiveData<>();
		isConnectedResponse = new MutableLiveData<>();
	}

	public MutableLiveData<String> getUserJWT(User user) {

		RestApi apiService = RestClient.getClient().create(RestApi.class);

		apiService.login(user).enqueue(new Callback<Void>() {
			@Override
			public void onResponse(Call<Void> call, Response<Void> response) {
				if (response.isSuccessful() &&
						response.headers().get("Authorization") != null) {
					saveResponse.setValue(response.headers().get("Authorization").
							substring("Bearer ".length()));
				} else {
					saveResponse.setValue("");
				}
			}

			@Override
			public void onFailure(Call<Void> call, Throwable t) {
				if (t instanceof HttpException) {
					HttpException response = (HttpException) t;
					System.out.println(response.message());
				}
			}
		});

		return saveResponse;
	}

	public MutableLiveData<String> signUp(User user) {

		RestApi apiService = RestClient.getClient().create(RestApi.class);

		apiService.signUp(user).enqueue(new Callback<Void>() {
			@Override
			public void onResponse(Call<Void> call, Response<Void> response) {
				if (response.isSuccessful()) {
					saveResponse.setValue("OK");
				} else {
					saveResponse.setValue("NOK");
				}
			}

			@Override
			public void onFailure(Call<Void> call, Throwable t) {
				if (t instanceof HttpException) {
					HttpException response = (HttpException) t;
					System.out.println(response.message());
				}
			}
		});

		return saveResponse;
	}

	public MutableLiveData<User> getUser(String username, String password) {

		RestApi apiService = RestClient.getClient().create(RestApi.class);

		apiService.getUser(username, password).enqueue(new Callback<User>() {
			@Override
			public void onResponse(Call<User> call, Response<User> response) {
				System.out.println("on success getUser" + response.code());
				System.out.println(response.body());
				userResponse.setValue(response.body());
			}

			@Override
			public void onFailure(Call<User> call, Throwable t) {
				System.out.println("on failure");
				if (t.getCause() != null)
					System.out.println("on failure" + t.getCause().toString());

				if (t instanceof HttpException) {
					HttpException response = (HttpException) t;
					int code = response.code();
					System.out.println(response.message());
					System.out.println(code);
				}
			}
		});

		return userResponse;
	}

	public MutableLiveData<String> updateUser(User user) {

		RestApi apiService = RestClient.getClient().create(RestApi.class);
		apiService.updateUser(user).enqueue(new Callback<Void>() {
			@Override
			public void onResponse(Call<Void> call, Response<Void> response) {
				if (response.isSuccessful()) {
					saveResponse.setValue("OK");
				} else {
					saveResponse.setValue("NOK");
				}
				System.out.println(response.message());
			}

			@Override
			public void onFailure(Call<Void> call, Throwable t) {
				if (t instanceof HttpException) {
					HttpException response = (HttpException) t;
					System.out.println(response.message());
				}
			}
		});
		return saveResponse;
	}

	;

	public MutableLiveData<User> getUser(Integer userId) {

		RestApi apiService = RestClient.getClient().create(RestApi.class);

		System.out.println("user for get:" + userId);

		apiService.getUser(userId).enqueue(new Callback<User>() {
			@Override
			public void onResponse(Call<User> call, Response<User> response) {
				System.out.println("on success getUser" + response.code());
				System.out.println(response.body());
				userResponse.setValue(response.body());
			}

			@Override
			public void onFailure(Call<User> call, Throwable t) {
				System.out.println("on failure");
				if (t.getCause() != null)
					System.out.println("on failure" + t.getCause().toString());

				if (t instanceof HttpException) {
					HttpException response = (HttpException) t;
					int code = response.code();
					System.out.println(response.message());
					System.out.println(code);
				}
			}
		});

		return userResponse;
	}

	public MutableLiveData<ResponseBody> saveUserImage(Integer userId, MultipartBody.Part part) {

		RestApi apiService = RestClient.getClient().create(RestApi.class);

		apiService.saveUserImage(userId, part).enqueue(new Callback<ResponseBody>() {
			@Override
			public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
				imageResponse.setValue(response.body());
			}

			@Override
			public void onFailure(Call<ResponseBody> call, Throwable t) {
				System.out.println("failure: " + t.getMessage());
			}
		});

		return imageResponse;
	}

	public MutableLiveData<List<User>> requestConnections(Integer userId) {

		RestApi apiService = RestClient.getClient().create(RestApi.class);

		apiService.getConnections(userId).enqueue(new Callback<List<User>>() {
			@Override
			public void onResponse(Call<List<User>> call, Response<List<User>> response) {
				System.out.println("on success");
				System.out.println(response.body());
				connections.setValue(response.body());
			}

			@Override
			public void onFailure(Call<List<User>> call, Throwable t) {
				System.out.println("on failure");
				if (t.getCause() != null)
					System.out.println("on failure" + t.getCause().toString());

				if (t instanceof HttpException) {
					HttpException response = (HttpException) t;
					int code = response.code();
					System.out.println(response.message());
					System.out.println(code);
				}
			}
		});

		return connections;
	}

	public MutableLiveData<List<User>> searchUsers(String query) {

		RestApi apiService = RestClient.getClient().create(RestApi.class);

		apiService.searchUsers(query).enqueue(new Callback<List<User>>() {
			@Override
			public void onResponse(Call<List<User>> call, Response<List<User>> response) {
				System.out.println("on success");
				System.out.println(response.body());
				connections.setValue(response.body());
			}

			@Override
			public void onFailure(Call<List<User>> call, Throwable t) {
				System.out.println("on failure");
				if (t.getCause() != null)
					System.out.println("on failure" + t.getCause().toString());

				if (t instanceof HttpException) {
					HttpException response = (HttpException) t;
					int code = response.code();
					System.out.println(response.message());
					System.out.println(code);
				}
			}
		});

		return connections;
	}

	public MutableLiveData<Boolean> isConnected(Integer userIdA, Integer userIdB) {

		RestApi apiService = RestClient.getClient().create(RestApi.class);

		apiService.isConnected(userIdA, userIdB).enqueue(new Callback<Boolean>() {
			@Override
			public void onResponse(Call<Boolean> call, Response<Boolean> response) {
				isConnectedResponse.setValue(response.body());
			}

			@Override
			public void onFailure(Call<Boolean> call, Throwable t) {
				if (t instanceof HttpException) {
					HttpException response = (HttpException) t;
					System.out.println(response.message());
				}
			}
		});

		return isConnectedResponse;
	}

	public MutableLiveData<String> connectionRequest(Request request) {

		RestApi apiService = RestClient.getClient().create(RestApi.class);

		apiService.connectionRequest(request).enqueue(new Callback<ResponseBody>() {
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

	public MutableLiveData<String> saveChat(Chat chat) {

		RestApi apiService = RestClient.getClient().create(RestApi.class);

		apiService.saveChat(chat).enqueue(new Callback<ResponseBody>() {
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

	public MutableLiveData<List<Message>> getMessages(Integer userIdA, Integer userIdB) {

		RestApi apiService = RestClient.getClient().create(RestApi.class);

		apiService.getUserMessages(userIdA, userIdB).enqueue(new Callback<List<Message>>() {
			@Override
			public void onResponse(Call<List<Message>> call, Response<List<Message>> response) {
				System.out.println("on success");
				System.out.println(response.body());
				messages.setValue(response.body());
			}

			@Override
			public void onFailure(Call<List<Message>> call, Throwable t) {
				System.out.println("on failure");
				if (t.getCause() != null)
					System.out.println("on failure" + t.getCause().toString());

				if (t instanceof HttpException) {
					HttpException response = (HttpException) t;
					int code = response.code();
					System.out.println(response.message());
					System.out.println(code);
				}
			}
		});

		return messages;
	}

	public MutableLiveData<String> saveMessage(Message message) {

		RestApi apiService = RestClient.getClient().create(RestApi.class);

		apiService.saveMessage(message).enqueue(new Callback<ResponseBody>() {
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

	public MutableLiveData<List<User>> getChatUsers(Integer userId) {

		RestApi apiService = RestClient.getClient().create(RestApi.class);

		apiService.getChatUsers(userId).enqueue(new Callback<List<User>>() {
			@Override
			public void onResponse(Call<List<User>> call, Response<List<User>> response) {
				System.out.println("on success");
				System.out.println(response.body());
				connections.setValue(response.body());
			}

			@Override
			public void onFailure(Call<List<User>> call, Throwable t) {
				System.out.println("on failure");
				if (t.getCause() != null)
					System.out.println("on failure" + t.getCause().toString());

				if (t instanceof HttpException) {
					HttpException response = (HttpException) t;
					int code = response.code();
					System.out.println(response.message());
					System.out.println(code);
				}
			}
		});

		return connections;
	}

	public MutableLiveData<List<User>> getRequests(Integer userId) {

		RestApi apiService = RestClient.getClient().create(RestApi.class);

		apiService.getRequests(userId).enqueue(new Callback<List<User>>() {
			@Override
			public void onResponse(Call<List<User>> call, Response<List<User>> response) {
				System.out.println("on success");
				System.out.println(response.body());
				connections.setValue(response.body());
			}

			@Override
			public void onFailure(Call<List<User>> call, Throwable t) {
				System.out.println("on failure");
				if (t.getCause() != null)
					System.out.println("on failure" + t.getCause().toString());

				if (t instanceof HttpException) {
					HttpException response = (HttpException) t;
					int code = response.code();
					System.out.println(response.message());
					System.out.println(code);
				}
			}
		});

		return connections;
	}

	public MutableLiveData<String> saveConnection(Connection connection) {

		RestApi apiService = RestClient.getClient().create(RestApi.class);

		apiService.saveConnection(connection).enqueue(new Callback<ResponseBody>() {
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

	public MutableLiveData<String> deleteRequest(Request request) {

		RestApi apiService = RestClient.getClient().create(RestApi.class);

		apiService.deleteRequest(request).enqueue(new Callback<ResponseBody>() {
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