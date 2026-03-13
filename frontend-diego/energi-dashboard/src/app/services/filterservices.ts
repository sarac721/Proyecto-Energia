import { Injectable } from '@angular/core';
import { BehaviorSubject } from 'rxjs';

@Injectable({
  providedIn: 'root',
})

@Injectable({providedIn:'root'})
export class FilterService {

  // Estado inicial global
  private initialFilters = {
    year: 2020,
    region: 'All',
    country: '',
    energyType: 'All'
  };

  private filterSubject = new BehaviorSubject(this.initialFilters);
  
  // Observable que las páginas (Home/Reports) estarán "escuchando"
  filters$ = this.filterSubject.asObservable();

  // Método para actualizar cualquier filtro desde cualquier parte
  updateFilters(newValues: any) {
    const current = this.filterSubject.getValue();
    this.filterSubject.next({ ...current, ...newValues });
  }
}
