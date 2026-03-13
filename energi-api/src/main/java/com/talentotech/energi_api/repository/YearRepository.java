package com.talentotech.energi_api.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.talentotech.energi_api.model.YearEntity;

@Repository
public interface YearRepository extends JpaRepository<YearEntity, Long> {
    Optional<YearEntity> findByYearValue(Integer yearValue);//buscar un año especifico

    @Query("SELECT y.yearValue FROM YearEntity y ORDER BY y.yearValue DESC")
    List<Integer> findAllYearValues();
}
