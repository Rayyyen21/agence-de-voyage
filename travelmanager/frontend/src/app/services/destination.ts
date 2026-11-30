
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environement';

export interface Destination {
  id: number;
  pays: string;
  ville: string;
  description: string;
  image: string;
}

@Injectable({
  providedIn: 'root'
})
export class DestinationService {

  private apiUrl = `${environment.apiUrl}/destinations`;

  constructor(private http: HttpClient) {}

  getAllDestinations(): Observable<Destination[]> {
    return this.http.get<Destination[]>(this.apiUrl);
  }

  getDestinationById(id: number): Observable<Destination> {
    return this.http.get<Destination>(`${this.apiUrl}/${id}`);
  }

  createDestination(data: Omit<Destination, 'id'>): Observable<Destination> {
    return this.http.post<Destination>(this.apiUrl, data);
  }

  updateDestination(id: number, data: Omit<Destination, 'id'>): Observable<Destination> {
    return this.http.put<Destination>(`${this.apiUrl}/${id}`, data);
  }

  deleteDestination(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }
}
