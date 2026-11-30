import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, Router } from '@angular/router';
import { DestinationService, Destination } from '../../services/destination';
import { Country, CountryInfo } from '../../services/country';

@Component({
  selector: 'app-destination-details',
  imports: [CommonModule],
  templateUrl: './destination-details.html',
styleUrl: './destination-details.css',
})
export class DestinationDetails implements OnInit {

  destination: Destination | null = null;
  loading = true;
  errorMessage = '';
  countryInfo: CountryInfo | null = null;
  countryInfoError = '';

  constructor(
    private route: ActivatedRoute,
    private router: Router,
    private destinationService: DestinationService,
    private countryService: Country,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    const id = Number(this.route.snapshot.paramMap.get('id'));

    if (!id) {
      this.errorMessage = 'Invalid destination.';
      this.loading = false;
      return;
    }

    this.destinationService.getDestinationById(id).subscribe({
      next: (data) => {
        this.destination = data;
        this.loading = false;
        this.countryService.getCountryInfo(data.pays).subscribe({
          next: info => { this.countryInfo = info; this.cdr.detectChanges(); },
          error: err => { console.warn('External country information unavailable:', err); this.countryInfoError = 'Additional country information is temporarily unavailable.'; this.cdr.detectChanges(); }
        });
        this.cdr.detectChanges();
      },
      error: (error) => {
        console.error('Error loading destination:', error);
        this.errorMessage = 'Destination not found.';
        this.loading = false;
        this.cdr.detectChanges();
      }
    });
  }

  goBack(): void {
    this.router.navigate(['/destinations']);
  }
}