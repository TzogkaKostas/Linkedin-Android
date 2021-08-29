package com.example.linkedin.ViewModel;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.linkedin.Model.Certification;
import com.example.linkedin.Repository.CertificationRepository;

public class CertificationViewModel extends ViewModel {

	private CertificationRepository certificationRepository;
	private MutableLiveData<Certification> mutableLiveData;

	public CertificationViewModel(){

		certificationRepository = new CertificationRepository();
	}

	public MutableLiveData<Certification> getCertification() {
		if (mutableLiveData == null) {
			mutableLiveData = new MutableLiveData<>();
			mutableLiveData.setValue(certificationRepository.requestCertification());
		}

		return mutableLiveData;
	}

}
