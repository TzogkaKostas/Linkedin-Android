package com.example.linkedin.Model;

import java.io.Serializable;

public class Experience implements Serializable {
    private Integer experienceId;
    private String title;
    private String company;
    private String startDate;
    private String endDate;
    private boolean scope;
    private Integer userId;

    public Experience(Integer experienceId, Integer userId) {
        this.experienceId = experienceId;
        this.userId = userId;
    }

    public Experience(Integer userId) {
        this.userId = userId;
    }

    public Experience(String title, String company, String startDate, String endDate) {
        this.title = title;
        this.company = company;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public Integer getExperienceId() {
        return experienceId;
    }

    public void setExperienceId(Integer experienceId) {
        this.experienceId = experienceId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public boolean isScope() {
        return scope;
    }

    public void setScope(boolean scope) {
        this.scope = scope;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    @Override
    public String toString() {
        return "ExperienceDto{" +
                "title='" + title + '\'' +
                ", company='" + company + '\'' +
                ", startDate='" + startDate + '\'' +
                ", endDate='" + endDate + '\'' +
                ", scope=" + scope +
                ", userId=" + userId +
                '}';
    }
}

