package com.talentotech.energi_api.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.talentotech.energi_api.model.Country;

@Repository
public interface CountryRepository extends JpaRepository<Country, Long> {
    Optional<Country> findByCountryCode(String countryCode);

    //me sirve Para la carga inicial de todos los países
   @Query("SELECT DISTINCT c.name FROM Country c ORDER BY c.name ASC")
    List<String> findDistinctCountryNames();

    //Para el filtrado por región ya que el filtro de mi home no tenia en cuenta que paises pertenecen a x region
    @Query("SELECT DISTINCT c.name FROM Country c WHERE c.region.name = :regionName ORDER BY c.name ASC")
    List<String> findNamesByRegionName(@Param("regionName") String regionName);
}
