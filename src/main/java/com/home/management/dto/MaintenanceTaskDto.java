package com.home.management.dto;

import java.time.LocalDateTime;
import java.util.UUID;
import com.home.management.domain.MaintenanceTaskPriority;
import com.home.management.domain.MaintenanceTaskStatus;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MaintenanceTaskDto {

  private java.util.UUID id;
  private String assignedToEmail;
  private LocalDateTime completedDate;
  private String description;
  private MaintenanceTaskPriority priority;
  private LocalDateTime scheduledDate;
  private MaintenanceTaskStatus status;
  private String title;
  private java.time.LocalDateTime createdAt;
  private java.time.LocalDateTime updatedAt;
}
