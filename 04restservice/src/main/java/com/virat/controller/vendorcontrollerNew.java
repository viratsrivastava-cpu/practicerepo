package com.virat.controller;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.virat.entities.Vendor;

@RepositoryRestResource(collectionResourceRel = "vendor", path = "newvendor")
public interface vendorcontrollerNew  extends JpaRepository<Vendor, Long> {

}