package com.home.management.service;

import com.home.management.domain.MaintenanceTask;
import com.home.management.dto.MaintenanceTaskDto;
import com.home.management.mapper.MaintenanceTaskMapper;
import com.home.management.repository.MaintenanceTaskRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MaintenanceTaskService {

  private final MaintenanceTaskRepository repository;
  private final MaintenanceTaskMapper mapper;

  // <SPEC_FORGE:SERVICE:MaintenanceTask:GENERATED:V1:START>
  public Page<MaintenanceTaskDto> findAll(Pageable pageable) {
    return repository.findAll(pageable).map(mapper::toDto);
    
  }

  public Optional<MaintenanceTaskDto> findById(UUID id) {
    return repository.findById(id).map(mapper::toDto);
  }

  @Transactional
  public MaintenanceTaskDto create(MaintenanceTaskDto dto) {
    return mapper.toDto(repository.save(mapper.toEntity(dto)));
  }

  @Transactional
  public Optional<MaintenanceTaskDto> update(UUID id, MaintenanceTaskDto dto) {
    return repository.findById(id)
        .map(existing -> {
          mapper.updateEntityFromDto(dto, existing);
          return mapper.toDto(repository.save(existing));
        });
  }

  @Transactional
  public boolean delete(UUID id) {
    if (!repository.existsById(id)) return false;
    repository.deleteById(id);
    return true;
  }
  // <SPEC_FORGE:SERVICE:MaintenanceTask:GENERATED:V1:END>
}
