package com.networkplanner.repository;
import com.networkplanner.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface GraphSnapshotRepository extends JpaRepository<GraphSnapshot, Long> { Optional<GraphSnapshot> findByUser(AppUser user); }
