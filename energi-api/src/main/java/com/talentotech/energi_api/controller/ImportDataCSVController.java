package com.talentotech.energi_api.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.talentotech.energi_api.Service.DataImportService;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/import")
@RequiredArgsConstructor

public class ImportDataCSVController { 

    private final DataImportService dataImportService;

    //este metodo es el controlador inicia la carga de los datos del CSV a la base de datos
    @PostMapping("/run")
    public ResponseEntity<String> runImportCSV() {
        dataImportService.importCsvData(); //importCsvData() lo utilizo para abrir los 17 archivos CSV uno por uno los leo, proceso y guardo en la BD
        return ResponseEntity.ok("Proceso de importación iniciado.");
    }
}
