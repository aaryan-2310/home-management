package com.home.management.mapper;

import com.home.management.domain.MaintenanceTask;
import com.home.management.dto.MaintenanceTaskDto;

import org.mapstruct.*;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        injectionStrategy = InjectionStrategy.CONSTRUCTOR,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface MaintenanceTaskMapper {

  MaintenanceTaskDto toDto(MaintenanceTask entity);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  MaintenanceTask toEntity(MaintenanceTaskDto dto);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  void updateEntityFromDto(MaintenanceTaskDto dto, @MappingTarget MaintenanceTask entity);
}
