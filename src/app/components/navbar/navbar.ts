import { Component } from '@angular/core';

@Component({
  selector: 'app-navbar',
  standalone: true,
  templateUrl: './navbar.html',
  styleUrl: './navbar.css'
})
export class Navbar {
  navLinks = [
    { label: 'Explore', active: true },
    { label: 'Roommate match', active: false },
    { label: 'My bookings', active: false },
    { label: 'Export', active: false }
  ];
}
