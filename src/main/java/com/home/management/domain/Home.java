package com.home.management.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "homes")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Home implements Serializable {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  @Column(name = "id", updatable = false, nullable = false)
  private java.util.UUID id;

  // <SPEC_FORGE:ENTITY:Home:GENERATED:V1:START>
  @Column(name = "address", nullable = false)
  private String address;

  @Column(name = "city", nullable = false)
  private String city;

  @Column(name = "country", nullable = false)
  private String country;

  @Column(name = "is_occupied", nullable = false)
  private Boolean isOccupied;

  @Column(name = "name", nullable = false)
  private String name;

  @Column(name = "number_of_residents", nullable = false)
  private Integer numberOfResidents;

  @Column(name = "number_of_rooms", nullable = false)
  private Integer numberOfRooms;

  @Column(name = "owner_contact")
  private String ownerContact;

  @Column(name = "owner_name")
  private String ownerName;

  @Column(name = "state", nullable = false)
  private String state;

  @Column(name = "zip_code", nullable = false)
  private String zipCode;

  @OneToMany(mappedBy = "home3", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
  @Builder.Default
  private java.util.List<MaintenanceTask> home3 = new java.util.ArrayList<>();

  @OneToMany(mappedBy = "home2", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
  @Builder.Default
  private java.util.List<Resident> home2 = new java.util.ArrayList<>();

  @OneToMany(mappedBy = "home", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
  @Builder.Default
  private java.util.List<Room> home = new java.util.ArrayList<>();

  @Column(name = "created_at", nullable = false, updatable = false)
  private LocalDateTime createdAt;

  @Column(name = "updated_at", nullable = false)
  private LocalDateTime updatedAt;
  // <SPEC_FORGE:ENTITY:Home:GENERATED:V1:END>
}
