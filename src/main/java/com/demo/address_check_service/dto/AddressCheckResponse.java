package com.demo.address_check_service.dto;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AddressCheckResponse {
    private String zipCode;
    private boolean serviceable;
    private String suggestedAddress;
}

