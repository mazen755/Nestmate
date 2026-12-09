import { Component } from '@angular/core';
import { PropertyCard, Property } from '../property-card/property-card';

@Component({
  selector: 'app-property-list',
  standalone: true,
  imports: [PropertyCard],
  templateUrl: './property-list.html',
  styleUrl: './property-list.css'
})
export class PropertyList {
  properties: Property[] = [
    {
      id: 1,
      title: 'Sunlit room in Dokki',
      type: 'Private room',
      location: 'Dokki, Giza, 12 min to Cairo University',
      distance: '12 min',
      price: 4200,
      image: 'https://images.unsplash.com/photo-1631049307264-da0ec9d70304?w=600&q=80',
      verified: true,
      matchScore: 98,
      furnished: true,
      wifi: true,
      ac: true
    },
    {
      id: 2,
      title: 'Shared flat near AUC',
      type: 'Shared room',
      location: 'New Cairo, Cairo, 5 min to AUC',
      distance: '5 min',
      price: 3800,
      image: 'https://images.unsplash.com/photo-1560448204-e02f11c3d0e2?w=600&q=80',
      verified: true,
      matchScore: 95,
      furnished: true,
      wifi: true,
      ac: true
    },
    {
      id: 3,
      title: 'Quiet room in Abbassia',
      type: 'Private room',
      location: 'Abbassia, Cairo, 3 min to Ain Shams University',
      distance: '3 min',
      price: 3200,
      image: 'https://images.unsplash.com/photo-1595526114035-0d45ed16cfbf?w=600&q=80',
      verified: true,
      furnished: true,
      wifi: true,
      ac: false
    }
  ];
}
