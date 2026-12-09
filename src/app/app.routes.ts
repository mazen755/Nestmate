import { Routes } from '@angular/router';
import { PropertyList } from './components/property-list/property-list';
import { PropertyDetail } from './components/property-detail/property-detail';

export const routes: Routes = [
  { path: '', component: PropertyList },
  { path: 'property/:id', component: PropertyDetail },
  { path: '**', redirectTo: '' }
];
