import { Routes } from '@angular/router';

import { Home } from './pages/home/home';
import { Login } from './pages/login/login';
import { Register } from './pages/register/register';
import { Destinations } from './pages/destinations/destinations';
import { Voyages } from './pages/voyages/voyages';
import { ClientDashboard } from './pages/client-dashboard/client-dashboard';
import { AdminDashboard } from './pages/admin-dashboard/admin-dashboard';
import { Reservations } from './pages/reservations/reservations';
import { authGuard } from './guards/auth-guard';
import { adminGuard } from './guards/admin-guard';
import { DestinationDetails } from './pages/destination-details/destination-details';
import { VoyageDetails } from './pages/voyage-details/voyage-details';
export const routes: Routes = [

  { path: '', component: Home },

  { path: 'login', component: Login },

  { path: 'register', component: Register },

  { path: 'destinations', component: Destinations },
  {
  path: 'destinations/:id',
  component: DestinationDetails
},

  { path: 'voyages', component: Voyages },
  {
  path: 'voyages/:id',
  component: VoyageDetails
},

{
  path: 'client-dashboard',
  component: ClientDashboard,
  canActivate: [authGuard]
},
{
  path: 'admin-dashboard',
  component: AdminDashboard,
  canActivate: [adminGuard]
},
  { path: 'reservations', component: Reservations, canActivate: [authGuard] },

  { path: '**', redirectTo: '' },
  

];