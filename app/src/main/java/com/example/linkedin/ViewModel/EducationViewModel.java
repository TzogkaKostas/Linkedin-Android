package com.example.linkedin.ViewModel;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.linkedin.Model.Certification;
import com.example.linkedin.Model.Education;
import com.example.linkedin.Repository.EducationRepository;

import java.util.List;

public class EducationViewModel extends ViewModel {

	private EducationRepository educationRepository;
	private MutableLiveData<List<Education>> educations;
	private MutableLiveData<String> saveResponse;

	public EducationViewModel(){
		educationRepository = new EducationRepository();
	}

	public MutableLiveData<List<Education>> getEducations(Integer usedId) {
		educations = educationRepository.requestEducations(usedId);
		return educations;
	}

	public MutableLiveData<String> saveEducation(Education education) {
		saveResponse = educationRepository.saveEducation(education);
		return saveResponse;
	}

	public MutableLiveData<String> updateEducation(Education education) {
		saveResponse = educationRepository.updateEducation(education);
		return saveResponse;
	}

	public MutableLiveData<String> deleteEducation(Integer educationId) {
		saveResponse = educationRepository.deleteEducation(educationId);
		return saveResponse;
	}

}
