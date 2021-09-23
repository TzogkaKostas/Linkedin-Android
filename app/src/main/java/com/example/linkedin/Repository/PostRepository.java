package com.example.linkedin.Repository;


import androidx.lifecycle.MutableLiveData;

import com.example.linkedin.Model.Post;
import com.example.linkedin.RestAPI.RestApi;
import com.example.linkedin.RestAPI.RestClient;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.HttpException;
import retrofit2.Response;

public class PostRepository {
    MutableLiveData<String> mutableLiveResponse;

    public PostRepository() {
        mutableLiveResponse = new MutableLiveData<>();
    }

    public MutableLiveData<String> savePost(Post post) {

        RestApi apiService = RestClient.getClient().create(RestApi.class);
        apiService.savePost(post).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    mutableLiveResponse.setValue("OK");
                }
                else {
                    mutableLiveResponse.setValue("NOK");
                }
                System.out.println(response.message());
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
    };


    public MutableLiveData<List<Post>> getPosts() {
        MutableLiveData<List<Post>> posts= new MutableLiveData<>();;

        RestApi apiService = RestClient.getClient().create(RestApi.class);

        apiService.getPosts().enqueue(new Callback<List<Post>>() {
            @Override
            public void onResponse(Call<List<Post>> call, Response<List<Post>> response) {
                System.out.println("on success");
                posts.setValue(response.body());
            }

            @Override
            public void onFailure(Call<List<Post>> call, Throwable t) {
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

        return posts;
    }


}