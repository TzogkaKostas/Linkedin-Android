package com.example.linkedin;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.linkedin.Adapter.RecyclerViewPersonalAdapter;
import com.example.linkedin.Model.Certification;
import com.example.linkedin.Model.Education;
import com.example.linkedin.Model.Experience;
import com.example.linkedin.Model.PersonalItem;
import com.example.linkedin.Model.User;

import java.util.ArrayList;
import java.util.List;

public class PersonalActivity extends AppCompatActivity {

	private RecyclerView recyclerView;
	private RecyclerViewPersonalAdapter recyclerViewPersonalItemAdapter;
	private List<PersonalItem> personalItems;

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_personal);
		personalItems = new ArrayList<>();
		recyclerView = (RecyclerView)findViewById(R.id.recycleView);

		recyclerViewPersonalItemAdapter =
				new RecyclerViewPersonalAdapter(personalItems,
						new User("kostas", "tzogka",
								"engineer", "mellon", 4));
		recyclerView.setHasFixedSize(true);
		RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(getApplicationContext());
		recyclerView.setLayoutManager(layoutManager);
		recyclerView.setItemAnimator(new DefaultItemAnimator());
		recyclerView.setAdapter(recyclerViewPersonalItemAdapter);

		prepareItems();
	}

	private void prepareItems(){

		PersonalItem personalItem = new PersonalItem();
		personalItems.add(personalItem);

		personalItem = new PersonalItem("Experience");
		personalItems.add(personalItem);

		for(int i = 0; i < 5; i++) {
			personalItem = new PersonalItem(new Experience("exp" + i,
					"org" + i, "11", "12"));
			personalItems.add(personalItem);
		}

		personalItem = new PersonalItem("Education");
		personalItems.add(personalItem);

		for(int i = 0; i < 5; i++) {
			personalItem = new PersonalItem(new Education("educ" + i,
					"org" + i, "f1" + i, "21", "22"));
			personalItems.add(personalItem);
		}

		personalItem = new PersonalItem("Certification");
		personalItems.add(personalItem);

		for(int i = 0; i < 5; i++) {
			personalItem = new PersonalItem(new Certification("cert" + i,
					"org" + i, "31", "32"));
			personalItems.add(personalItem);
		}

		recyclerViewPersonalItemAdapter.notifyDataSetChanged();
	}
}