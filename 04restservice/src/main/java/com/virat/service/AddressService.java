package com.virat.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.virat.entities.Address;

@Component
public class AddressService {

    @Autowired
    iaddresspersistence iap;

    public List<Address> getAddress() {
        return iap.findAll();
    }

    public Address createAddress(Address payload) {
        return iap.save(payload);
    }
}