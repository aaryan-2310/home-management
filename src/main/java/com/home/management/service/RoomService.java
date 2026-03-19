package com.home.management.service;

import com.home.management.domain.Room;
import com.home.management.dto.RoomDto;
import com.home.management.mapper.RoomMapper;
import com.home.management.repository.RoomRepository;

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
public class RoomService {

  private final RoomRepository repository;
  private final RoomMapper mapper;

  // <SPEC_FORGE:SERVICE:Room:GENERATED:V1:START>
  public Page<RoomDto> findAll(Pageable pageable) {
    return repository.findAll(pageable).map(mapper::toDto);
    
  }

  public Optional<RoomDto> findById(UUID id) {
    return repository.findById(id).map(mapper::toDto);
  }

  @Transactional
  public RoomDto create(RoomDto dto) {
    return mapper.toDto(repository.save(mapper.toEntity(dto)));
  }

  @Transactional
  public Optional<RoomDto> update(UUID id, RoomDto dto) {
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
  // <SPEC_FORGE:SERVICE:Room:GENERATED:V1:END>
}
