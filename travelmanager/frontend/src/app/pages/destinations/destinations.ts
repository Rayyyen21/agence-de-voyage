
import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DestinationService, Destination } from '../../services/destination';
import { RouterModule } from '@angular/router';
@Component({
  selector: 'app-destinations',
  imports: [CommonModule, RouterModule],
  templateUrl: './destinations.html',
  styleUrl: './destinations.css',
})
export class Destinations implements OnInit {

  destinations: Destination[] = [];
  loading = true;
  errorMessage = '';

 constructor(
  private destinationService: DestinationService,
  private cdr: ChangeDetectorRef
) {}

  ngOnInit(): void {
    this.loadDestinations();
  }

  loadDestinations(): void {
    this.loading = true;
    this.errorMessage = '';

    this.destinationService.getAllDestinations().subscribe({
      
      next: (data) => {
  this.destinations = [...data];
  this.loading = false;

  console.log('Destinations loaded:', this.destinations.length);

  this.cdr.detectChanges();
},
error: (error) => {
  console.error('Error loading destinations:', error);

  this.errorMessage = 'Unable to load destinations. Please try again later.';
  this.loading = false;

  this.cdr.detectChanges();
}
    });
  }
}
