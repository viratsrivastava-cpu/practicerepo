package com.virat.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.virat.entities.Address;
import com.virat.service.AddressService;

@RestController
public class AddressController {

    @Autowired
    AddressService adsrv;

    @GetMapping("/addresses")
    public List<Address> showAllAddress() {
        return adsrv.getAddress();
    }

    @PostMapping("/addresses")
    public Address createAddress(@RequestBody Address payload) {
        return adsrv.createAddress(payload);
    }
}