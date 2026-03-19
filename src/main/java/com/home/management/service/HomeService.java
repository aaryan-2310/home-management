package com.home.management.service;

import com.home.management.domain.Home;
import com.home.management.dto.HomeDto;
import com.home.management.mapper.HomeMapper;
import com.home.management.repository.HomeRepository;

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
public class HomeService {

  private final HomeRepository repository;
  private final HomeMapper mapper;

  // <SPEC_FORGE:SERVICE:Home:GENERATED:V1:START>
  public Page<HomeDto> findAll(Pageable pageable) {
    return repository.findAll(pageable).map(mapper::toDto);
    
  }

  public Optional<HomeDto> findById(UUID id) {
    return repository.findById(id).map(mapper::toDto);
  }

  @Transactional
  public HomeDto create(HomeDto dto) {
    return mapper.toDto(repository.save(mapper.toEntity(dto)));
  }

  @Transactional
  public Optional<HomeDto> update(UUID id, HomeDto dto) {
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
  // <SPEC_FORGE:SERVICE:Home:GENERATED:V1:END>
}
