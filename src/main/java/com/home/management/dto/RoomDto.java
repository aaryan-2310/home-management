package com.home.management.dto;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import com.home.management.domain.RoomType;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RoomDto {

  private java.util.UUID id;
  private Integer floorNumber;
  private Boolean hasWindow;
  private Boolean isOccupied;
  private String name;
  private BigDecimal sizeSqFt;
  private RoomType type;
  private java.time.LocalDateTime createdAt;
  private java.time.LocalDateTime updatedAt;
}
