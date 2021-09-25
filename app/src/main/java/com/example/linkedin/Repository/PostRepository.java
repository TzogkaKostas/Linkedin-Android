package com.example.linkedin.Repository;


import androidx.lifecycle.MutableLiveData;

import com.example.linkedin.Model.Comment;
import com.example.linkedin.Model.Job;
import com.example.linkedin.Model.Post;
import com.example.linkedin.Model.Reaction;
import com.example.linkedin.Model.User;
import com.example.linkedin.RestAPI.RestApi;
import com.example.linkedin.RestAPI.RestClient;

import java.util.List;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.HttpException;
import retrofit2.Response;

public class PostRepository {
    MutableLiveData<String> mutableLiveResponse;
    MutableLiveData<List<Comment>> comments;
    MutableLiveData<List<User>> users;

    public PostRepository() {
        mutableLiveResponse = new MutableLiveData<>();
        comments = new MutableLiveData<>();
        users = new MutableLiveData<>();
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


    public MutableLiveData<List<Post>> getPosts(Integer userId) {
        MutableLiveData<List<Post>> posts= new MutableLiveData<>();;

        RestApi apiService = RestClient.getClient().create(RestApi.class);

        apiService.getPosts(userId).enqueue(new Callback<List<Post>>() {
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

    public MutableLiveData<List<Comment>> getComments(Integer postId) {

        RestApi apiService = RestClient.getClient().create(RestApi.class);

        apiService.getComments(postId).enqueue(new Callback<List<Comment>>() {
            @Override
            public void onResponse(Call<List<Comment>> call, Response<List<Comment>> response) {
                System.out.println("on success");
                comments.setValue(response.body());
            }

            @Override
            public void onFailure(Call<List<Comment>> call, Throwable t) {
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

        return comments;
    }

    public MutableLiveData<List<User>> getReactions(Integer postId) {

        RestApi apiService = RestClient.getClient().create(RestApi.class);

        apiService.getReactionUsers(postId).enqueue(new Callback<List<User>>() {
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

    public MutableLiveData<String> saveComment(Comment comment) {

        RestApi apiService = RestClient.getClient().create(RestApi.class);
        apiService.saveComment(comment).enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                if (response.isSuccessful()) {
                    mutableLiveResponse.setValue("OK");
                }
                else {
                    mutableLiveResponse.setValue("NOK");
                }
                System.out.println(response.message());
            }
            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                if (t instanceof HttpException) {
                    HttpException response = (HttpException)t;
                    System.out.println(response.message());
                }
            }
        });
        return mutableLiveResponse;
    };

    public MutableLiveData<String> saveReaction(Reaction reaction) {

        RestApi apiService = RestClient.getClient().create(RestApi.class);
        apiService.saveReaction(reaction).enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                if (response.isSuccessful()) {
                    mutableLiveResponse.setValue("OK");
                }
                else {
                    mutableLiveResponse.setValue("NOK");
                }
                System.out.println(response.message());
            }
            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                if (t instanceof HttpException) {
                    HttpException response = (HttpException)t;
                    System.out.println(response.message());
                }
            }
        });
        return mutableLiveResponse;
    };

}