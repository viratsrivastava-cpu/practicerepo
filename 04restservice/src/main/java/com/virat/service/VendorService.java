package com.virat.service;

import java.util.List;
import java.util.Optional;
import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.virat.entities.Vendor;

@Component
public class VendorService {

    @Autowired
    ivendorpersistence ivp;

    public List<Vendor> ReadAllvendors() {
        return ivp.findAll();
    }

    public Vendor createVendor(Vendor vendorobj) {
        return ivp.save(vendorobj);
    }

    public Optional<Vendor> getSingleVendor(Long id) {
        return ivp.findById(id);
    }

    public Vendor changeVendor(Vendor payload) {

        Optional<Vendor> myvendor = ivp.findById(payload.getId());

        if (!myvendor.isPresent()) {
            return new Vendor(
                    0L,
                    "",
                    "",
                    "",
                    "",
                    "",
                    "",
                    new ArrayList<>()
            );
        }

        return ivp.save(payload);
    }

    public String deleteVendor(Long id) {
        ivp.deleteById(id);
        return "Deleted successfully";
    }
}