package com.system.vacancy.vacancySystemCore.vacancyManager.model.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.UUID;

@Table(name = "configure_db")
@Entity
@Data
public class ConfigurationAppEntity {

    @Id
    @Column(name = "id", nullable = false)
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "name", nullable = false, unique = true)
    private String name;

    @Column(name = "per_page")
    private Integer perPage;

    @Column(name = "current", nullable = false)
    private Boolean current;
}
