package com.home.management.controller;

import com.home.management.dto.ResidentDto;
import com.home.management.service.ResidentService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.UUID;

@RestController
@RequestMapping("/api/residents")
@RequiredArgsConstructor
@Tag(name = "Resident", description = "Resident CRUD operations")
public class ResidentController {

  private final ResidentService service;

  // <SPEC_FORGE:CONTROLLER:Resident:GENERATED:V1:START>
  @GetMapping
  @Operation(summary = "List all Resident records")
  public Page<ResidentDto> findAll(Pageable pageable) {
    return service.findAll(pageable);
  }

  @GetMapping("/{id}")
  @Operation(summary = "Find Resident by ID")
  public ResponseEntity<ResidentDto> findById(@PathVariable UUID id) {
    return service.findById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @PostMapping
  @Operation(summary = "Create a new Resident")
  public ResponseEntity<ResidentDto> create(@RequestBody ResidentDto dto) {
    var created = service.create(dto);
    return ResponseEntity.created(URI.create("/api/residents/" + created.getId())).body(created);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Update Resident by ID")
  public ResponseEntity<ResidentDto> update(
      @PathVariable UUID id, @RequestBody ResidentDto dto) {
    return service.update(id, dto)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @DeleteMapping("/{id}")
  @Operation(summary = "Delete Resident by ID")
  public ResponseEntity<Void> delete(@PathVariable UUID id) {
    return service.delete(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
  }
  // <SPEC_FORGE:CONTROLLER:Resident:GENERATED:V1:END>
}
