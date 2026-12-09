import { Component } from '@angular/core';
import { RouterLink } from '@angular/router';
import { PropertyCard, Property } from '../property-card/property-card';
import { PropertyService } from '../../services/property.service';
import { Hero } from '../hero/hero';
import { SearchBar } from '../search-bar/search-bar';
import { FilterChips } from '../filter-chips/filter-chips';

@Component({
  selector: 'app-property-list',
  standalone: true,
  imports: [PropertyCard, RouterLink, Hero, SearchBar, FilterChips],
  templateUrl: './property-list.html',
  styleUrl: './property-list.css'
})
export class PropertyList {
  properties: Property[];

  constructor(private propertyService: PropertyService) {
    this.properties = this.propertyService.getAll();
  }
}
