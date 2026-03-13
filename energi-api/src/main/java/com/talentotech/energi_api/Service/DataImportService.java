package com.talentotech.energi_api.Service;

import java.io.FileReader;
import java.math.BigDecimal;
import java.util.Arrays;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.opencsv.CSVParser;
import com.opencsv.CSVParserBuilder;
import com.opencsv.CSVReader;
import com.opencsv.CSVReaderBuilder;
import com.talentotech.energi_api.model.Country;
import com.talentotech.energi_api.model.EnergyData;
import com.talentotech.energi_api.model.EnergyType;
import com.talentotech.energi_api.model.Region;
import com.talentotech.energi_api.model.YearEntity;
import com.talentotech.energi_api.model.MetricType;
import com.talentotech.energi_api.repository.CountryRepository;
import com.talentotech.energi_api.repository.EnergyDataRepository;
import com.talentotech.energi_api.repository.EnergyTypeRepository;
import com.talentotech.energi_api.repository.RegionRepository;
import com.talentotech.energi_api.repository.YearRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DataImportService {

    private final RegionRepository regionRepository;
    private final CountryRepository countryRepository;
    private final EnergyTypeRepository energyTypeRepository;
    private final YearRepository yearRepository;
    private final EnergyDataRepository energyDataRepository;

    // -------------------------------------------------------------------------------------------

    @Async
    public void importCsvData() {

        System.out.println("Iniciando importación...");
        processCountriesAndRegions("src/main/resources/data/03 modern-renewable-prod.csv");

        // este archivo es para Producción renovable total
        processEnergyFile(
                "src/main/resources/data/03 modern-renewable-prod.csv",
                "Wind",
                5,
                MetricType.PRODUCTION);
         processEnergyFile(
                "src/main/resources/data/03 modern-renewable-prod.csv",
                "Hydro",
                6,
                MetricType.PRODUCTION);
        
         processEnergyFile(
                "src/main/resources/data/03 modern-renewable-prod.csv",
                "Solar",
                7,
                MetricType.PRODUCTION);

         processEnergyFile(
                "src/main/resources/data/03 modern-renewable-prod.csv",
                "Other Renewables",
                8,
                MetricType.PRODUCTION);

        // este archivo es para Producción eólica me sirve para el top 10 de paises eolicos
        
        processEnergyFile(
                "src/main/resources/data/08 wind-generation.csv",
                "Wind",
                5,
                MetricType.PRODUCTION);

        // este archivo es para el consumo y contiene solar,wind,hidro en este caso
        // accedo al campo del tipo solar
        processEnergyFile(
                "src/main/resources/data/02 modern-renewable-energy-consumption.csv",
                "Solar",
                6,
                MetricType.CONSUMPTION);

        // accedo al campo delo tipo wind
        processEnergyFile(
                "src/main/resources/data/02 modern-renewable-energy-consumption.csv",
                "Wind",
                7,
                MetricType.CONSUMPTION);

        // accedo al campo del tipo hydro
        processEnergyFile(
                "src/main/resources/data/02 modern-renewable-energy-consumption.csv",
                "Hydro",
                8,
                MetricType.CONSUMPTION);

        // este archivo contiene la informacion de la capacidad instalada
        processEnergyFile(
                "src/main/resources/data/13 installed-solar-PV-capacity.csv",
                "Solar",
                5,
                MetricType.CAPACITY);

        // este archivo me sirve para los porcentajes de energias renovables.
        processEnergyFile(
                "src/main/resources/data/01 renewable-share-energy.csv",
                "Renewables",
                5,
                MetricType.SHARE);

        System.out.println("Importación finalizada.");

    }

    // --------------------------------------------------------------------------------------------

    // este metodo me sirve para cargar los paises y regiones

    private void processCountriesAndRegions(String filePath) {

        CSVParser parser = new CSVParserBuilder()
                .withSeparator(',')
                .build();

        try (CSVReader reader = new CSVReaderBuilder(new FileReader(filePath))
                .withCSVParser(parser).build()) {

            String[] line;
            reader.readNext(); // esto es para saltarme la cabecera

            //System.out.println("Primera línea: " + Arrays.toString(reader.readNext()));
            while ((line = reader.readNext()) != null) {

                String countryName = line[0];
                String countryCode = line[1];
                String regionName = line[2];
                String regionCode = line[3];

                Region region = regionRepository.findByCode(regionCode)
                        .orElseGet(() -> regionRepository.save(new Region(null, regionName, regionCode)));

                if (countryRepository.findByCountryCode(countryCode).isEmpty()) {

                    countryRepository.save(new Country(countryName, countryCode, region));
                }
                //System.out.println("Leyendo: " + countryName);
            }

        } catch (Exception e) {
            e.getStackTrace();
        }

    }

    //-----------------------------------------------------------------------------------------------------

    //este es el metodo generico para cargar los datos de energy_data
    @Transactional
    public void processEnergyFile(
            String filePath,
            String energyTypeName,
            int valueColumnIndex,
            MetricType metricType) {

        EnergyType type = energyTypeRepository.findByName(energyTypeName)
                .orElseGet(() -> energyTypeRepository.save(new EnergyType(null, energyTypeName)));

        try (CSVReader reader = new CSVReader(new FileReader(filePath))) {

            String[] line;
            reader.readNext(); // saltar cabecera

            while ((line = reader.readNext()) != null) {

                String countryCode = line[1];
                Integer yearValue = Integer.parseInt(line[4]);

                if (line[valueColumnIndex] == null || line[valueColumnIndex].isBlank()) {
                    continue;
                }

                BigDecimal value = new BigDecimal(line[valueColumnIndex]);

                System.out.println("Archivo: " + filePath);
                System.out.println("Tipo: " + energyTypeName + " | Métrica: " + metricType);
                System.out.println("País: " + countryCode + " | Año: " + yearValue + " | VALOR LEÍDO: [" + line[valueColumnIndex] + "]");   

                YearEntity year = yearRepository.findByYearValue(yearValue)
                        .orElseGet(() -> yearRepository.save(new YearEntity(null, yearValue)));

                countryRepository.findByCountryCode(countryCode).ifPresent(country -> {

                    EnergyData data = energyDataRepository
                            .findByCountryAndYearAndEnergyType(country, year, type)
                            .orElseGet(() -> {
                                EnergyData newData = new EnergyData();
                                newData.setCountry(country);
                                newData.setYear(year);
                                newData.setEnergyType(type);
                                return newData;
                            });

                    switch (metricType) {
                        case PRODUCTION -> data.setProductionTwh(value);
                        case CONSUMPTION -> data.setConsumptionTwh(value);
                        case CAPACITY -> data.setCapacityGw(value);
                        case SHARE -> data.setSharePercentage(value);
                    }

                    energyDataRepository.save(data);
                });
            }

        } catch (Exception e) {
            System.err.println("Error procesando archivo: " + filePath + " -> " + e.getMessage());
        }
    }
}
