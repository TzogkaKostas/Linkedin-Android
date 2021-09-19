package com.example.linkedin.Model;

public class Job {
	private Integer jobId;
	private String title;
	private String location;
	private String company;
	private String jobType;
	private String description;
	private Integer userIdCreator;

	public Integer getJobId() {
		return jobId;
	}

	public void setJobId(Integer jobId) {
		this.jobId = jobId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public String getJobType() {
		return jobType;
	}

	public void setJobType(String jobType) {
		this.jobType = jobType;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Integer getUserIdCreator() {
		return userIdCreator;
	}

	public void setUserIdCreator(Integer userIdCreator) {
		this.userIdCreator = userIdCreator;
	}

	public Job() {
	}

	public Job(String title, String location, String company, Integer userIdCreator) {
		this.title = title;
		this.location = location;
		this.company = company;
		this.userIdCreator = userIdCreator;
	}

	public Job(Integer jobId, String title, String location, String company, String jobType, String description, Integer userIdCreator) {
		this.jobId = jobId;
		this.title = title;
		this.location = location;
		this.company = company;
		this.jobType = jobType;
		this.description = description;
		this.userIdCreator = userIdCreator;
	}

	@Override
	public String toString() {
		return "Job{" +
				"jobId=" + jobId +
				", title='" + title + '\'' +
				", location='" + location + '\'' +
				", company='" + company + '\'' +
				", jobType='" + jobType + '\'' +
				", description='" + description + '\'' +
				", userIdCreator=" + userIdCreator +
				'}';
	}
}
