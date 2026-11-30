import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environement';

export interface CountryInfo {
  name: string;
  capital: string;
  region: string;
  population: number;
  currency: string;
  symbol: string;
  flag: string;
}

@Injectable({ providedIn: 'root' })
export class Country {
  constructor(private http: HttpClient) {}

  getCountryInfo(country: string): Observable<CountryInfo> {
    return this.http.get<CountryInfo>(`${environment.apiUrl}/external/countries/${encodeURIComponent(country)}`);
  }
}
