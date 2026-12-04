package com.system.vacancy.vacancySystemCore.vacancyManager.repository;

import com.system.vacancy.vacancySystemCore.vacancyManager.model.entity.VacancyEntity;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface VacancyRepository extends JpaRepository<@NonNull VacancyEntity, @NonNull UUID> {

    VacancyEntity findByVacancyId(String vacancyId);

    VacancyEntity findByVacancyIdAndName(String vacancyId, String name);

    List<VacancyEntity> findByFavorite(Boolean favorite);

    List<VacancyEntity> findByViewed(Boolean viewed);
}
