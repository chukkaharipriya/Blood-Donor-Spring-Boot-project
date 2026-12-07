package com.vcube.blooddonormanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.blooddonormanagement.model.BloodDonor;
import com.vcube.blooddonormanagement.service.BloodDonorService;

//creating mappings 
//http:localhost:8888/donor/hello/allDonors
@RestController
@RequestMapping("/donor")
public class DonorController {
	
    @Autowired
	BloodDonorService bloodDonorService;
   
    @GetMapping("/allDonors")
    List<BloodDonor> getAllDonors(){
    	return bloodDonorService.getAllDonors();
    }
    //http://localhost:8888/donor/idDonor/3
    @GetMapping("/idDonor/{donorId}")
    BloodDonor getDonor(@PathVariable Long donorId) {
    	return bloodDonorService.getDonorById(donorId);
    }
   
  //http://localhost:8888/donor/idDonor/
    @GetMapping("group/{bloodGroup}")
    List<BloodDonor>  getDonor(@PathVariable String  bloodGroup) {
    	return (List<BloodDonor>) bloodDonorService.getGroup(bloodGroup);
    }
   
    @DeleteMapping("/del/{donorId}")
    String deleteDonor(@PathVariable Long donorId)
    {
    	bloodDonorService.deleteDonor(donorId);
    	return "Donor With ID " + donorId + "Deleted Successfully";
    }
    @PutMapping("/update/{donorId}")	
    BloodDonor updateDonor(@PathVariable long donorId,@RequestBody BloodDonor bloodDonor) {
    	return bloodDonorService.updateDonor(bloodDonor, donorId);
    }
    	
    	
    	@GetMapping("/hello")
    	String hello123() {
    	return "Donate Blood, Save Lives – Be Someone's Reason to Smile.";
    }
   
    @PostMapping("/create")
    BloodDonor createDonor(@RequestBody BloodDonor bloodDonor) {
		return  bloodDonorService.createDonor(bloodDonor);
		}
	}
	
