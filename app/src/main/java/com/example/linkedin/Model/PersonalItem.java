package com.example.linkedin.Model;

public class PersonalItem {
	public static final int profileType = 0;
	public static final int headerType = 1;
	public static final int experienceType = 2;
	public static final int educationType = 3;
	public static final int certificationType = 4;

	Certification certification;
	Education education;
	Experience experience;
	String header;
	Integer itemType;

	public PersonalItem(Certification certification) {
		this.certification = certification;
		this.itemType = certificationType;
	}

	public PersonalItem(Education education) {
		this.education = education;
		this.itemType = educationType;
	}

	public PersonalItem(Experience experience) {
		this.experience = experience;
		this.itemType = experienceType;
	}

	public PersonalItem(String header) {
		this.header = header;
		this.itemType = headerType;
	}

	public PersonalItem() {
		this.itemType = profileType;
	}

	public boolean isHeaderType() {
		return itemType == headerType;
	}

	public boolean isProfileType() {
		return itemType == profileType;
	}

	public String getHeader()
	{
		return header;
	}

	public String getField() {
		switch (itemType) {
			case experienceType:
				return experience.getCompany();
			case educationType:
				return education.getSchool();
			case certificationType:
				return certification.getName();
			default:
				return "";
		}
	}

	public String getField2() {
		switch (itemType) {
			case experienceType:
				return experience.getTitle();
			case educationType:
				return education.getDegree() + ", " + education.getField();
			case certificationType:
				return certification.getOrganization();
			default:
				return "";
		}
	}

	public String getStartDate() {
		switch (itemType) {
			case experienceType:
				return experience.getStartDate();
			case educationType:
				return education.getStartDate();
			case certificationType:
				return certification.getIssueDate();
			default:
				return "";
		}
	}

	public String getEndDate() {
		switch (itemType) {
			case experienceType:
				return experience.getEndDate();
			case educationType:
				return education.getEndDate();
			case certificationType:
				return certification.getExpirationDate();
			default:
				return "";
		}
	}

}
