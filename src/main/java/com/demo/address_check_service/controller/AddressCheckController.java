package com.demo.address_check_service.controller;

import com.example.addresscheck.dto.AddressCheckRequest;
import com.example.addresscheck.dto.AddressCheckResponse;
import com.example.addresscheck.service.AddressCheckService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/address-check")
public class AddressCheckController {

    private final AddressCheckService service;

    public AddressCheckController(AddressCheckService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<AddressCheckResponse> check(@RequestBody AddressCheckRequest request) {
        return ResponseEntity.ok(service.checkAddress(request));
    }
}

