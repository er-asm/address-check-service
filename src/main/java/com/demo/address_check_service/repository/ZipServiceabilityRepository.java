package com.demo.address_check_service.repository;


import com.example.addresscheck.model.ZipServiceability;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ZipServiceabilityRepository extends JpaRepository<ZipServiceability, Long> {
    Optional<ZipServiceability> findByZipCode(String zipCode);
}

