package com.agriculture.service;

import java.util.List;

import com.agriculture.entity.BuyerProfile;

public interface BuyerProfileService {
	public BuyerProfile saveBuyerProfile(BuyerProfile buyer);
	public List<BuyerProfile> getAllBuyersProfile();
	public BuyerProfile getBuyerProfileById(Integer id);
	public void deleteBuyerProfile(Integer id);

}
