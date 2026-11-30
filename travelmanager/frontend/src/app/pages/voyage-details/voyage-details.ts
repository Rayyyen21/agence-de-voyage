
import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';

import { VoyageService, Voyage } from '../../services/voyage';
import { ReservationService } from '../../services/reservation';

@Component({
  selector: 'app-voyage-details',
  imports: [CommonModule, FormsModule],
  templateUrl: './voyage-details.html',
  styleUrl: './voyage-details.css',
})
export class VoyageDetails implements OnInit {

  voyage: Voyage | null = null;

  loading = true;
  errorMessage = '';

  nombrePersonnes = 1;
  bookingMessage = '';
  bookingError = '';
  bookingLoading = false;

  constructor(
    private route: ActivatedRoute,
    private router: Router,
    private voyageService: VoyageService,
    private reservationService: ReservationService,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    const id = Number(this.route.snapshot.paramMap.get('id'));

    if (!id) {
      this.errorMessage = 'Invalid voyage.';
      this.loading = false;
      return;
    }

    this.voyageService.getVoyageById(id).subscribe({
      next: (data) => {
        this.voyage = data;
        this.loading = false;
        this.cdr.detectChanges();
      },
      error: (error) => {
        console.error('Error loading voyage:', error);
        this.errorMessage = 'Voyage not found.';
        this.loading = false;
        this.cdr.detectChanges();
      }
    });
  }

  bookVoyage(): void {
    this.bookingMessage = '';
    this.bookingError = '';

    if (!this.voyage) {
      this.bookingError = 'Voyage not found.';
      return;
    }

    if (this.nombrePersonnes < 1 ||
        this.nombrePersonnes > this.voyage.placesDisponibles) {
      this.bookingError = 'Please select a valid number of people.';
      return;
    }

    this.bookingLoading = true;

    this.reservationService.createReservation({
      nombrePersonnes: this.nombrePersonnes,
      voyage: { id: this.voyage.id }
    }).subscribe({
      next: () => {
        this.bookingMessage = 'Your reservation has been confirmed!';
        this.voyage!.placesDisponibles -= this.nombrePersonnes;
        this.bookingLoading = false;
        this.cdr.detectChanges();
      },
      error: (error) => {
        console.error('Booking error:', error);

        if (error.status === 401 || error.status === 403) {
          this.bookingError = 'Please log in with a client account to book a voyage.';
        } else {
          this.bookingError =
            error.error?.message || 'Unable to complete your reservation.';
        }

        this.bookingLoading = false;
        this.cdr.detectChanges();
      }
    });
  }

  goBack(): void {
    this.router.navigate(['/voyages']);
  }
}
