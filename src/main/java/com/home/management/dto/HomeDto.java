package com.home.management.dto;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HomeDto {

  private java.util.UUID id;
  private String address;
  private String city;
  private String country;
  private Boolean isOccupied;
  private String name;
  private Integer numberOfResidents;
  private Integer numberOfRooms;
  private String ownerContact;
  private String ownerName;
  private String state;
  private String zipCode;
  private java.time.LocalDateTime createdAt;
  private java.time.LocalDateTime updatedAt;
}
