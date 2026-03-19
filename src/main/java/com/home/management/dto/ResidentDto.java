package com.home.management.dto;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import com.home.management.domain.ResidentRelationshipToOwner;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ResidentDto {

  private java.util.UUID id;
  private LocalDate dateOfBirth;
  private String email;
  private String firstName;
  private String lastName;
  private LocalDate moveInDate;
  private LocalDate moveOutDate;
  private String phoneNumber;
  private ResidentRelationshipToOwner relationshipToOwner;
  private java.time.LocalDateTime createdAt;
  private java.time.LocalDateTime updatedAt;
}
