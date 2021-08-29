package com.example.linkedin.Model;

public class Certification {
    private String name;
    private String organization;
    private String issueDate;
    private String expirationDate;
    private boolean scope;
    private Integer userId;

    public Certification(String name, String organization, String issueDate, String expirationDate,
                         boolean scope, Integer userId) {
        this.name = name;
        this.organization = organization;
        this.issueDate = issueDate;
        this.expirationDate = expirationDate;
        this.scope = scope;
        this.userId = userId;
    }

    public Certification() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getOrganization() {
        return organization;
    }

    public void setOrganization(String organization) {
        this.organization = organization;
    }

    public String getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(String issueDate) {
        this.issueDate = issueDate;
    }

    public String getExpirationDate() {
        return expirationDate;
    }

    public void setExpirationDate(String expirationDate) {
        this.expirationDate = expirationDate;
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
        return "CertificationDto{" +
                "name='" + name + '\'' +
                ", organization='" + organization + '\'' +
                ", issueDate='" + issueDate + '\'' +
                ", expirationDate='" + expirationDate + '\'' +
                ", scope=" + scope +
                ", userId=" + userId +
                '}';
    }
}
