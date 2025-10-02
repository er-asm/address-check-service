package com.demo.address_check_service.controller;

import com.example.addresscheck.dto.AddressCheckRequest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class AddressCheckControllerTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void testServiceableZip() {
        AddressCheckRequest request = new AddressCheckRequest();
        request.setZipCode("560001");

        ResponseEntity<String> response = restTemplate.exchange(
                "/api/address-check",
                HttpMethod.POST,
                new HttpEntity<>(request),
                String.class
        );

        assertThat(response.getStatusCode().is2xxSuccessful()).isTrue();
        assertThat(response.getBody()).contains("serviceable");
    }
}

