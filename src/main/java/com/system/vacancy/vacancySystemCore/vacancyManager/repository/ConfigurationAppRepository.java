package com.system.vacancy.vacancySystemCore.vacancyManager.repository;

import com.system.vacancy.vacancySystemCore.vacancyManager.model.entity.ConfigurationAppEntity;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ConfigurationAppRepository extends JpaRepository<@NonNull ConfigurationAppEntity, @NonNull UUID> {

    ConfigurationAppEntity findByName(String name);
}
