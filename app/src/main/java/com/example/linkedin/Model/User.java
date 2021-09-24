package com.example.linkedin.Model;

public class User {
    private Integer userId;
    private String username;
    private String password;
    private String name;
    private String surname;
    private String phoneNumber;
    private String workingPosition;
    private String workingPlace;
    private Integer imageId;

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public Integer getImageId() {
        return imageId;
    }

    public void setImageId(Integer imageId) {
        this.imageId = imageId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getWorkingPosition() {
        return workingPosition;
    }

    public void setWorkingPosition(String workingPosition) {
        this.workingPosition = workingPosition;
    }

    public String getWorkingPlace() {
        return workingPlace;
    }

    public void setWorkingPlace(String workingPlace) {
        this.workingPlace = workingPlace;
    }

    public User() {
    }

    public User(String name, String surname, String workingPosition, String workingPlace) {
        this.name = name;
        this.surname = surname;
        this.workingPosition = workingPosition;
        this.workingPlace = workingPlace;
    }

    public User(String username, String password, String name, String surname, String workingPosition, String workingPlace) {
        this.username = username;
        this.password = password;
        this.name = name;
        this.surname = surname;
        this.workingPosition = workingPosition;
        this.workingPlace = workingPlace;
    }

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public User(String username, String password, String name, String surname, String phoneNumber) {
        this.username = username;
        this.password = password;
        this.name = name;
        this.surname = surname;
        this.phoneNumber = phoneNumber;
    }

    public User(String name, String surname, String workingPosition, String workingPlace, Integer imageId) {
        this.name = name;
        this.surname = surname;
        this.workingPosition = workingPosition;
        this.workingPlace = workingPlace;
        this.imageId = imageId;
    }
    public User(Integer userId, String username, String password) {
        this.userId = userId;
        this.username = username;
        this.password = password;
    }

    @Override
    public String toString() {
        return "User{" +
                "userId=" + userId +
                ", username='" + username + '\'' +
                ", password='" + password + '\'' +
                ", name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", workingPosition='" + workingPosition + '\'' +
                ", workingPlace='" + workingPlace + '\'' +
                ", imageId=" + imageId +
                '}';
    }
}
