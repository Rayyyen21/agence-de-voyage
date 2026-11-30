import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule, DatePipe } from '@angular/common';
import { Router, RouterLink } from '@angular/router';
import { Auth } from '../../services/auth';
import { Reservation, ReservationService } from '../../services/reservation';

@Component({
  selector: 'app-client-dashboard',
  standalone: true,
  imports: [CommonModule, DatePipe, RouterLink],
  templateUrl: './client-dashboard.html',
  styleUrl: './client-dashboard.css',
})
export class ClientDashboard implements OnInit {
  user = null as ReturnType<Auth['getUser']>;
  reservations: Reservation[] = [];
  loading = true;
  errorMessage = '';

  constructor(
    private auth: Auth,
    private reservationService: ReservationService,
    private router: Router,
    private cdr: ChangeDetectorRef
  ) {
    this.user = this.auth.getUser();
  }

  ngOnInit(): void {
    this.reservationService.getAllReservations().subscribe({
      next: data => {
        this.reservations = data;
        this.loading = false;
        this.cdr.detectChanges();
      },
      error: error => {
        this.errorMessage = error.status === 401 ? 'Your session has expired. Please log in again.' : 'Could not load your reservations.';
        this.loading = false;
        this.cdr.detectChanges();
      }
    });
  }

  get activeReservations(): number {
    return this.reservations.filter(r => r.statut !== 'ANNULEE').length;
  }

  logout(): void {
    this.auth.logout();
    this.router.navigate(['/login']);
  }
}
