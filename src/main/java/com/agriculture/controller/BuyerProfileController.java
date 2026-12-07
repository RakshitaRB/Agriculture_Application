package com.agriculture.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.agriculture.entity.BuyerProfile;
import com.agriculture.service.BuyerProfileService;

@RestController
@RequestMapping("/api/buyer-profiles")
public class BuyerProfileController {

    @Autowired
    private BuyerProfileService buyerProfileService;

    @PostMapping
    public BuyerProfile saveBuyerProfile(@RequestBody BuyerProfile profile) {
        return buyerProfileService.saveBuyerProfile(profile);
    }

    @GetMapping
    public List<BuyerProfile> getAllBuyerProfile() {
        return buyerProfileService.getAllBuyersProfile();
    }

    @GetMapping("/{id}")
    public BuyerProfile getBuyerProfileById(@PathVariable Integer id) {
        return buyerProfileService.getBuyerProfileById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteBuyerProfile(@PathVariable Integer id) {
        buyerProfileService.deleteBuyerProfile(id);
        return "Buyer profile deleted successfully";
    }
}