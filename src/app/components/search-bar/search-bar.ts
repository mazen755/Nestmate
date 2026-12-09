import { Component } from '@angular/core';

@Component({
  selector: 'app-search-bar',
  standalone: true,
  templateUrl: './search-bar.html',
  styleUrl: './search-bar.css'
})
export class SearchBar {
  locations = ['Greater Cairo', 'Alexandria', 'Giza', 'Mansoura'];
  universities = ['All universities', 'AUC', 'Cairo University', 'Ain Shams', 'GUC'];
  budgets = ['Any budget', 'Under EGP 2,000', 'EGP 2,000 - 4,000', 'EGP 4,000+'];
  roomTypes = ['All room types', 'Private room', 'Shared room', 'Studio'];
}
