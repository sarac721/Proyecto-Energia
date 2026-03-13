package com.talentotech.energi_api.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.talentotech.energi_api.projection.CountryHistoryProjection;
import com.talentotech.energi_api.projection.CountryWindEnergyProjection;
import com.talentotech.energi_api.projection.EnergyParticipationProjection;
import com.talentotech.energi_api.projection.RegionEnergyTypeProjection;
import com.talentotech.energi_api.projection.RegionPercentageProjection;
import com.talentotech.energi_api.projection.SolarInstallProjection;
import com.talentotech.energi_api.repository.CountryRepository;
import com.talentotech.energi_api.repository.EnergyDataRepository;

@Service
public class EnergyDataService {

    @Autowired
    private EnergyDataRepository energyDataRepository;

    @Autowired
    private CountryRepository countryRepository;

    // --------------------------------------esto es para las graficas del home

    public Map<String, Object> getCountryStats(String countryName) {
        // Llamo al repositorio usando la nueva proyección
        List<CountryHistoryProjection> history = energyDataRepository.findCountryHistory(countryName);

        // PreparO las listas para los ejes de las gráficas
        List<Integer> anios = new ArrayList<>();
        List<Double> produccion = new ArrayList<>();
        List<Double> consumo = new ArrayList<>();
        List<Double> capacidad = new ArrayList<>();

        // LlenO las listas recorriendo los resultados
        for (CountryHistoryProjection data : history) {
            anios.add(data.getYear());
            produccion.add(data.getProduction() != null ? data.getProduction() : 0.0);
            consumo.add(data.getConsumption() != null ? data.getConsumption() : 0.0);
            capacidad.add(data.getCapacity() != null ? data.getCapacity() : 0.0);
        }

        // EmpaquetO todo en un Map para convertirlo a JSON
        Map<String, Object> response = new HashMap<>();
        response.put("anios", anios);
        response.put("produccion", produccion);
        response.put("consumo", consumo);
        response.put("capacidad", capacidad);

        return response;
    }

    // ------------------///-----------------------//

    public List<CountryWindEnergyProjection> findTopWindCountri(Integer year) {

        List<CountryWindEnergyProjection> allCountri = energyDataRepository.findTopWindCountri(year);
        return allCountri.stream().limit(10).toList();

    }

    public List<RegionPercentageProjection> findRenewablePercentageRegion(Integer year) {
        return energyDataRepository.findPercentageByRegion(year);
    }

    public List<RegionEnergyTypeProjection> findProductionRegionType(Integer year) {
        return energyDataRepository.findProductionRegionType(year);
    }

    public List<SolarInstallProjection> getSolarTotallity() {
        return energyDataRepository.findsSolarInstallProjections();
    }

    public List<String> getAllCountryNames() {
        return countryRepository.findDistinctCountryNames();
    }

    public List<String> findNamesByRegion(String regionName) {
        return countryRepository.findNamesByRegionName(regionName);
    }

    public List<EnergyParticipationProjection> getGlobalParticipation() {
        return energyDataRepository.getGlobalParticipation();
    }

}
