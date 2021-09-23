package com.example.linkedin.ViewModel;


import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.linkedin.Model.Post;
import com.example.linkedin.Repository.PostRepository;

import java.util.List;


public class PostViewModel extends ViewModel {

    private PostRepository postRepository;
    private MutableLiveData<String> mutableLiveData;
    private MutableLiveData<List<Post>> posts;

    public PostViewModel() {
        postRepository = new PostRepository();
    }

    public MutableLiveData<String> savePost(Post post) {
        mutableLiveData = postRepository.savePost(post);

        return mutableLiveData;
    }


    public MutableLiveData<List<Post>> getPosts() {
        posts = postRepository.getPosts();
        return posts;
    }


}