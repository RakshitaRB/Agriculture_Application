package com.agriculture.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.agriculture.entity.Addresses;
import com.agriculture.repository.AddressesRepository;

@Service
public class AddressesServiceImpl implements AddressesService {

    @Autowired
    private AddressesRepository addressRepository;

    public Addresses saveAddress(Addresses address) {
        return addressRepository.save(address);
    }

    public List<Addresses> getAllAddresses() {
        return addressRepository.findAll();
    }

    public Addresses getAddressById(Integer id) {
        return addressRepository.findById(id).orElse(null);
    }

    public void deleteAddress(Integer id) {
        addressRepository.deleteById(id);
    }
}