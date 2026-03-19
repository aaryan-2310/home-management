package com.home.management.domain;

import java.time.LocalDate;
import java.util.UUID;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "appliances")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Appliance implements Serializable {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  @Column(name = "id", updatable = false, nullable = false)
  private java.util.UUID id;

  // <SPEC_FORGE:ENTITY:Appliance:GENERATED:V1:START>
  @Column(name = "brand")
  private String brand;

  @Column(name = "is_operational", nullable = false)
  private Boolean isOperational;

  @Column(name = "model_number")
  private String modelNumber;

  @Column(name = "name", nullable = false)
  private String name;

  @Column(name = "purchase_date")
  private LocalDate purchaseDate;

  @Column(name = "serial_number", unique = true)
  private String serialNumber;

  @Column(name = "type", nullable = false)
  private ApplianceType type;

  @Column(name = "warranty_expiry")
  private LocalDate warrantyExpiry;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "room_id")
  private Room room;

  @Column(name = "created_at", nullable = false, updatable = false)
  private LocalDateTime createdAt;

  @Column(name = "updated_at", nullable = false)
  private LocalDateTime updatedAt;
  // <SPEC_FORGE:ENTITY:Appliance:GENERATED:V1:END>
}
