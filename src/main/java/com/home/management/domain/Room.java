package com.home.management.domain;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "rooms")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Room implements Serializable {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  @Column(name = "id", updatable = false, nullable = false)
  private java.util.UUID id;

  // <SPEC_FORGE:ENTITY:Room:GENERATED:V1:START>
  @Column(name = "floor_number", nullable = false)
  private Integer floorNumber;

  @Column(name = "has_window", nullable = false)
  private Boolean hasWindow;

  @Column(name = "is_occupied", nullable = false)
  private Boolean isOccupied;

  @Column(name = "name", nullable = false)
  private String name;

  @Column(name = "size_sq_ft", nullable = false)
  private BigDecimal sizeSqFt;

  @Column(name = "type", nullable = false)
  private RoomType type;

  @OneToMany(mappedBy = "room", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
  @Builder.Default
  private java.util.List<Appliance> room = new java.util.ArrayList<>();

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "home_id")
  private Home home;

  @Column(name = "created_at", nullable = false, updatable = false)
  private LocalDateTime createdAt;

  @Column(name = "updated_at", nullable = false)
  private LocalDateTime updatedAt;
  // <SPEC_FORGE:ENTITY:Room:GENERATED:V1:END>
}
