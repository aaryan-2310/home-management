package com.home.management.dto;

import java.time.LocalDate;
import java.util.UUID;
import com.home.management.domain.ApplianceType;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApplianceDto {

  private java.util.UUID id;
  private String brand;
  private Boolean isOperational;
  private String modelNumber;
  private String name;
  private LocalDate purchaseDate;
  private String serialNumber;
  private ApplianceType type;
  private LocalDate warrantyExpiry;
  private java.time.LocalDateTime createdAt;
  private java.time.LocalDateTime updatedAt;
}
