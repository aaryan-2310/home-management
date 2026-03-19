package com.home.management.domain;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "maintenance_tasks")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MaintenanceTask implements Serializable {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  @Column(name = "id", updatable = false, nullable = false)
  private java.util.UUID id;

  // <SPEC_FORGE:ENTITY:MaintenanceTask:GENERATED:V1:START>
  @Column(name = "assigned_to_email")
  private String assignedToEmail;

  @Column(name = "completed_date")
  private LocalDateTime completedDate;

  @Column(name = "description")
  private String description;

  @Column(name = "priority", nullable = false)
  private MaintenanceTaskPriority priority;

  @Column(name = "scheduled_date", nullable = false)
  private LocalDateTime scheduledDate;

  @Column(name = "status", nullable = false)
  private MaintenanceTaskStatus status;

  @Column(name = "title", nullable = false)
  private String title;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "home_id")
  private Home home3;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "resident_id")
  private Resident resident;

  @Column(name = "created_at", nullable = false, updatable = false)
  private LocalDateTime createdAt;

  @Column(name = "updated_at", nullable = false)
  private LocalDateTime updatedAt;
  // <SPEC_FORGE:ENTITY:MaintenanceTask:GENERATED:V1:END>
}
