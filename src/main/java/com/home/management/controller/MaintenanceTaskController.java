package com.home.management.controller;

import com.home.management.dto.MaintenanceTaskDto;
import com.home.management.service.MaintenanceTaskService;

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
@RequestMapping("/api/maintenance-tasks")
@RequiredArgsConstructor
@Tag(name = "MaintenanceTask", description = "MaintenanceTask CRUD operations")
public class MaintenanceTaskController {

  private final MaintenanceTaskService service;

  // <SPEC_FORGE:CONTROLLER:MaintenanceTask:GENERATED:V1:START>
  @GetMapping
  @Operation(summary = "List all MaintenanceTask records")
  public Page<MaintenanceTaskDto> findAll(Pageable pageable) {
    return service.findAll(pageable);
  }

  @GetMapping("/{id}")
  @Operation(summary = "Find MaintenanceTask by ID")
  public ResponseEntity<MaintenanceTaskDto> findById(@PathVariable UUID id) {
    return service.findById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @PostMapping
  @Operation(summary = "Create a new MaintenanceTask")
  public ResponseEntity<MaintenanceTaskDto> create(@RequestBody MaintenanceTaskDto dto) {
    var created = service.create(dto);
    return ResponseEntity.created(URI.create("/api/maintenance-tasks/" + created.getId())).body(created);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Update MaintenanceTask by ID")
  public ResponseEntity<MaintenanceTaskDto> update(
      @PathVariable UUID id, @RequestBody MaintenanceTaskDto dto) {
    return service.update(id, dto)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @DeleteMapping("/{id}")
  @Operation(summary = "Delete MaintenanceTask by ID")
  public ResponseEntity<Void> delete(@PathVariable UUID id) {
    return service.delete(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
  }
  // <SPEC_FORGE:CONTROLLER:MaintenanceTask:GENERATED:V1:END>
}
