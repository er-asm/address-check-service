package com.demo.address_check_service.service;

import com.example.addresscheck.dto.AddressCheckRequest;
import com.example.addresscheck.dto.AddressCheckResponse;
import com.example.addresscheck.repository.ZipServiceabilityRepository;
import org.springframework.stereotype.Service;

@Service
public class AddressCheckService {

    private final ZipServiceabilityRepository repository;

    public AddressCheckService(ZipServiceabilityRepository repository) {
        this.repository = repository;
    }

    public AddressCheckResponse checkAddress(AddressCheckRequest request) {
        return repository.findByZipCode(request.getZipCode())
                .map(zip -> new AddressCheckResponse(zip.getZipCode(), zip.isServiceable(), zip.getSuggestedAddress()))
                .orElse(new AddressCheckResponse(request.getZipCode(), false, null));
    }
}

