import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environement';

export interface Reservation {
  id: number;
  dateReservation: string;
  nombrePersonnes: number;
  statut: string;
  client?: { id: number; nom: string; prenom: string; email: string };
  voyage?: {
    id: number;
    titre: string;
    prix: number;
    dateDepart: string;
    dateRetour: string;
    placesDisponibles: number;
    destination?: { ville: string; pays: string };
  };
}

@Injectable({ providedIn: 'root' })
export class ReservationService {
  private apiUrl = `${environment.apiUrl}/reservations`;

  constructor(private http: HttpClient) {}

  getAllReservations(): Observable<Reservation[]> {
    return this.http.get<Reservation[]>(this.apiUrl);
  }

  getReservationById(id: number): Observable<Reservation> {
    return this.http.get<Reservation>(`${this.apiUrl}/${id}`);
  }

  createReservation(data: { nombrePersonnes: number; voyage: { id: number } }): Observable<Reservation> {
    return this.http.post<Reservation>(this.apiUrl, data);
  }

  cancelReservation(id: number): Observable<Reservation> {
    return this.http.put<Reservation>(`${this.apiUrl}/${id}/cancel`, {});
  }

  deleteReservation(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }
}
