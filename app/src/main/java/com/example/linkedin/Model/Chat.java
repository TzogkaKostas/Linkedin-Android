package com.example.linkedin.Model;

public class Chat {
	private Integer chatId;

	private Integer userIdA;

	private Integer userIdB;

	public Chat(Integer userIdA, Integer userIdB) {
		this.userIdA = userIdA;
		this.userIdB = userIdB;
	}

	public Integer getChatId() {
		return chatId;
	}

	public void setChatId(Integer chatId) {
		this.chatId = chatId;
	}

	public Integer getUserIdA() {
		return userIdA;
	}

	public void setUserIdA(Integer userIdA) {
		this.userIdA = userIdA;
	}

	public Integer getUserIdB() {
		return userIdB;
	}

	public void setUserIdB(Integer userIdB) {
		this.userIdB = userIdB;
	}
}
