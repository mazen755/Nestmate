import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';
import { DecimalPipe, Location } from '@angular/common';
import { PropertyService } from '../../services/property.service';
import { Property } from '../property-card/property-card';

@Component({
  selector: 'app-property-detail',
  standalone: true,
  imports: [RouterLink, DecimalPipe],
  templateUrl: './property-detail.html',
  styleUrl: './property-detail.css'
})
export class PropertyDetail implements OnInit {
  property: Property | undefined;

  constructor(
    private route: ActivatedRoute,
    private router: Router,
    private location: Location,
    private propertyService: PropertyService
  ) {}

  ngOnInit(): void {
    const id = Number(this.route.snapshot.paramMap.get('id'));
    this.property = this.propertyService.getById(id);
    if (!this.property) {
      this.router.navigate(['/']);
    }
  }

  goBack(): void {
    this.location.back();
  }
}
