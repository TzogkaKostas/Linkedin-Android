package com.example.linkedin;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.linkedin.Adapter.RecyclerViewPersonalAdapter;
import com.example.linkedin.Model.Certification;
import com.example.linkedin.Model.Education;
import com.example.linkedin.Model.Experience;
import com.example.linkedin.Model.PersonalItem;
import com.example.linkedin.Model.User;
import com.example.linkedin.ViewModel.CertificationViewModel;
import com.example.linkedin.ViewModel.EducationViewModel;
import com.example.linkedin.ViewModel.ExperienceViewModel;
import com.example.linkedin.ViewModel.UserViewModel;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

public class PersonalActivity extends AppCompatActivity {

	private RecyclerView recyclerView;
	private RecyclerViewPersonalAdapter recyclerViewPersonalItemAdapter;
	private List<PersonalItem> personalItems;
	private Integer personalUserId;
	private User user;

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_personal);
		personalItems = new ArrayList<>();
		recyclerView = findViewById(R.id.personalRecycleView);

		personalUserId = (Integer) getIntent().getSerializableExtra("userId");

		System.out.println("person:" + personalUserId);

		requestUser(personalUserId);
	}

	private void preparePersonalPage() {
		preparePersonalItems();
	}

	private void prepareRecycleView(Boolean isConnected) {
		recyclerViewPersonalItemAdapter =
				new RecyclerViewPersonalAdapter(personalItems, this.user, isConnected, this);
		recyclerView.setHasFixedSize(true);
		RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(getApplicationContext());
		recyclerView.setLayoutManager(layoutManager);
		recyclerView.setItemAnimator(new DefaultItemAnimator());
		recyclerView.setAdapter(recyclerViewPersonalItemAdapter);

		recyclerViewPersonalItemAdapter.notifyDataSetChanged();
	}

	private void preparePersonalItems(){
		PersonalItem personalItem = new PersonalItem();
		personalItems.add(personalItem);

		prepareExperiences();
	}

	private void prepareExperiences() {
		ExperienceViewModel experienceViewModel = new ExperienceViewModel();

		MutableLiveData<List<Experience>> mutableLiveData =
				experienceViewModel.getExperiences(personalUserId);

		mutableLiveData.observeForever( experiences -> {
			personalItems.add(new PersonalItem("Experience"));

			if (experiences == null)
				return;

			for (Experience experience : experiences) {
				personalItems.add(new PersonalItem(experience));
			}

			prepareEducations();
		});
	}

	private void prepareEducations() {
		EducationViewModel educationViewModel = new EducationViewModel();

		MutableLiveData<List<Education>> mutableLiveData =
				educationViewModel.getEducations(personalUserId);

		mutableLiveData.observeForever( educations -> {
			personalItems.add(new PersonalItem("Education"));

			if (educations == null)
				return;

			for (Education education : educations) {
				personalItems.add(new PersonalItem(education));
			}

			prepareCertifications();
		});
	}

	private void prepareCertifications() {
		CertificationViewModel certificationViewModel = new CertificationViewModel();

		MutableLiveData<List<Certification>> mutableLiveData =
				certificationViewModel.getCertifications(personalUserId);

		mutableLiveData.observeForever( certifications -> {
			personalItems.add(new PersonalItem("Certification"));

			if (certifications == null)
				return;

			for (Certification certification : certifications) {
				personalItems.add(new PersonalItem(certification));
			}

			FindIfIsConnected();
		});
	}

	@Override
	protected void onActivityResult(int requestCode, int resultCode, Intent imageReturnedIntent) {
		super.onActivityResult(requestCode, resultCode, imageReturnedIntent);

		switch(requestCode) {
			case 0:
			case 1:
				if(resultCode == RESULT_OK) {
					File file = new File(getRealPathFromURI(imageReturnedIntent.getData()));

					RequestBody requestFile =
							RequestBody.create(MediaType.parse("multipart/form-data"), file);

					MultipartBody.Part multipartBody =
							MultipartBody.Part.createFormData("imageFile", file.getName(),
									requestFile);

					UserViewModel userViewModel = new UserViewModel();
					userViewModel.saveUserImage(getMyUserId(), multipartBody);

					Intent intent = new Intent(this, HomePageActivity.class);
					startActivity(intent);
				}

				break;
		}
	}

	private String getRealPathFromURI(Uri contentURI) {
		String result;
		Cursor cursor = getContentResolver().query(contentURI, null, null,
				null, null);
		if (cursor == null) { // Source is Dropbox or other similar local file path
			result = contentURI.getPath();
		} else {
			cursor.moveToFirst();
			int idx = cursor.getColumnIndex(MediaStore.Images.ImageColumns.DATA);
			result = cursor.getString(idx);
			cursor.close();
		}

		System.out.println(result);

		return result;
	}

	public void requestUser(Integer userId) {
		UserViewModel userViewModel = new UserViewModel();

		MutableLiveData<User> mutableLiveDataUser =
				userViewModel.getUser(userId);

		mutableLiveDataUser.observeForever( user -> {
			if (user == null) {
				System.out.println("personal - Didn't retrieve user");
				Toast.makeText(this, "Internal error", Toast.LENGTH_SHORT).show();
				return;
			}
			this.user = user;
			preparePersonalPage();
		});
	}

	private Integer getMyUserId() {

		SharedPreferences prefs = this.getSharedPreferences(String.valueOf(R.string.preference_file),
						Context.MODE_PRIVATE);
		return prefs.getInt(String.valueOf(R.string.userId), -1);
	}

	private void FindIfIsConnected() {
		UserViewModel userViewModel = new UserViewModel();

		MutableLiveData<Boolean> mutableLiveData =
				userViewModel.isConnected(getMyUserId(), personalUserId);

		mutableLiveData.observeForever( isConnected -> {
			System.out.println("isConnected:" + isConnected);
			prepareRecycleView(isConnected);
		});
	}

}