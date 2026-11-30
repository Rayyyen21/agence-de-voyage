import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule, DatePipe } from '@angular/common';
import { RouterLink } from '@angular/router';
import { Reservation, ReservationService } from '../../services/reservation';

@Component({
  selector: 'app-reservations',
  standalone: true,
  imports: [CommonModule, DatePipe, RouterLink],
  templateUrl: './reservations.html',
  styleUrl: './reservations.css',
})
export class Reservations implements OnInit {
  reservations: Reservation[] = [];
  loading = true;
  errorMessage = '';
  successMessage = '';
  cancellingId: number | null = null;

  constructor(
    private reservationService: ReservationService,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    this.loadReservations();
  }

  loadReservations(): void {
    this.loading = true;
    this.errorMessage = '';
    this.reservationService.getAllReservations().subscribe({
      next: data => {
        this.reservations = data;
        this.loading = false;
        this.cdr.detectChanges();
      },
      error: error => {
        console.error('Reservations loading error:', error);
        this.errorMessage = error.status === 401
          ? 'Please log in to view your reservations.'
          : 'Unable to load reservations. Please try again.';
        this.loading = false;
        this.cdr.detectChanges();
      }
    });
  }

  cancelReservation(id: number): void {
    this.cancellingId = id;
    this.errorMessage = '';
    this.successMessage = '';
    this.reservationService.cancelReservation(id).subscribe({
      next: updated => {
        this.reservations = this.reservations.map(item => item.id === id ? updated : item);
        this.successMessage = 'Reservation cancelled successfully. Your places have been released.';
        this.cancellingId = null;
        this.cdr.detectChanges();
      },
      error: error => {
        this.errorMessage = error.error?.message || 'Unable to cancel this reservation.';
        this.cancellingId = null;
        this.cdr.detectChanges();
      }
    });
  }
}
