package com.talentotech.energi_api.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.talentotech.energi_api.model.EnergyType;

@Repository
public interface EnergyTypeRepository extends JpaRepository<EnergyType, Long> {
    Optional<EnergyType> findByName(String name); 

    @Query("SELECT et.name FROM EnergyType et ORDER BY et.name ASC")
    List<String> findAllNames();
}
