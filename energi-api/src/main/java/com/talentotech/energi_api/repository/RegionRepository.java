package com.talentotech.energi_api.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.talentotech.energi_api.model.Region;

@Repository
public interface RegionRepository extends JpaRepository<Region, Long> {
    Optional<Region> findByCode(String code);

    @Query("SELECT r.name FROM Region r ORDER BY r.name ASC")
    List<String> findAllRegionNames();
}
