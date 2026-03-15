package com.virat.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.virat.entities.Vendor;
import com.virat.service.VendorService;

@RestController
public class VendorController {

    @Autowired
    VendorService service;

   
    @RequestMapping("/vendor")
    public List<Vendor> getVendor() {
        return service.ReadAllvendors();
    }

 
    @PostMapping("/vendor")
    public Vendor createVendor(@RequestBody Vendor mypostbody) {
        return service.createVendor(mypostbody);
    }

    
    @GetMapping("/vendor/{id}")
    public Vendor getVendorById(@PathVariable Long id) {
        Optional<Vendor> result = service.getSingleVendor(id);
        return result.orElse(null);
    }

    
    @PutMapping("/vendor")
    public Vendor updateVendor(@RequestBody Vendor vendor) {
        return service.changeVendor(vendor);
    }

    @DeleteMapping("/vendor/{id}")
    public String deleteVendor(@PathVariable Long id) {
        return service.deleteVendor(id);
    }
}