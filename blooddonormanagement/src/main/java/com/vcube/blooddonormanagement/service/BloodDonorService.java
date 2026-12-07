package com.vcube.blooddonormanagement.service;

import java.util.List;

import com.vcube.blooddonormanagement.model.BloodDonor;

//interface tells what to do 
public interface BloodDonorService {

	
	//Add  a donor
	public abstract BloodDonor createDonor(BloodDonor bloodDonor);
	
	//Read the all donors
	 public abstract List<BloodDonor> getAllDonors();
	
	//Read the donor by ID
	public abstract BloodDonor getDonorById(Long donorId);
	
	//Read the donor by bloodGroup
	public abstract List<BloodDonor> getGroup(String group);
	
	//Update donor
	public abstract BloodDonor updateDonor(BloodDonor bloodDonor, Long donorId);
	
	//Delete donor
	public abstract void deleteDonor(Long donorId);
}
