import { Component, OnInit } from '@angular/core';
import { NgApexchartsModule } from "ng-apexcharts";
import { EnergyService } from '../../services/energyservices';
import { CommonModule } from '@angular/common';

import { ChangeDetectorRef } from '@angular/core';

import {
  ApexAxisChartSeries,
  ApexChart,
  ApexXAxis,
  ApexTitleSubtitle
} from "ng-apexcharts";

import { FilterService } from '../../services/filterservices';
import { FiltroGlobal } from '../../components/filtro-global/filtro-global';

//esto es como un DTO en spring boot. Me define la estructura que el componente  de la gráfica necesita recibir para poder "dibujar".
export type ChartOptions = {
  series: ApexAxisChartSeries;  //ApexAxisChartSeries  Define los datos numéricos que se van a dibujar. Cada objeto tiene un name y un arreglo data (los números).
  chart: ApexChart;             // define el tipo de grafico: (si es 'line', 'bar', 'pie') height (la altura en píxeles) y si tiene animaciones o zoom.
  xaxis: ApexXAxis;             //Controla todo lo relacionado con el eje horizontal (X). aqui puedo rotar los valores para que no se vean pegados
  title: ApexTitleSubtitle;    //Define el encabezado o título que aparece arriba de la gráfica. y la alineación (align: 'left', 'center').
};
@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [NgApexchartsModule, CommonModule,FiltroGlobal],  //esto es para yo poder utilizar apexchart y el common es para poder hacer uso del @if en el html
  templateUrl: './dashboard.html',
  styleUrl: './dashboard.css',
})
export class Dashboard implements OnInit {

//estas variables almacenan todo el "paquete" que definimos en el type ChartOptions, en otras palabras contiene el objeto que la librería ApexCharts necesita para "pintar" la gráfica.
topWindChart: any = null;  // sino pongo null apexchar vera ese campo como vacio lo que me lanzaria un error que no encuentra datos
solarTrendChart: any = null;
regionPercentageChart: any = null;
regionSourceChart: any = null;
globalParticipationChart: any = null;


regionSourceData: any[] = []; //esto para mostrar datos en la tabla


  constructor(private energyService: EnergyService, private cdr: ChangeDetectorRef, private filterService:FilterService) { }

  ngOnInit(): void {

    //esto es para los cambios estaticos
    this.loadSolarTrend();
    this.loadGlobalParticipation();
    

    // esto es para los cambios dinamicos en esta coso dependiendo del año  que seleccione se me cambian las graficas
    this.filterService.filters$.subscribe(filters => {
    this.loadTopWind(filters.year);
    this.loadRegionPercentage(filters.year);
    this.loadRegionSource(filters.year);
    
  });


  }
  /**Aca me toco usar detectChanges() porque como la consulta es muy pesada hace qque haya un retraso de tiempo entoinces cuando la respuesta 
   * llega a mi angular este ya termino de hacer su revision automatica y no detecto los cambios lo que hace hacia que no se visulizara mi grafica
   * este detectChanges() obligas al sistema a procesar lo que tiene pendiente en ese instante 
   */

  //------------------------------------------------------------ TOP 10 PAISES ------------------------------------------------------------

  loadTopWind(year: number) { // aca recibo el año del FilterService 
  this.energyService.getTopWind(year) 
    .subscribe((data: any[]) => {
      
      // Mapeo de datos para ApexCharts
      const countries = data.map(d => String(d.countryName)); 
      const production = data.map(d => Number(parseFloat(d.production).toFixed(2)));

      this.topWindChart = {
        series: [{
          name: "Wind Production",
          data: production
        }],
        chart: {
          type: "bar",
          height: 350
        },
        title: {
          
          text: `Top 10 Países con Mayor Producción Eólica (${year})`
        },
        xaxis: {
          categories: countries
        }
      };

      
      this.cdr.detectChanges(); 
    });
}

  // ----------------------------------------------------------------------------------------------------------------------------------//
  //--------------------------------------------------- CAPACIDAD GLOBAL SOLAR --------------------------------------------------------//

  loadSolarTrend() {
  this.energyService.getSolarTrend().subscribe({
    next: (data: any[]) => {
      const validData = data.filter(d => d.totalCapacity !== null);
      
      
      this.solarTrendChart = {
        series: [{
          name: "Solar",
          data: validData.map(d => Number(d.totalCapacity.toFixed(2)))
        }],
        chart: { type: "line", height: 350 },
        xaxis: { categories: validData.map(d => String(d.yearValue)) },
        title: { text: "Evolución de la Capacidad Solar Global" }
      };
      
      
      this.cdr.detectChanges();
      
    }
    
  });
}

//--------------------------------------------------------------------------------------------------------------------------------------//
//--------------------------------------------- PORCENTAJE ENERGIA RENOVABLE POR REGION ------------------------------------------------

loadRegionPercentage(year: number) { 
  this.energyService.getRegionPercentage(year) 
    .subscribe((data: any[]) => {

      const regions = data.map(d => d.region);
      const percentages = data.map(d => Number(d.percentage.toFixed(2)));

      this.regionPercentageChart = {
        series: percentages,
        chart: {
          type: "donut",
          height: 350
        },
        labels: regions,
        title: {
         
          text: `Porcentaje de Energía Renovable por Región (${year})`
        }
      };

      this.cdr.detectChanges(); 
    });
}

//--------------------------------------------------------------------------------------------------------------------------------------//
//--------------------------------------------- PRODUCCION DE ENERGION POR REGION Y FUENTE ------------------------------------------------

loadRegionSource(year:number) {

  this.energyService.getRegionSource(year)
    .subscribe((data: any[]) => {
      
      // Esto me guardar datos para la tabla
      this.regionSourceData = data;

      const regions = [...new Set(data.map(d => d.region))];
      const sources = [...new Set(data.map(d => d.energyType))];

      const series = sources.map(source => {
        return {
          name: source,
          data: regions.map(region => {
            const item = data.find(
              d => d.region === region && d.energyType === source
            );
            return item ? Number(item.totalProduction) : 0;
          })
        };
      });

      this.regionSourceChart = {
        series: series,
        chart: {
          type: "bar",
          height: 350,
          stacked: true
        },
        xaxis: {
          categories: regions
        },
        title: {
          text: `Producción de energía por región y fuente (${year})`
        }
      };

      this.cdr.detectChanges();

    });

}

//--------------------------------------------------------------------------------------------------------------------------------------//
//--------------------------------------------- PARTICIPACIÓN GLOBAL POR FUENTE (CONSULTA 5) -------------------------------------------

loadGlobalParticipation() {
    this.energyService.getGlobalParticipation().subscribe({
      next: (data: any[]) => {

        console.log("Datos recibidos del servidor:", data);
        
        this.globalParticipationChart = {
          series: data.map(d => Number(d.participationPercentage.toFixed(2))),
          chart: { 
            type: "pie", //este pie quiere decir que es un grafico de pastel
            height: 350 
          },
          labels: data.map(d => d.source),
          title: { 
            text: "Participación de Renovables en el Consumo Eléctrico Global" 
          },
          legend: {
            position: 'bottom'
          }
        };
        
        this.cdr.detectChanges();
      },
      error: (err) => console.error("Error cargando participación global", err)
    });
  }


}
