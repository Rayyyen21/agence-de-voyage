
import { Component } from '@angular/core';
import { RouterLink, Router } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { Auth } from '../../services/auth';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [RouterLink, FormsModule],
  templateUrl: './login.html',
  styleUrl: './login.css'
})
export class Login {

  email = '';
  motDePasse = '';

  errorMessage = '';
  loading = false;

  constructor(
    private auth: Auth,
    private router: Router
  ) {}

  onLogin(): void {

    this.errorMessage = '';
    this.loading = true;

    this.auth.login({
      email: this.email,
      motDePasse: this.motDePasse
    }).subscribe({

      next: (response) => {

        this.loading = false;

        if (response.role === 'ADMIN') {
          this.router.navigate(['/admin-dashboard']);
        } else {
          this.router.navigate(['/client-dashboard']);
        }

      },

      error: (error) => {

        this.loading = false;

        this.errorMessage =
          error.error?.message ||
          'Invalid email or password.';

      }

    });
  }
}
