package com.agriculture.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.agriculture.entity.Addresses;
import com.agriculture.service.AddressesService;

@RestController
@RequestMapping("/api/addresses")
public class AddressesController {

    @Autowired
    private AddressesService addressService;

    @PostMapping
    public Addresses saveAddress(@RequestBody Addresses address) {
        return addressService.saveAddress(address);
    }

    @GetMapping
    public List<Addresses> getAllAddresses() {
        return addressService.getAllAddresses();
    }

    @GetMapping("/{id}")
    public Addresses getAddressById(@PathVariable Integer id) {
        return addressService.getAddressById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteAddress(@PathVariable Integer id) {
        addressService.deleteAddress(id);
        return "Address deleted successfully";
    }
}