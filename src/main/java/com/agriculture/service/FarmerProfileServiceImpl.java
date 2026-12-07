package com.agriculture.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.agriculture.entity.FarmerProfile;
import com.agriculture.repository.FarmerProfileRepository;

@Service
public class FarmerProfileServiceImpl implements FarmerProfileService {

    @Autowired
    private FarmerProfileRepository farmerProfileRepository;

    public FarmerProfile saveFarmerProfile(FarmerProfile farmer) {
        return farmerProfileRepository.save(farmer);
    }

    public List<FarmerProfile> getAllFarmerProfile() {
        return farmerProfileRepository.findAll();
    }

    public FarmerProfile getFarmerProfileById(Integer id) {
        return farmerProfileRepository.findById(id).orElse(null);
    }

    public void deleteFarmerProfile(Integer id) {
        farmerProfileRepository.deleteById(id);
    }
}