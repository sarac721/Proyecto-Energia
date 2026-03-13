import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { EnergyService } from '../../services/energy.service';
import { EnergyData } from '../../models/energy.model';
import { NgApexchartsModule } from 'ng-apexcharts';
import{ApexAxisChartSeries,
  ApexChart,
  ApexXAxis,
  ApexTitleSubtitle} from 'ng-apexcharts';
  import { from } from 'rxjs';

export type ChartOptions = {
  series: ApexAxisChartSeries;
  chart: ApexChart;
  xaxis: ApexXAxis;
  title: ApexTitleSubtitle;
};
@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [CommonModule, FormsModule, NgApexchartsModule],
  templateUrl: './dashboard.html',
  styleUrl: './dashboard.css',
})
export class DashboardComponent implements OnInit {

  filteredData: EnergyData[] = [];

  countries: string[] = [];
  energyTypes: string[] = [];
  years: number[] = [];

  selectedCountry?: string;
  selectedEnergyType?: string;
  selectedYear?: number;

  // 📊 configuración de la gráfica
  // chartOptions: any = {
  //   series: [
  //     {
  //       name: 'Production',
  //       data: []
  //     }
  //   ],
  //   chart: {
  //     type: 'bar',
  //     height: 350
  //   },
  //   title: {
  //     text: 'Energy Production'
  //   },
  //   xaxis: {
  //     categories: []
  //   }
  // };
  chartOptions =  {
  series: [
    {
      name: "Energy Production",
      data: [120, 200, 150, 300]
    }
  ],
  chart: {
    type: "bar",
    height: 350
  },
  xaxis: {
    categories: ["2019", "2020", "2021", "2022"]
  }
  };

  constructor(private energyService: EnergyService) {}

  ngOnInit(): void {

   
    this.energyService.getCountries().subscribe(data => {
      this.countries = data;
    });

    
    this.energyService.getEnergyTypes().subscribe(data => {
      this.energyTypes = data;
    });

    
    this.energyService.getYears().subscribe(data => {
      this.years = data;
    });
  }

  filterData() {
    this.energyService
      .filter(this.selectedCountry, this.selectedEnergyType, this.selectedYear)
      .subscribe((data: EnergyData[]) => {

        this.filteredData = data;

        //  preparar datos para la gráfica
        // const productions = data.map(d => d.production);
        // const labels = data.map(d => d.year);

        // //  actualizar gráfica
        // this.chartOptions = {
        //   ...this.chartOptions,
        //   series: [
        //     {
        //       name: 'Production',
        //       data: productions
        //     }
        //   ],
        //   xaxis: {
        //     categories: labels
        //   }
        // };
      });
  }

  // calcular promedio de producción
  getAverageProduction(): number {

    if (this.filteredData.length === 0) return 0;

    const total = this.filteredData.reduce(
      (sum, d) => sum + d.production,
      0
    );

    return total / this.filteredData.length;
  }

}