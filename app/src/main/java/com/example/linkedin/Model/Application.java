package com.example.linkedin.Model;

public class Application {
	private Integer userId;
	private Integer jobId;

	public Integer getUserId() {
		return userId;
	}

	public void setUserId(Integer userId) {
		this.userId = userId;
	}

	public Integer getJobId() {
		return jobId;
	}

	public void setJobId(Integer jobId) {
		this.jobId = jobId;
	}

	public Application(Integer userId, Integer jobId) {
		this.userId = userId;
		this.jobId = jobId;
	}
}
