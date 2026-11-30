
import { Component, OnInit, ChangeDetectorRef } from '@angular/core';

import { CommonModule } from '@angular/common';
import { VoyageService, Voyage } from '../../services/voyage';
import { RouterModule } from '@angular/router';

@Component({
  selector: 'app-voyages',
  imports: [CommonModule, RouterModule],
  templateUrl: './voyages.html',
  styleUrl: './voyages.css',
})
export class Voyages implements OnInit {

  voyages: Voyage[] = [];
  loading = true;
  errorMessage = '';

constructor(
  private voyageService: VoyageService,
  private cdr: ChangeDetectorRef
) {}
  ngOnInit(): void {
    this.loadVoyages();
  }

  loadVoyages(): void {
    this.loading = true;
    this.errorMessage = '';

    this.voyageService.getAllVoyages().subscribe({
      next: (data) => {
        this.voyages = [...data];
        this.loading = false;
        console.log('Voyages loaded:', this.voyages.length);
        this.cdr.detectChanges();
      },
      error: (error) => {
        console.error('Error loading voyages:', error);
        this.errorMessage = 'Unable to load voyages. Please try again later.';
        this.loading = false;
        this.cdr.detectChanges();
      }
    });
  }
}
