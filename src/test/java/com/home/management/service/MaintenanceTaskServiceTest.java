package com.home.management.service;

import com.home.management.domain.MaintenanceTask;
import com.home.management.dto.MaintenanceTaskDto;
import com.home.management.mapper.MaintenanceTaskMapper;
import com.home.management.repository.MaintenanceTaskRepository;
import com.home.management.service.MaintenanceTaskService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MaintenanceTaskServiceTest {

  @Mock private MaintenanceTaskRepository repository;
  @Mock private MaintenanceTaskMapper mapper;
  @InjectMocks private MaintenanceTaskService service;

  @Test
  void findAll_returnsMappedDtos() {
    var entity = new MaintenanceTask();
    var dto = new MaintenanceTaskDto();
    when(repository.findAll(any(Pageable.class)))
        .thenReturn(new PageImpl<>(java.util.List.of(entity)));
    when(mapper.toDto(entity)).thenReturn(dto);

    assertThat(service.findAll(PageRequest.of(0, 20)).getContent()).containsExactly(dto);
  }
}
