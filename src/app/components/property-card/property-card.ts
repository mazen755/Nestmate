import { Component, Input } from '@angular/core';
import { DecimalPipe } from '@angular/common';

export interface Property {
  id: number;
  title: string;
  type: string;
  location: string;
  distance: string;
  price: number;
  image: string;
  verified: boolean;
  matchScore?: number;
  furnished: boolean;
  wifi: boolean;
  ac: boolean;
}

@Component({
  selector: 'app-property-card',
  standalone: true,
  imports: [DecimalPipe],
  templateUrl: './property-card.html',
  styleUrl: './property-card.css'
})
export class PropertyCard {
  @Input() property!: Property;
}
