package com.talentotech.energi_api.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.talentotech.energi_api.Service.EnergyDataService;
import com.talentotech.energi_api.projection.CountryWindEnergyProjection;
import com.talentotech.energi_api.projection.EnergyParticipationProjection;
import com.talentotech.energi_api.projection.RegionEnergyTypeProjection;
import com.talentotech.energi_api.projection.RegionPercentageProjection;
import com.talentotech.energi_api.projection.SolarInstallProjection;
import com.talentotech.energi_api.repository.EnergyTypeRepository;
import com.talentotech.energi_api.repository.RegionRepository;
import com.talentotech.energi_api.repository.YearRepository;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/energy")

public class EnergyDatacontroller {

    private final EnergyDataService energyDataService;
    private final YearRepository yearRepository;
    private final RegionRepository regionRepository;
    private final EnergyTypeRepository energyTypeRepository;

    public EnergyDatacontroller(EnergyDataService energyDataService, YearRepository yearRepository,
            RegionRepository regionRepository, EnergyTypeRepository energyTypeRepository) {
        this.energyDataService = energyDataService;
        this.yearRepository = yearRepository;
        this.regionRepository = regionRepository;
        this.energyTypeRepository = energyTypeRepository;
    }

    @GetMapping("/top-wind")
    public List<CountryWindEnergyProjection> getTopWind(@RequestParam Integer year) {
        return energyDataService.findTopWindCountri(year);
    }

    @GetMapping("region-percentage")
    public List<RegionPercentageProjection> gerRegionPercentage(@RequestParam Integer year) {
        return energyDataService.findRenewablePercentageRegion(year);
    }

    @GetMapping("region-source")
    public ResponseEntity<List<RegionEnergyTypeProjection>> getSource(@RequestParam Integer year) {
        return ResponseEntity.ok(energyDataService.findProductionRegionType(year));
    }

    @GetMapping("solar-trend")
    public ResponseEntity<List<SolarInstallProjection>> getSolarTrend() {
        return ResponseEntity.ok(energyDataService.getSolarTotallity());
    }


    @GetMapping("/participation-global")
    public ResponseEntity<List<EnergyParticipationProjection>> getGlobalParticipation() {
        List<EnergyParticipationProjection> list = energyDataService.getGlobalParticipation();

        System.out.println(">>> DEBUG: Datos de Participación Global recibidos:");
        list.forEach(p -> System.out.println("Fuente: " + p.getSource() + " | %: " + p.getParticipationPercentage()));

        return ResponseEntity.ok(list);
    }

    // ----------------------------------------------------------------------------------------------------------------------------

    @GetMapping("/years")
    public ResponseEntity<List<Integer>> getAllYears() {
        try {
            List<Integer> years = yearRepository.findAllYearValues();
            return ResponseEntity.ok(years);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping("/countries")
    public ResponseEntity<List<String>> getCountries() {
        return ResponseEntity.ok(energyDataService.getAllCountryNames());
    }

    @GetMapping("/regions")
    public ResponseEntity<List<String>> getRegions() {
        return ResponseEntity.ok(regionRepository.findAllRegionNames());
    }

    @GetMapping("/energy_types")
    public ResponseEntity<List<String>> getEnergyTypes() {
        return ResponseEntity.ok(energyTypeRepository.findAllNames());
    }

    @GetMapping("/countries/region/{regionName}")
    public ResponseEntity<List<String>> getCountriesByRegion(@PathVariable String regionName) {
        // Si el usuario me elige Todas trabajo con mi consulta general
        if ("All".equals(regionName)) {
            return ResponseEntity.ok(energyDataService.getAllCountryNames());
        }
        // pero si elige una región, aqui sil filtro segun la region los paise
        return ResponseEntity.ok(energyDataService.findNamesByRegion(regionName));
    }

    // este endpoint es para el home y obvtengo las estadisticas historics de una
    // pais especifico como el produccion , consumo etc.
    @GetMapping("/stats/{countryName}")
    public ResponseEntity<Map<String, Object>> getCountryStats(@PathVariable String countryName) {
        Map<String, Object> stats = energyDataService.getCountryStats(countryName);

        return ResponseEntity.ok(stats);
    }

}
