package com.home.management.service;

import com.home.management.domain.Appliance;
import com.home.management.dto.ApplianceDto;
import com.home.management.mapper.ApplianceMapper;
import com.home.management.repository.ApplianceRepository;
import com.home.management.service.ApplianceService;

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
class ApplianceServiceTest {

  @Mock private ApplianceRepository repository;
  @Mock private ApplianceMapper mapper;
  @InjectMocks private ApplianceService service;

  @Test
  void findAll_returnsMappedDtos() {
    var entity = new Appliance();
    var dto = new ApplianceDto();
    when(repository.findAll(any(Pageable.class)))
        .thenReturn(new PageImpl<>(java.util.List.of(entity)));
    when(mapper.toDto(entity)).thenReturn(dto);

    assertThat(service.findAll(PageRequest.of(0, 20)).getContent()).containsExactly(dto);
  }
}
