package com.agriculture.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.agriculture.entity.BuyerProfile;
import com.agriculture.repository.BuyerProfileRepository;

@Service
public class BuyerProfileServiceImpl implements BuyerProfileService {

    @Autowired
    private BuyerProfileRepository buyerProfileRepository;

    public BuyerProfile saveBuyerProfile(BuyerProfile buyer) {
        return buyerProfileRepository.save(buyer);
    }

    public List<BuyerProfile> getAllBuyersProfile() {
        return buyerProfileRepository.findAll();
    }

    public BuyerProfile getBuyerProfileById(Integer id) {
        return buyerProfileRepository.findById(id).orElse(null);
    }

    public void deleteBuyerProfile(Integer id) {
        buyerProfileRepository.deleteById(id);
    }
}