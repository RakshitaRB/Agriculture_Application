package com.agriculture.service;

import java.util.List;

import com.agriculture.entity.Addresses;

public interface AddressesService {
	public Addresses saveAddress(Addresses address);
	public List<Addresses> getAllAddresses();
	public Addresses getAddressById(Integer id);
	public void deleteAddress(Integer id);
}
