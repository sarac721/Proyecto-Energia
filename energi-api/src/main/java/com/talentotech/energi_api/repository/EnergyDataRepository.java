package com.talentotech.energi_api.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.talentotech.energi_api.model.Country;
import com.talentotech.energi_api.model.EnergyData;
import com.talentotech.energi_api.model.EnergyType;
import com.talentotech.energi_api.model.YearEntity;
import com.talentotech.energi_api.projection.CountryHistoryProjection;
import com.talentotech.energi_api.projection.CountryWindEnergyProjection;
import com.talentotech.energi_api.projection.EnergyParticipationProjection;
import com.talentotech.energi_api.projection.RegionEnergyTypeProjection;
import com.talentotech.energi_api.projection.RegionPercentageProjection;
import com.talentotech.energi_api.projection.SolarInstallProjection;

@Repository
public interface EnergyDataRepository extends JpaRepository<EnergyData, Long> {

       Optional<EnergyData> findByCountryAndYearAndEnergyType(Country country, YearEntity year, EnergyType energyType);

       @Query("SELECT e.country.name AS countryName, e.productionTwh AS production " +
                     "FROM EnergyData e " +
                     "WHERE LOWER(e.energyType.name) LIKE LOWER ('Wind%') " +
                     "AND e.year.yearValue = :year " +
                     "ORDER BY e.productionTwh DESC")
       List<CountryWindEnergyProjection> findTopWindCountri(@Param("year") Integer year);

       @Query("SELECT e.country.region.name as region, " +
                     "(SUM(CASE WHEN e.energyType.name IN ('Wind', 'Solar' ,'Hydro', 'Bioenergy') THEN e.productionTwh ELSE 0 END) * 100.0 / "
                     +
                     "NULLIF(SUM(e.productionTwh), 0)) AS percentage " +
                     "FROM EnergyData e " +
                     "WHERE e.year.yearValue = :year " +
                     "GROUP BY e.country.region.name " +
                     "ORDER BY percentage DESC")
       List<RegionPercentageProjection> findPercentageByRegion(@Param("year") Integer year);

       @Query("SELECT e.country.region.name AS region, " +
                     "e.energyType.name AS energyType, " +
                     "SUM(e.productionTwh) AS totalProduction " +
                     "FROM EnergyData e " +
                     "WHERE e.year.yearValue = :year " +
                     "AND e.energyType.name IN  ('Wind', 'Solar' ,'Hydro', 'Bioenergy') " +
                     "GROUP BY e.country.region.name, e.energyType.name " +
                     "ORDER BY  e.country.region.name ASC , totalProduction DESC ")
       List<RegionEnergyTypeProjection> findProductionRegionType(@Param("year") Integer year);

       @Query("SELECT  e.year.yearValue AS yearValue, " +
                     "SUM(e.capacityGw) AS totalCapacity " +
                     "FROM EnergyData e " +
                     "WHERE  e.energyType.name = 'Solar' " +
                     "GROUP BY e.year.yearValue " +
                     "ORDER BY e.year.yearValue ASC")

       List<SolarInstallProjection> findsSolarInstallProjections();

       @Query(value = "SELECT et.name as source, " +
                     "COALESCE(SUM(ed.production_twh), 0) as production, " +
                     "COALESCE(SUM(ed.consumption_twh), 0) as consumption, " +
                     "COALESCE((SUM(ed.production_twh) / NULLIF((SELECT SUM(production_twh) FROM energy_data WHERE energy_type_id IN (SELECT id FROM energy_types WHERE name IN ('Solar', 'Wind', 'Hydro', 'Other renewables including bioenergy'))), 0)) * 100, 0) as participationPercentage "
                     +
                     "FROM energy_data ed " +
                     "JOIN energy_types et ON ed.energy_type_id = et.id " +
                     "WHERE et.name IN ('Solar', 'Wind', 'Hydro', 'Other renewables including bioenergy') " +
                     "GROUP BY et.name", nativeQuery = true)
       List<EnergyParticipationProjection> getGlobalParticipation();

       // esto es para los filtros y las graficas del home

       @Query("SELECT e.year.yearValue AS year, " +
                     "SUM(e.productionTwh) AS production, " +
                     "SUM(e.consumptionTwh) AS consumption, " +
                     "SUM(e.capacityGw) AS capacity " +
                     "FROM EnergyData e " +
                     "WHERE e.country.name = :countryName " +
                     "GROUP BY e.year.yearValue " +
                     "ORDER BY e.year.yearValue ASC")
       List<CountryHistoryProjection> findCountryHistory(@Param("countryName") String countryName);

}
