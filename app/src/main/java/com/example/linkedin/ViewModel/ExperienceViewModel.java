package com.example.linkedin.ViewModel;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.linkedin.Model.Education;
import com.example.linkedin.Model.Experience;
import com.example.linkedin.Repository.ExperienceRepository;

import java.util.List;

public class ExperienceViewModel extends ViewModel {

	private ExperienceRepository experienceRepository;
	private MutableLiveData<List<Experience>> experiences;
	private MutableLiveData<String> saveResponse;


	public ExperienceViewModel(){
		experienceRepository = new ExperienceRepository();
	}

	public MutableLiveData<List<Experience>>getExperiences(Integer userId) {
		experiences = experienceRepository.requestExperiences(userId);
		return experiences;
	}

	public MutableLiveData<String> saveExperience(Experience experience) {
		saveResponse = experienceRepository.saveExperience(experience);
		return saveResponse;
	}

	public MutableLiveData<String> updateExperience(Experience experience) {
		saveResponse = experienceRepository.updateExperience(experience);
		return saveResponse;
	}

	public MutableLiveData<String> deleteExperience(Integer experienceId) {
		saveResponse = experienceRepository.deleteExperience(experienceId);
		return saveResponse;
	}

}
