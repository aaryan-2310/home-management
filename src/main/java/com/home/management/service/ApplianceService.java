package com.home.management.service;

import com.home.management.domain.Appliance;
import com.home.management.dto.ApplianceDto;
import com.home.management.mapper.ApplianceMapper;
import com.home.management.repository.ApplianceRepository;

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
public class ApplianceService {

  private final ApplianceRepository repository;
  private final ApplianceMapper mapper;

  // <SPEC_FORGE:SERVICE:Appliance:GENERATED:V1:START>
  public Page<ApplianceDto> findAll(Pageable pageable) {
    return repository.findAll(pageable).map(mapper::toDto);
    
  }

  public Optional<ApplianceDto> findById(UUID id) {
    return repository.findById(id).map(mapper::toDto);
  }

  @Transactional
  public ApplianceDto create(ApplianceDto dto) {
    return mapper.toDto(repository.save(mapper.toEntity(dto)));
  }

  @Transactional
  public Optional<ApplianceDto> update(UUID id, ApplianceDto dto) {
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
  // <SPEC_FORGE:SERVICE:Appliance:GENERATED:V1:END>
}
