import { Injectable } from '@angular/core';
import { EnergyData } from '../models/energy.model';
import { HttpClient } from '@angular/common/http';

@Injectable({
  providedIn: 'root',
})
export class EnergyService {
  private apiUrl = 'http://localhost:8080/api/energy';

  constructor(private http: HttpClient) {}

 getCountries() {
    return this.http.get<string[]>(`${this.apiUrl}/countries`);
  }

  getEnergyTypes() {
    return this.http.get<string[]>(`${this.apiUrl}/energy-types`);
  }

  getYears() {
    return this.http.get<number[]>(`${this.apiUrl}/years`);
  }

  filter(country?: string, type?: string, year?: number) {

  const params: any = {};

  if (country) {
    params.country = country;
  }

  if (type) {
    params.type = type;
  }

  if (year) {
    params.year = year;
  }

  return this.http.get<EnergyData[]>(
    `${this.apiUrl}/energy-data/filter`,
    { params }
  );
}
}
