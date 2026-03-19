package com.home.management.repository;

import com.home.management.domain.MaintenanceTask;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface MaintenanceTaskRepository extends JpaRepository<MaintenanceTask, UUID> {
}
