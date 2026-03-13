import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { EnergyService } from '../../services/energyservices';

import { ChangeDetectorRef } from '@angular/core';
import { NgApexchartsModule } from 'ng-apexcharts';



@Component({
  selector: 'app-home',
  standalone: true,
  imports: [CommonModule, FormsModule, NgApexchartsModule],
  templateUrl: './home.html',
  styleUrl: './home.css',
})
export class Home implements OnInit {

  searchText: string = '';
  paises: string[] = [];

  regiones: string[] = [];
  tiposEnergia: string[] = [];
  selectedRegion: string = 'All';
  selectedType: string = 'All';

  paisSeleccionado: string | null = null;
  
  //estas variables son para las graficas 
  public countryChart: any = null;
  public capacityChart: any = null;

  constructor(private energyService: EnergyService, private cdr: ChangeDetectorRef) { }

  ngOnInit(): void {
    // 1. Cargar Países
    this.energyService.getCountries().subscribe({
      next: (data) => {
        this.paises = data;
        this.cdr.detectChanges();
      }

    });

    // 2. Cargar Regiones
    this.energyService.getRegions().subscribe({
      next: (data) => {
        this.regiones = data;
        this.cdr.detectChanges();
      }

    });

    // 3. Cargar Tipos de Energía
    this.energyService.getEnergyTypes().subscribe({
      next: (data) => {
        this.tiposEnergia = data;
        this.cdr.detectChanges();
      }

    });
  }

  //---------------------------------------- Funciones para los filtros

  onRegionChange() {
    console.log("Región enviada:", this.selectedRegion);
    this.paisSeleccionado = null; 
    this.searchText = '';        
    this.countryChart = null;
    this.capacityChart = null;

    if (this.selectedRegion === 'All') {
      this.energyService.getCountries().subscribe({
        next: (data) => {
          this.paises = data;
          this.cdr.detectChanges();
        }
      });
    } else {
      this.energyService.getCountriesByRegion(this.selectedRegion).subscribe({
        next: (data) => {
          console.log("Países recibidos por región:", data); 
          this.paises = data;
          this.cdr.detectChanges();
        },
        error: (err) => console.error('Error al filtrar países:', err)
      });
    }
  }

  // --- Selección de País y Activación de Gráficas ---

  seleccionarPais(pais: string) {
    this.paisSeleccionado = pais;
    this.searchText = pais; 
    
    // Limpio las gráficas previas para mostrar el spinner de carga
    this.countryChart = null;
    this.capacityChart = null;

    this.cdr.detectChanges(); // Asegura que el UI responda al cambio (color azul)

    // Llamo a la función que pedirá los datos reales al backend
    this.cargarDatosGraficas(pais);
  }

  private cargarDatosGraficas(pais: string) {
    this.energyService.getCountryStats(pais).subscribe({
      next: (data) => {
        // Configuro la gráfica de Producción vs Consumo (Líneas/Área)
        this.countryChart = {
          series: [
            { name: "Producción (TWh)", data: data.produccion },
            { name: "Consumo (TWh)", data: data.consumo }
          ],
          chart: { type: 'area', height: 350, toolbar: { show: false }, zoom: { enabled: false } },
          xaxis: { categories: data.anios, title: { text: 'Año' } },
          stroke: { curve: 'smooth', width: 3 },
          colors: ['#008FFB', '#FF4560'], 
          title: { text: `Desempeño Energético: ${pais}`, align: 'left' }
        };

        // Configuro la gráfica de Capacidad Instalada (Barras)
        this.capacityChart = {
          series: [{ name: "Capacidad (GW)", data: data.capacidad }],
          chart: { type: 'bar', height: 350, toolbar: { show: false } },
          plotOptions: { bar: { borderRadius: 4, horizontal: false } },
          xaxis: { categories: data.anios },
          colors: ['#198754'], 
          title: { text: 'Capacidad Instalada Acumulada', align: 'left' }
        };

        this.cdr.detectChanges(); 
      },
      error: (err) => {
        console.error('Error al cargar estadísticas del país:', err);
      }
    });
  }

  // --- Propiedades Computadas ---

  get paisesFiltrados() {
    return this.paises.filter(p =>
      p.toLowerCase().includes(this.searchText.toLowerCase())
    );
  }

}
