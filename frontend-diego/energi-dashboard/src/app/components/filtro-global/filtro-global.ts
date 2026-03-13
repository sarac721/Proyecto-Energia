import { Component, OnInit } from '@angular/core';
import { EnergyService } from '../../services/energyservices';
import { FilterService } from '../../services/filterservices';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-filtro-global',
  imports: [CommonModule],
  templateUrl: './filtro-global.html',
  styleUrl: './filtro-global.css',
})
export class FiltroGlobal implements OnInit {

  years: number[] = [];

  constructor(
    private energyService: EnergyService, 
    private filterService: FilterService
  ) {}

  ngOnInit() {
    this.energyService.getYears().subscribe({
    next: (data: number[]) => {
      this.years = data;
    },
    error: (err) => {
    }
  });
  }

  onYearChange(event: any) {
    this.filterService.updateFilters({ year: Number(event.target.value) });
  }
}
