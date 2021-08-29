package com.example.linkedin.ViewModel;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.linkedin.Model.Certification;
import com.example.linkedin.Repository.CertificationRepository;

public class EducationViewModel extends ViewModel {

	private CertificationRepository certificationRepository;
	private MutableLiveData<Certification> mutableLiveData;

	public EducationViewModel(){
		certificationRepository = new CertificationRepository();
	}

	public Certification getCertification() {
//		if (mutableLiveData == null)
		{
			return certificationRepository.requestCertification();
//			mutableLiveData.setValue(certificationRepository.requestCertification());
		}

//		return mutableLiveData;
	}

}
