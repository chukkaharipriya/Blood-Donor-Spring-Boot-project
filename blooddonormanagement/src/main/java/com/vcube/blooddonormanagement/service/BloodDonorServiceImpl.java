package com.vcube.blooddonormanagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.blooddonormanagement.model.BloodDonor;
import com.vcube.blooddonormanagement.repo.BloodDonorRepo;

//Implementing Business logics in service layer
@Service
public class BloodDonorServiceImpl implements BloodDonorService {
	
	@Autowired
	BloodDonorRepo bloodDonorRepo;

	@Override
	public BloodDonor createDonor(BloodDonor bloodDonor) {
		// TODO Auto-generated method stub
		return bloodDonorRepo.save(bloodDonor);//Insertion
	}

	@Override
	public List<BloodDonor> getAllDonors() {
		return bloodDonorRepo.findAll();//Reading all the rows
		}

	@Override
	public BloodDonor getDonorById(Long donorId) {
		return bloodDonorRepo.findById(donorId).get() ;//REad the donor by id
	}

	@Override
	public List<BloodDonor> getGroup(String group) {
		return bloodDonorRepo.findBybloodGroup(group);
	}

	@Override
	public BloodDonor updateDonor(BloodDonor bloodDonor, Long donorId) {
		BloodDonor bloodDonor1 = getDonorById(donorId);
		bloodDonor1.setAge(bloodDonor.getAge());
		bloodDonor1.setAvailabilityStatus(bloodDonor.getAvailabilityStatus());
		bloodDonor1.setBloodGroup(bloodDonor.getBloodGroup());
		return bloodDonorRepo.save(bloodDonor1);
	}

	@Override
	public void deleteDonor(Long donorId) {
		bloodDonorRepo.deleteById(donorId);
	}

	
}
