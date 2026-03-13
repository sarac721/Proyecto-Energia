import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, tap } from 'rxjs';

@Injectable({
  providedIn: 'root',
})
export class EnergyService {

  private apiUrl = "http://localhost:8081/api/energy"; //aca no se les olvide cambiar el puerto si tiene otro configurado este es el mio

  constructor(private http: HttpClient) { }

  //esto es para las consultas

  getTopWind(year: number): Observable<any> {
    return this.http.get(`${this.apiUrl}/top-wind?year=${year}`);
  }

  getRegionPercentage(year: number): Observable<any> {
    return this.http.get(`${this.apiUrl}/region-percentage?year=${year}`);
  }

  getRegionSource(year: number): Observable<any> {
    return this.http.get(`${this.apiUrl}/region-source?year=${year}`);
  }

  getSolarTrend(): Observable<any> {
    return this.http.get(`${this.apiUrl}/solar-trend`);
  }

  // esto es para los filtros dibamicos

  getYears(): Observable<number[]> {
    return this.http.get<number[]>(`${this.apiUrl}/years`);
  }

  getCountries(): Observable<string[]> {
    return this.http.get<string[]>(`${this.apiUrl}/countries`);
  }

  getRegions(): Observable<string[]> {
    return this.http.get<string[]>(`${this.apiUrl}/regions`);
  }

  getEnergyTypes(): Observable<string[]> {
    return this.http.get<string[]>(`${this.apiUrl}/energy_types`);
  }


  getCountriesByRegion(region: string): Observable<string[]> {
    return this.http.get<string[]>(`${this.apiUrl}/countries/region/${region}`);
  }

  getCountryStats(countryName: string): Observable<any> {
    return this.http.get(`${this.apiUrl}/stats/${countryName}`);
  }

  getCountryHistory(countryName: string): Observable<any[]> {
    return this.http.get<any[]>(`${this.apiUrl}/history/${countryName}`);
  }

  getGlobalParticipation(): Observable<any[]> {
    return this.http.get<any[]>(`${this.apiUrl}/participation-global`);
  }



}
