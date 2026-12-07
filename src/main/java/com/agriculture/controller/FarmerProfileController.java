package com.agriculture.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.agriculture.entity.FarmerProfile;
import com.agriculture.service.FarmerProfileService;

@RestController
@RequestMapping("/api/farmer-profiles")
public class FarmerProfileController {

    @Autowired
    private FarmerProfileService farmerProfileService;

    @PostMapping
    public FarmerProfile saveFarmerProfile(@RequestBody FarmerProfile profile) {
        return farmerProfileService.saveFarmerProfile(profile);
    }

    @GetMapping
    public List<FarmerProfile> getAllFarmerProfile() {
        return farmerProfileService.getAllFarmerProfile();
    }

    @GetMapping("/{id}")
    public FarmerProfile getFarmerProfileById(@PathVariable Integer id) {
        return farmerProfileService.getFarmerProfileById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteFarmerProfile(@PathVariable Integer id) {
        farmerProfileService.deleteFarmerProfile(id);
        return "Farmer profile deleted successfully";
    }
}