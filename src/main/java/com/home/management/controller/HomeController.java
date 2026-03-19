package com.home.management.controller;

import com.home.management.dto.HomeDto;
import com.home.management.service.HomeService;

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
@RequestMapping("/api/homes")
@RequiredArgsConstructor
@Tag(name = "Home", description = "Home CRUD operations")
public class HomeController {

  private final HomeService service;

  // <SPEC_FORGE:CONTROLLER:Home:GENERATED:V1:START>
  @GetMapping
  @Operation(summary = "List all Home records")
  public Page<HomeDto> findAll(Pageable pageable) {
    return service.findAll(pageable);
  }

  @GetMapping("/{id}")
  @Operation(summary = "Find Home by ID")
  public ResponseEntity<HomeDto> findById(@PathVariable UUID id) {
    return service.findById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @PostMapping
  @Operation(summary = "Create a new Home")
  public ResponseEntity<HomeDto> create(@RequestBody HomeDto dto) {
    var created = service.create(dto);
    return ResponseEntity.created(URI.create("/api/homes/" + created.getId())).body(created);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Update Home by ID")
  public ResponseEntity<HomeDto> update(
      @PathVariable UUID id, @RequestBody HomeDto dto) {
    return service.update(id, dto)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @DeleteMapping("/{id}")
  @Operation(summary = "Delete Home by ID")
  public ResponseEntity<Void> delete(@PathVariable UUID id) {
    return service.delete(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
  }
  // <SPEC_FORGE:CONTROLLER:Home:GENERATED:V1:END>
}
