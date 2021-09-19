package com.example.linkedin.Model;

public class Request {
	private Integer userFrom;
	private Integer userTo;

	public Request(Integer userFrom, Integer userTo) {
		this.userFrom = userFrom;
		this.userTo = userTo;
	}

	public Integer getUserFrom() {
		return userFrom;
	}

	public void setUserFrom(Integer userFrom) {
		this.userFrom = userFrom;
	}

	public Integer getUserTo() {
		return userTo;
	}

	public void setUserTo(Integer userTo) {
		this.userTo = userTo;
	}

	@Override
	public String toString() {
		return "Request{" +
				"userFrom=" + userFrom +
				", userTo=" + userTo +
				'}';
	}
}
