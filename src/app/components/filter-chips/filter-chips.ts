import { Component } from '@angular/core';

@Component({
  selector: 'app-filter-chips',
  standalone: true,
  templateUrl: './filter-chips.html',
  styleUrl: './filter-chips.css'
})
export class FilterChips {
  filters = [
    { label: 'Verified only', icon: 'fa-shield-alt', active: false },
    { label: 'Private room', icon: 'fa-door-closed', active: false },
    { label: 'Shared room', icon: 'fa-user-friends', active: false },
    { label: 'Furnished', icon: 'fa-couch', active: false },
    { label: 'Wi-fi', icon: 'fa-wifi', active: false },
    { label: 'More filters', icon: 'fa-sliders-h', active: false }
  ];
}
