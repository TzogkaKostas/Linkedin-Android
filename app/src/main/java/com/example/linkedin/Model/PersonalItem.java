package com.example.linkedin.Model;

import android.os.Parcelable;

import java.io.Serializable;

public class PersonalItem implements Serializable {
	public static final int profileType = 0;
	public static final int headerType = 1;
	public static final int experienceType = 2;
	public static final int educationType = 3;
	public static final int certificationType = 4;

	@Override
	public String toString() {
		return "PersonalItem{" +
				"certification=" + certification +
				", education=" + education +
				", experience=" + experience +
				", header='" + header + '\'' +
				", itemType=" + itemType +
				'}';
	}

	Certification certification;
	Education education;
	Experience experience;
	String header;
	Integer itemType;

	public void setHeader(String header) {
		this.header = header;
	}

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

	public Certification getCertification() {
		return certification;
	}

	public void setCertification(Certification certification) {
		this.certification = certification;
	}

	public Education getEducation() {
		return education;
	}

	public void setEducation(Education education) {
		this.education = education;
	}

	public Experience getExperience() {
		return experience;
	}

	public void setExperience(Experience experience) {
		this.experience = experience;
	}

	public PersonalItem() {
		this.itemType = profileType;
	}

	public PersonalItem(Integer userId, Integer itemType) {
		switch (itemType) {
			case experienceType:
				experience = new Experience(userId);
				break;
			case educationType:
				education = new Education(userId);
				break;
			case certificationType:
				certification = new Certification(userId);
				break;
		}
		this.itemType = itemType;
	}

	public PersonalItem(Integer personalItemId, Integer userId, Integer itemType) {
		switch (itemType) {
			case experienceType:
				experience = new Experience(personalItemId, userId);
				break;
			case educationType:
				education = new Education(personalItemId, userId);
				break;
			case certificationType:
				certification = new Certification(personalItemId, userId);
				break;
		}
		this.itemType = itemType;
	}


	public Integer getItemType() {
		return itemType;
	}

	public String getItemTypeAsString() {
		switch (itemType) {
			case experienceType:
				return "Experience";
			case educationType:
				return "Education";
			case certificationType:
				return "Certification";
			default:
				return "";
		}
	}

	public Integer getItemHeaderAsType() {
		switch (header) {
			case "Experience":
				return experienceType;
			case "Education":
				return educationType;
			case "Certification":
				return certificationType;
		}

		return -1;
	}

	public String getItemFieldAsString() {
		switch (header) {
			case "Experience":
				return "Title";
			case "Education":
				return "School";
			case "Certification":
				return "Name";
		}

		return "";
	}

	public String getItemField2AsString() {
		switch (header) {
			case "Experience":
				return "Company";
			case "Education":
				return "Degree";
			case "Certification":
				return "Organization";
		}

		return "";
	}

	public void setItemType(Integer itemType) {
		this.itemType = itemType;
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

	public Integer getUserId() {
		switch (itemType) {
			case experienceType:
				return experience.getUserId();
			case educationType:
				return education.getUserId();
			case certificationType:
				return certification.getUserId();
		}
		return -1;
	}

	public Integer getPersonItemId() {
		switch (itemType) {
			case experienceType:
				return experience.getExperienceId();
			case educationType:
				return education.getEducationId();
			case certificationType:
				return certification.getCertificationId();
		}
		return -1;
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
				return education.getDegree();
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

	public void setField(String field) {
		switch (itemType) {
			case experienceType:
				experience.setTitle(field);
				return;
			case educationType:
				education.setSchool(field);
				return;
			case certificationType:
				certification.setName(field);
				return;
		}
	}

	public void setField2(String field2) {
		switch (itemType) {
			case experienceType:
				experience.setCompany(field2);
				return;
			case educationType:
				education.setDegree(field2);
				return;
			case certificationType:
				certification.setOrganization(field2);
				return;
		}
	}

	public void setStartDate(String startDate) {
		switch (itemType) {
			case experienceType:
				experience.setStartDate(startDate);
				return;
			case educationType:
				education.setStartDate(startDate);
				return;
			case certificationType:
				certification.setIssueDate(startDate);
				return;
		}
	}

	public void setEndDate(String endDate) {
		switch (itemType) {
			case experienceType:
				experience.setEndDate(endDate);
				return;
			case educationType:
				education.setEndDate(endDate);
				return;
			case certificationType:
				certification.setExpirationDate(endDate);
				return;
		}
	}

}
