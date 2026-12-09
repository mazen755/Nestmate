import { Component } from '@angular/core';
import { Navbar } from './components/navbar/navbar';
import { Hero } from './components/hero/hero';
import { SearchBar } from './components/search-bar/search-bar';
import { FilterChips } from './components/filter-chips/filter-chips';
import { PropertyList } from './components/property-list/property-list';
import { Footer } from './components/footer/footer';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [Navbar, Hero, SearchBar, FilterChips, PropertyList, Footer],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {}
