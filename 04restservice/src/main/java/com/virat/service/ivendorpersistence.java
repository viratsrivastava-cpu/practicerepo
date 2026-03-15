package com.virat.service;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.virat.entities.Vendor;

public interface ivendorpersistence extends JpaRepository<Vendor, Long> {

    List<Vendor> findByCompanyName(String companyName);

    List<Vendor> findByFirstName(String firstName);

}