package com.example.linkedin.ViewModel;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.linkedin.Model.Certification;
import com.example.linkedin.Repository.CertificationRepository;

import java.util.List;

public class CertificationViewModel extends ViewModel {

	private CertificationRepository certificationRepository;
	private MutableLiveData<List<Certification>> certifications;
	private MutableLiveData<String> saveResponse;

	public CertificationViewModel(){

		certificationRepository = new CertificationRepository();
	}

	public MutableLiveData<List<Certification>> getCertifications(Integer userId) {
		certifications = certificationRepository.requestCertifications(userId);
		return certifications;
	}

	public MutableLiveData<String> saveCertification(Certification certification) {
		saveResponse = certificationRepository.saveCertification(certification);
		return saveResponse;
	}

	public MutableLiveData<String> updateCertification(Certification certification) {
		saveResponse = certificationRepository.updateCertification(certification);
		return saveResponse;
	}

	public MutableLiveData<String> deleteCertification(Integer certificationId) {
		saveResponse = certificationRepository.deleteCertification(certificationId);
		return saveResponse;
	}

}
