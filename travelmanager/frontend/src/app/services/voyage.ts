
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environement';

export interface Voyage {
  id: number;
  titre: string;
  prix: number;
  dateDepart: string;
  dateRetour: string;
  placesDisponibles: number;
  destination: {
    id: number;
    pays: string;
    ville: string;
    description: string;
    image: string;
  };
}

@Injectable({
  providedIn: 'root'
})
export class VoyageService {

  private apiUrl = `${environment.apiUrl}/voyages`;

  constructor(private http: HttpClient) {}

  getAllVoyages(): Observable<Voyage[]> {
    return this.http.get<Voyage[]>(this.apiUrl);
  }

  getVoyageById(id: number): Observable<Voyage> {
    return this.http.get<Voyage>(`${this.apiUrl}/${id}`);
  }

  createVoyage(data: Omit<Voyage, 'id'>): Observable<Voyage> {
    return this.http.post<Voyage>(this.apiUrl, data);
  }

  updateVoyage(id: number, data: Omit<Voyage, 'id'>): Observable<Voyage> {
    return this.http.put<Voyage>(`${this.apiUrl}/${id}`, data);
  }

  deleteVoyage(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }
}
