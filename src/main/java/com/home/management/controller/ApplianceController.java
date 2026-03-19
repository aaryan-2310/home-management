package com.home.management.controller;

import com.home.management.dto.ApplianceDto;
import com.home.management.service.ApplianceService;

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
@RequestMapping("/api/appliances")
@RequiredArgsConstructor
@Tag(name = "Appliance", description = "Appliance CRUD operations")
public class ApplianceController {

  private final ApplianceService service;

  // <SPEC_FORGE:CONTROLLER:Appliance:GENERATED:V1:START>
  @GetMapping
  @Operation(summary = "List all Appliance records")
  public Page<ApplianceDto> findAll(Pageable pageable) {
    return service.findAll(pageable);
  }

  @GetMapping("/{id}")
  @Operation(summary = "Find Appliance by ID")
  public ResponseEntity<ApplianceDto> findById(@PathVariable UUID id) {
    return service.findById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @PostMapping
  @Operation(summary = "Create a new Appliance")
  public ResponseEntity<ApplianceDto> create(@RequestBody ApplianceDto dto) {
    var created = service.create(dto);
    return ResponseEntity.created(URI.create("/api/appliances/" + created.getId())).body(created);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Update Appliance by ID")
  public ResponseEntity<ApplianceDto> update(
      @PathVariable UUID id, @RequestBody ApplianceDto dto) {
    return service.update(id, dto)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @DeleteMapping("/{id}")
  @Operation(summary = "Delete Appliance by ID")
  public ResponseEntity<Void> delete(@PathVariable UUID id) {
    return service.delete(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
  }
  // <SPEC_FORGE:CONTROLLER:Appliance:GENERATED:V1:END>
}
