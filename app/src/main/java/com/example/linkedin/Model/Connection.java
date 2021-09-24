package com.example.linkedin.Model;

public class Connection {
	private Integer userA;
	private Integer userB;

	public Connection(Integer userA, Integer userB) {
		this.userA = userA;
		this.userB = userB;
	}

	public Integer getUserA() {
		return userA;
	}

	public void setUserA(Integer userA) {
		this.userA = userA;
	}

	public Integer getUserB() {
		return userB;
	}

	public void setUserB(Integer userB) {
		this.userB = userB;
	}
}
