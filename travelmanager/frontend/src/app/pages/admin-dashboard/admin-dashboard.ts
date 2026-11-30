import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient } from '@angular/common/http';
import { Router } from '@angular/router';
import { environment } from '../../../environments/environement';
import { Auth } from '../../services/auth';
import { Destination, DestinationService } from '../../services/destination';
import { Voyage, VoyageService } from '../../services/voyage';
import { Reservation, ReservationService } from '../../services/reservation';

interface ClientItem { id: number; nom: string; prenom: string; email: string; }

@Component({
  selector: 'app-admin-dashboard',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './admin-dashboard.html',
  styleUrl: './admin-dashboard.css',
})
export class AdminDashboard implements OnInit {
  activeTab = 'overview';
  loading = false;
  message = '';
  errorMessage = '';

  destinations: Destination[] = [];
  voyages: Voyage[] = [];
  clients: ClientItem[] = [];
  reservations: Reservation[] = [];

  editingDestinationId: number | null = null;
  editingVoyageId: number | null = null;

  destinationForm = { pays: '', ville: '', description: '', image: '' };
  voyageForm = {
    titre: '', prix: 0, dateDepart: '', dateRetour: '',
    placesDisponibles: 1, destination: { id: 0, pays: '', ville: '', description: '', image: '' }
  };

  constructor(
    private destinationService: DestinationService,
    private voyageService: VoyageService,
    private reservationService: ReservationService,
    private http: HttpClient,
    private auth: Auth,
    private router: Router,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void { this.loadAll(); }

  loadAll(): void {
    this.loading = true;
    this.errorMessage = '';
    let pending = 4;
    const done = () => {
      pending--;
      if (pending === 0) { this.loading = false; this.cdr.detectChanges(); }
    };

    this.destinationService.getAllDestinations().subscribe({
      next: data => { this.destinations = data; done(); },
      error: err => { console.error(err); this.errorMessage = 'Some dashboard data could not be loaded.'; done(); }
    });
    this.voyageService.getAllVoyages().subscribe({
      next: data => { this.voyages = data; done(); },
      error: err => { console.error(err); this.errorMessage = 'Some dashboard data could not be loaded.'; done(); }
    });
    this.http.get<ClientItem[]>(`${environment.apiUrl}/clients`).subscribe({
      next: data => { this.clients = data; done(); },
      error: err => { console.error(err); this.errorMessage = 'Unable to load clients. Check that you are logged in as ADMIN.'; done(); }
    });
    this.reservationService.getAllReservations().subscribe({
      next: data => { this.reservations = data; done(); },
      error: err => { console.error(err); this.errorMessage = 'Unable to load reservations.'; done(); }
    });
  }

  setTab(tab: string): void {
    this.activeTab = tab;
    this.message = '';
    this.errorMessage = '';
  }

  saveDestination(): void {
    this.message = '';
    this.errorMessage = '';
    const request = this.editingDestinationId === null
      ? this.destinationService.createDestination(this.destinationForm)
      : this.destinationService.updateDestination(this.editingDestinationId, this.destinationForm);
    request.subscribe({
      next: () => {
        this.message = this.editingDestinationId === null ? 'Destination created.' : 'Destination updated.';
        this.resetDestinationForm();
        this.destinationService.getAllDestinations().subscribe(data => { this.destinations = data; this.cdr.detectChanges(); });
      },
      error: err => { this.errorMessage = err.error?.message || 'Unable to save destination.'; this.cdr.detectChanges(); }
    });
  }

  editDestination(item: Destination): void {
    this.editingDestinationId = item.id;
    this.destinationForm = { pays: item.pays, ville: item.ville, description: item.description, image: item.image };
    this.activeTab = 'destinations';
  }

  deleteDestination(id: number): void {
    if (!confirm('Delete this destination?')) return;
    this.destinationService.deleteDestination(id).subscribe({
      next: () => { this.destinations = this.destinations.filter(x => x.id !== id); this.message = 'Destination deleted.'; },
      error: err => { this.errorMessage = err.error?.message || 'Unable to delete destination.'; }
    });
  }

  resetDestinationForm(): void {
    this.editingDestinationId = null;
    this.destinationForm = { pays: '', ville: '', description: '', image: '' };
  }

  saveVoyage(): void {
    this.message = '';
    this.errorMessage = '';
    if (!this.voyageForm.destination.id) {
      this.errorMessage = 'Please select a destination.';
      return;
    }
    const request = this.editingVoyageId === null
      ? this.voyageService.createVoyage(this.voyageForm)
      : this.voyageService.updateVoyage(this.editingVoyageId, this.voyageForm);
    request.subscribe({
      next: () => {
        this.message = this.editingVoyageId === null ? 'Voyage created.' : 'Voyage updated.';
        this.resetVoyageForm();
        this.voyageService.getAllVoyages().subscribe(data => { this.voyages = data; this.cdr.detectChanges(); });
      },
      error: err => { this.errorMessage = err.error?.message || 'Unable to save voyage.'; this.cdr.detectChanges(); }
    });
  }

  editVoyage(item: Voyage): void {
    this.editingVoyageId = item.id;
    this.voyageForm = {
      titre: item.titre, prix: item.prix, dateDepart: item.dateDepart,
      dateRetour: item.dateRetour, placesDisponibles: item.placesDisponibles,
      destination: { id: item.destination.id, pays: item.destination.pays, ville: item.destination.ville, description: item.destination.description, image: item.destination.image }
    };
    this.activeTab = 'voyages';
  }

  deleteVoyage(id: number): void {
    if (!confirm('Delete this voyage?')) return;
    this.voyageService.deleteVoyage(id).subscribe({
      next: () => { this.voyages = this.voyages.filter(x => x.id !== id); this.message = 'Voyage deleted.'; },
      error: err => { this.errorMessage = err.error?.message || 'Unable to delete voyage.'; }
    });
  }

  resetVoyageForm(): void {
    this.editingVoyageId = null;
    this.voyageForm = { titre: '', prix: 0, dateDepart: '', dateRetour: '', placesDisponibles: 1, destination: { id: 0, pays: '', ville: '', description: '', image: '' } };
  }

  cancelReservation(id: number): void {
    this.reservationService.cancelReservation(id).subscribe({
      next: updated => { this.reservations = this.reservations.map(r => r.id === id ? updated : r); this.message = 'Reservation cancelled.'; },
      error: err => { this.errorMessage = err.error?.message || 'Unable to cancel reservation.'; }
    });
  }

  deleteClient(id: number): void {
    if (!confirm('Delete this client account?')) return;
    this.http.delete(`${environment.apiUrl}/clients/${id}`).subscribe({
      next: () => { this.clients = this.clients.filter(c => c.id !== id); this.message = 'Client deleted.'; },
      error: err => { this.errorMessage = err.error?.message || 'Unable to delete client.'; }
    });
  }

  logout(): void {
    this.auth.logout();
    this.router.navigate(['/login']);
  }
}
