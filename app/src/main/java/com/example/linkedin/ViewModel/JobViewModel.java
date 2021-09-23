package com.example.linkedin.ViewModel;

import androidx.lifecycle.MutableLiveData;

import com.example.linkedin.Model.Application;
import com.example.linkedin.Model.Certification;
import com.example.linkedin.Model.Job;
import com.example.linkedin.Model.User;
import com.example.linkedin.Repository.JobRepository;

import java.util.List;

public class JobViewModel {
	private JobRepository jobRepository;
	private MutableLiveData<List<Job>> jobs;
	private MutableLiveData<List<User>> users;
	private MutableLiveData<String> saveResponse;

	public JobViewModel() {
		jobRepository = new JobRepository();
	}

	public MutableLiveData<List<Job>> requestJobs(Integer userId) {
		jobs = jobRepository.requestJobs(userId);
		return jobs;
	}

	public MutableLiveData<String> saveJob(Job job) {
		saveResponse = jobRepository.saveJob(job);
		return saveResponse;
	}

	public MutableLiveData<String> saveApplication(Application application) {
		saveResponse = jobRepository.saveApplication(application);
		return saveResponse;
	}

	public MutableLiveData<List<Job>> requestJobsByCreator(Integer userId) {
		jobs = jobRepository.requestJobsByCreator(userId);
		return jobs;
	}

	public MutableLiveData<List<User>> requestApplications(Integer jobId) {
		users = jobRepository.requestApplications(jobId);
		return users;
	}
}
