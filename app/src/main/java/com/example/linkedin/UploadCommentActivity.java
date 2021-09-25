package com.example.linkedin;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.MutableLiveData;

import com.example.linkedin.Model.Comment;
import com.example.linkedin.Model.Post;
import com.example.linkedin.ViewModel.PostViewModel;





public class UploadCommentActivity extends AppCompatActivity {
    Button UploadComment;
    EditText textContent;
    Integer postId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_upload_comment);
        textContent = findViewById(R.id.toUploadText);
        postId = (Integer) getIntent().getSerializableExtra("postId");
    }

    public void onClickUploadCommentButton(View view) {
        PostViewModel postViewModel = new PostViewModel();

        //textContent.getText().toString()
        MutableLiveData<String> mutableLiveDataUpdateUser =
                postViewModel.saveComment (new Comment(textContent.getText().toString(), getMyUserId(),
                        postId));

        mutableLiveDataUpdateUser.observeForever( response -> {
            if (response.equals("NOK")) {
                System.out.println("failed to update");
                Toast.makeText(this, "failed to update",
                        Toast.LENGTH_SHORT).show();
                return;
            }
            Intent intent = new Intent(this, HomePageActivity.class);
            startActivity(intent);
        });
    }

    public void saveJWT(String userJWT) {
        SharedPreferences sharedPref =
                getSharedPreferences(String.valueOf(R.string.preference_file),
                        Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPref.edit();
        editor.putString(String.valueOf(R.string.JWT), userJWT);
        editor.apply();
    }

    private Integer getMyUserId() {

        SharedPreferences prefs = this.getSharedPreferences(String.valueOf(R.string.preference_file),
                Context.MODE_PRIVATE);
        return prefs.getInt(String.valueOf(R.string.userId), -1);
    }

}