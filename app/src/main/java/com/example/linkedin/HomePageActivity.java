package com.example.linkedin;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.MutableLiveData;

import com.example.linkedin.Model.Post;
import com.example.linkedin.ViewModel.PostViewModel;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import static android.widget.Toast.LENGTH_SHORT;
import static com.example.linkedin.R.layout;
import static com.example.linkedin.R.string;

public class HomePageActivity extends AppCompatActivity implements PopupMenu.OnMenuItemClickListener {

    private List<Post> personalPosts;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(layout.activity_home_page);

        SharedPreferences prefs =
                this.getSharedPreferences(String.valueOf(string.preference_file),
                        Context.MODE_PRIVATE);
        String JWT = prefs.getString(String.valueOf(string.JWT), null);
        System.out.println(JWT);
        personalPosts = new ArrayList<>();
        preparePosts();
    }

    // handle bottom bar button activities:
    public void onClickHomePage(View view) {
        Intent intent = new Intent(this, HomePageActivity.class);
        startActivity(intent);
    };

    public void onClickPostMessage(View view) {
        Intent intent = new Intent(this, UploadArticleActivity.class);
        startActivity(intent);
    };

    public void onClickNetwork(View view) {
        Intent intent = new Intent(this, NetworkActivity.class);
        startActivity(intent);
    };

    public void onClickAds(View view) {
        Intent intent = new Intent(this, JobActivity.class);
        startActivity(intent);

    };

    public void onClickNews(View view) {
        Intent intent = new Intent(this, NotificationActivity.class);
        intent.putExtra("userId", (Serializable) getMyUserId());
        startActivity(intent);
    };
    // Set up upper bar:
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.toolbar_items_home_page, menu);
        return super.onCreateOptionsMenu(menu);
        //return true;
    }
    // handle upper bar button activities:
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.profile) {
            // do something here
            View btn = findViewById(R.id.profile);
            btn.setOnClickListener(new View.OnClickListener() {
                //@Override
                public void onClick(View v) {
                    PopupMenu popup = new PopupMenu(HomePageActivity.this, v, Gravity.BOTTOM);
                    popup.setOnMenuItemClickListener(HomePageActivity.this);
                    popup.inflate(R.menu.profile_settings);
                    popup.show();
                }
            });
        }
        if (id == R.id.chats) {
            Intent intent = new Intent(this, NetworkActivity.class);
            intent.putExtra("chat", (Serializable) true);
            startActivity(intent);
        }

        if (id == R.id.search) {
            Intent intent = new Intent(this, MainActivity.class);
            startActivity(intent);
        }

        return super.onOptionsItemSelected(item);
    }
    @Override
    public boolean onMenuItemClick(MenuItem item) {
        //toast.setGravity(Gravity.LEFT, 0, 0);
        switch (item.getItemId()) {
            case R.id.personal_data_item:
                Intent personalDataIntent = new Intent(this, PersonalActivity.class);
                personalDataIntent.putExtra("userId", (Serializable) getMyUserId());
                startActivity(personalDataIntent);
                return true;
            case R.id.settings_item:
                Intent settingsIntent = new Intent(this, SettingsActivity.class);
                startActivity(settingsIntent);
                return true;
            default:
                return false;
        }
    }
    //set up posts on home page
    private void preparePosts() {
        PostViewModel postViewModel = new PostViewModel();
        MutableLiveData<List<Post>> mutableLiveData;
        mutableLiveData = postViewModel.getPosts();
        mutableLiveData.observeForever( posts -> {
            personalPosts.add(new Post());
            if (posts == null) {
                System.out.println("xxx");
                return;
            }
            int number_of_posts=0;
            for (Post post : posts) {
                System.out.println(post);
                personalPosts.add(post);
                number_of_posts=number_of_posts+1;
            }

            LinearLayout llMain = findViewById(R.id.rlMain);
            final int N = number_of_posts; // total number of textviews to add
            final TextView[] myTextViews = new TextView[N]; // create an empty array;
            for (int i = 0; i < N; i++) {
                // create a new textview and a new button
                final TextView rowTextView = new TextView(this);
                final Button rowButton = new Button(this);
                final Button rowButton2 = new Button(this);
                final Button rowButton3 = new Button(this);
                // set properties
                rowTextView.setText(personalPosts.get(i).getTextContent());
                rowTextView.setTextSize(25);
                rowButton.setText("react");
                rowButton.setTextColor(Color.WHITE);
                rowButton2.setText("see comments");
                rowButton2.setTextColor(Color.WHITE);
                rowButton3.setText("comment");
                rowButton3.setTextColor(Color.WHITE);
                // add the textview and button to the linearlayout
                llMain.addView(rowTextView);
                llMain.addView(rowButton);
                llMain.addView(rowButton2);
                llMain.addView(rowButton3);
                // save a reference to the textview for later
                myTextViews[i] = rowTextView;
                //set up OnClickListener
                rowButton.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        System.out.println("users that reacted");
                    }
                });
                rowButton2.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        System.out.println("comments");
                    }
                });
                rowButton3.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        System.out.println("add new comment");
                    }
                });
            }

        });
    }

    private Integer getMyUserId() {

		SharedPreferences prefs = this.getSharedPreferences(String.valueOf(R.string.preference_file),
						Context.MODE_PRIVATE);
		return prefs.getInt(String.valueOf(R.string.userId), -1);
    }

}
