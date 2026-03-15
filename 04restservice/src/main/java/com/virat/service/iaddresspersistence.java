package com.virat.service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.virat.entities.Address;

@Repository
public interface iaddresspersistence extends JpaRepository<Address, Long> {

}