package com.example.linkedin.RestAPI;

import android.net.Uri;

import com.example.linkedin.Adapter.RecyclerViewNetworkAdapter;
import com.example.linkedin.Adapter.RecyclerViewPersonalAdapter;
import com.squareup.picasso.OkHttp3Downloader;
import com.squareup.picasso.Picasso;

import java.io.IOException;

import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class ImageLoader {

	public static void loadProfileImage(RecyclerViewPersonalAdapter.ProfileViewHolder
			                                    profileViewHolder, Integer userId) {

		//			String imageUri = "https://10.0.2.2:8181/user/" + userId + "/image";
		String imageUri = "http://10.0.2.2:8080/user/" + userId + "/image";

		//NO DEBUG
//		Picasso.get().load(imageUri).into(profileViewHolder.image);

		//DEBUG

//		Picasso.Builder builder = new Picasso.Builder(profileViewHolder.image.getContext()).;
//		builder.listener(new Picasso.Listener()
//		{
//			@Override
//			public void onImageLoadFailed(Picasso picasso, Uri uri, Exception exception)
//			{
//				exception.printStackTrace();
//				System.out.println(uri);
//			}
//		});
//		builder.build().load(imageUri).into(profileViewHolder.image);


		// send jwt token

		OkHttpClient client = new OkHttpClient.Builder()
				.addInterceptor(new Interceptor() {
					@Override
					public Response intercept(Interceptor.Chain chain) throws IOException {
						Request newRequest = chain.request().newBuilder()
								.addHeader("Authorization", "Bearer " + getMyJwt())
								.build();
						return chain.proceed(newRequest);
					}
				})
				.build();

		Picasso.Builder builder = new Picasso.Builder(profileViewHolder.image.getContext());

		builder.listener(new Picasso.Listener()
		{
			@Override
			public void onImageLoadFailed(Picasso picasso, Uri uri, Exception exception)
			{
				exception.printStackTrace();
				System.out.println(uri);
			}
		});

		Picasso picasso = builder.downloader(new OkHttp3Downloader(client))
				.build();

		picasso.load(imageUri).into(profileViewHolder.image);

	}

	public static void loadNetworkUserImage(RecyclerViewNetworkAdapter.NetworkUserViewHolder
			                                        networkUserViewHolder, Integer userId) {

		//			String imageUri = "https://10.0.2.2:8181/user/image/1";
		String imageUri = "http://10.0.2.2:8080/user/" + userId + "/image";

		//NO DEBUG
//		Picasso.get().load(imageUri).into(profileViewHolder.image);

		//DEBUG

//		Picasso.Builder builder = new Picasso.Builder(profileViewHolder.image.getContext()).;
//		builder.listener(new Picasso.Listener()
//		{
//			@Override
//			public void onImageLoadFailed(Picasso picasso, Uri uri, Exception exception)
//			{
//				exception.printStackTrace();
//				System.out.println(uri);
//			}
//		});
//		builder.build().load(imageUri).into(profileViewHolder.image);


		// send jwt token

		OkHttpClient client = new OkHttpClient.Builder()
				.addInterceptor(new Interceptor() {
					@Override
					public Response intercept(Interceptor.Chain chain) throws IOException {
						Request newRequest = chain.request().newBuilder()
								.addHeader("Authorization", "Bearer " + getMyJwt())
								.build();
						return chain.proceed(newRequest);
					}
				})
				.build();

		Picasso picasso = new Picasso.Builder(networkUserViewHolder.image.getContext())
				.downloader(new OkHttp3Downloader(client))
				.build();

		picasso.load(imageUri).into(networkUserViewHolder.image);

	}

	public static String getMyJwt() {
		return "eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzUxMiJ9.eyJzdWIiOiJhbGJlcnRvMUBnbWFpbC5jb20iLCJleHAiOjE2MzI5Njg3MTh9.-jy2i6retAWTcY9oBcytiNaLh9JtXpgVVohXTU28TgnwO1V9GB3j1HP1mIL4qrdSokYq8lENxCJMhpjjQ6Jyjw";

//		SharedPreferences prefs =
//				personalActivity.getSharedPreferences(String.valueOf(R.string.preference_file),
//						Context.MODE_PRIVATE);
//		return prefs.getString(String.valueOf(R.string.JWT), "");
	}

}
