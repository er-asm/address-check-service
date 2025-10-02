package com.demo.address_check_service.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "zip_serviceability")
@Data
public class ZipServiceability {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "zip_code", nullable = false, unique = true)
    private String zipCode;

    @Column(name = "serviceable")
    private boolean serviceable;

    @Column(name = "suggested_address")
    private String suggestedAddress;
}

