import { Component } from '@angular/core';
import { ClaimsSearchComponent } from './components/claims-search/claims-search';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [ClaimsSearchComponent], // ← Only components, no HTTP modules
  templateUrl: './app.html',
  styleUrls: ['./app.scss']
})
export class App {
  protected readonly title = 'claims-search-ui'; // Simple property
}