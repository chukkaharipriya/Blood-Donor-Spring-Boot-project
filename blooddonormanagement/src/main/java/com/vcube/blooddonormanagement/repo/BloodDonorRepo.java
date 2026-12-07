package com.vcube.blooddonormanagement.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vcube.blooddonormanagement.model.BloodDonor;

@Repository
public interface BloodDonorRepo extends JpaRepository<BloodDonor, Long> {

	 public abstract List<BloodDonor> findBybloodGroup(String group);
		
	 

}
