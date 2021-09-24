package com.example.linkedin.Adapter;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;

import com.example.linkedin.AddJobItemActivity;
import com.example.linkedin.ApplicationActivity;
import com.example.linkedin.JobActivity;
import com.example.linkedin.Model.Application;
import com.example.linkedin.Model.Job;
import com.example.linkedin.R;
import com.example.linkedin.ViewModel.JobViewModel;

import java.io.Serializable;
import java.util.List;

public class RecyclerViewJobAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
	private static final int TYPE_HEADER = 0;
	private static final int TYPE_JOB = 1;
	private JobActivity jobActivity;
	private List<Job> personalJobs;
	private boolean areMyJobs;

	public RecyclerViewJobAdapter(List<Job> personalJobs, boolean areMyJobs, JobActivity jobActivity) {
		this.personalJobs = personalJobs;
		this.jobActivity = jobActivity;
		this.areMyJobs = areMyJobs;
	}

	@Override
	public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

		LayoutInflater inflater = LayoutInflater.from(parent.getContext());
		if (viewType == TYPE_HEADER) {
			View v = inflater.inflate(R.layout.activity_job_header, parent, false);
			return new RecyclerViewJobAdapter.JobHeaderViewHolder(v);
		} else {
			View v = inflater.inflate(R.layout.activity_job_item, parent, false);
			return new RecyclerViewJobAdapter.JobItemViewHolder(v);
		}
	}

	@Override
	public void onBindViewHolder(RecyclerView.ViewHolder holder,
	                             final int position) {

		if (holder instanceof RecyclerViewJobAdapter.JobHeaderViewHolder) {
			RecyclerViewJobAdapter.JobHeaderViewHolder jobHeaderViewHolder =
					(RecyclerViewJobAdapter.JobHeaderViewHolder) holder;
			jobHeaderViewHolder.addButton.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View view) {
					Intent intent = new Intent(view.getContext(), AddJobItemActivity.class);
					view.getContext().startActivity(intent);
				}
			});

			if (areMyJobs) {
				jobHeaderViewHolder.constraintLayout.removeView(
						jobHeaderViewHolder.constraintLayout.findViewById(R.id.jobHeaderViewButton));
				return;
			}

			jobHeaderViewHolder.viewButton.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View view) {
					Intent intent = new Intent(view.getContext(), JobActivity.class);
					intent.putExtra("areMyJobs", (Serializable) true);
					view.getContext().startActivity(intent);
				}
			});
			return;
		}

		final Job job = personalJobs.get(position);

		if (holder instanceof RecyclerViewJobAdapter.JobItemViewHolder) {
			RecyclerViewJobAdapter.JobItemViewHolder jobItemViewHolder =
					(RecyclerViewJobAdapter.JobItemViewHolder) holder;

			System.out.println("job" + job);

			jobItemViewHolder.title.setText(job.getTitle());
			jobItemViewHolder.company.setText(job.getCompany() + ", " + job.getLocation());

			if (areMyJobs) {
				jobItemViewHolder.constraintLayout.setOnClickListener(new View.OnClickListener() {
					@Override
					public void onClick(View view) {
						Intent intent = new Intent(view.getContext(), ApplicationActivity.class);
						intent.putExtra("jobId", (Serializable) job.getJobId());
						view.getContext().startActivity(intent);
					}
				});
			}

			if (areMyJobs) {
				jobItemViewHolder.constraintLayout.removeView(
						jobItemViewHolder.constraintLayout.findViewById(R.id.jobApplyButton));
				return;
			}


			jobItemViewHolder.applyButton.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View view) {
					jobApply(job.getJobId());
				}
			});
		}
	}

	@Override
	public int getItemCount() {
		return personalJobs.size();
	}

	@Override
	public int getItemViewType(int position) {
		return position > 0 ? TYPE_JOB : TYPE_HEADER;
	}

	private void jobApply(Integer jobId) {
		JobViewModel jobViewModel = new JobViewModel();

		MutableLiveData<String> saveResponse =
				jobViewModel.saveApplication(new Application(getMyUserId(), jobId));

		saveResponse.observeForever( response -> {
			if (response.equals("OK")) {
				System.out.println("apply successfully!");
				Toast.makeText(jobActivity, "apply successfully", Toast.LENGTH_LONG).show();
			}
			else {
				System.out.println("apply failed");
				Toast.makeText(jobActivity, "apply failed...", Toast.LENGTH_LONG).show();
			}
		});
	}

	class JobHeaderViewHolder extends RecyclerView.ViewHolder{

		public Button addButton;
		public Button viewButton;
		public ConstraintLayout constraintLayout;

		public JobHeaderViewHolder(View itemView) {
			super(itemView);
			addButton = itemView.findViewById(R.id.jobHeaderAddButton);
			viewButton = itemView.findViewById(R.id.jobHeaderViewButton);
			constraintLayout = itemView.findViewById(R.id.jobHeaderConstrainLayout);
		}
	}

	public class JobItemViewHolder extends RecyclerView.ViewHolder{

		public TextView title;
		public TextView company;
		public Button applyButton;
		public ConstraintLayout constraintLayout;

		public JobItemViewHolder(View itemView) {
			super(itemView);
			title = itemView.findViewById(R.id.jobTitle);
			company = itemView.findViewById(R.id.jobCompany);
			applyButton = itemView.findViewById(R.id.jobApplyButton);
			constraintLayout = itemView.findViewById(R.id.jobItemConstrainLayout);
		}
	}

	private Integer getMyUserId() {


		SharedPreferences prefs =
				jobActivity.getSharedPreferences(String.valueOf(R.string.preference_file),
						Context.MODE_PRIVATE);
		return prefs.getInt(String.valueOf(R.string.userId), -1);
	}

}
