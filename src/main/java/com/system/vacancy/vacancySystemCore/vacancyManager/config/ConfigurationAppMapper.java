package com.system.vacancy.vacancySystemCore.vacancyManager.config;

import com.system.vacancy.vacancySystemCore.vacancyManager.model.dto.ConfigurationAppDto;
import com.system.vacancy.vacancySystemCore.vacancyManager.model.entity.ConfigurationAppEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        unmappedSourcePolicy = ReportingPolicy.IGNORE,
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface ConfigurationAppMapper {

    ConfigurationAppEntity updateEntity(ConfigurationAppDto configAppDto,
                                        @MappingTarget ConfigurationAppEntity configAppEntity);

    ConfigurationAppEntity configAppDtoToConfigEntity(ConfigurationAppDto configAppDto);

    ConfigurationAppDto configAppEntityToConfigAppDto(ConfigurationAppEntity configAppEntity);
}
