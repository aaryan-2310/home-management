package com.home.management.service;

import com.home.management.domain.Resident;
import com.home.management.dto.ResidentDto;
import com.home.management.mapper.ResidentMapper;
import com.home.management.repository.ResidentRepository;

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
public class ResidentService {

  private final ResidentRepository repository;
  private final ResidentMapper mapper;

  // <SPEC_FORGE:SERVICE:Resident:GENERATED:V1:START>
  public Page<ResidentDto> findAll(Pageable pageable) {
    return repository.findAll(pageable).map(mapper::toDto);
    
  }

  public Optional<ResidentDto> findById(UUID id) {
    return repository.findById(id).map(mapper::toDto);
  }

  @Transactional
  public ResidentDto create(ResidentDto dto) {
    return mapper.toDto(repository.save(mapper.toEntity(dto)));
  }

  @Transactional
  public Optional<ResidentDto> update(UUID id, ResidentDto dto) {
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
  // <SPEC_FORGE:SERVICE:Resident:GENERATED:V1:END>
}
