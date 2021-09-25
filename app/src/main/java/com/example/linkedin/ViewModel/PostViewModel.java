package com.example.linkedin.ViewModel;


import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.linkedin.Model.Comment;
import com.example.linkedin.Model.Post;
import com.example.linkedin.Model.Reaction;
import com.example.linkedin.Model.User;
import com.example.linkedin.Repository.PostRepository;

import java.util.List;


public class PostViewModel extends ViewModel {

    private PostRepository postRepository;
    private MutableLiveData<String> mutableLiveData;
    private MutableLiveData<List<Post>> posts;
    private MutableLiveData<List<Comment>> comments;
    private MutableLiveData<List<User>> reactions;

    public PostViewModel() {
        postRepository = new PostRepository();
    }

    public MutableLiveData<String> savePost(Post post) {
        mutableLiveData = postRepository.savePost(post);

        return mutableLiveData;
    }

    public MutableLiveData<List<Post>> getPosts(Integer userId) {
        posts = postRepository.getPosts(userId);
        return posts;
    }

    public MutableLiveData<List<Comment>> getComments(Integer postId) {
        comments = postRepository.getComments(postId);
        return comments;
    }

    public MutableLiveData<List<User>> getReactions(Integer postId) {
        reactions = postRepository.getReactions(postId);
        return reactions;
    }

    public MutableLiveData<String> saveComment(Comment comment) {
        mutableLiveData = postRepository.saveComment(comment);

        return mutableLiveData;
    }

    public MutableLiveData<String> saveReaction(Reaction reaction) {
        mutableLiveData = postRepository.saveReaction(reaction);

        return mutableLiveData;
    }


}