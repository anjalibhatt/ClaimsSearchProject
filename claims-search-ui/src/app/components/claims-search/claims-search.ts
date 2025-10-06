import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms'; // ← ADD THIS IMPORT
import { ClaimsService } from '../../services/claims';
import { Claim } from '../../models/claim';

@Component({
  selector: 'app-claims-search',
  standalone: true,
  imports: [CommonModule, FormsModule], // ← ADD FormsModule HERE
  templateUrl: './claims-search.html',
  styleUrls: ['./claims-search.scss']
})
export class ClaimsSearchComponent implements OnInit {
  claims: Claim[] = [];
  selectedClaimIds: Set<number> = new Set();
  loading: boolean = false;

  // ADD THESE PROPERTIES FOR FORM BINDING
  claimantName: string = '';
  lastName: string = '';
  claimNumber: string = '';
  employeeNumber: string = '';
  affiliateClaim: string = '';
  examiner: string = '';
  employer: string = '';
  program: string = '';
  fromDate: string = '';
  toDate: string = '';
  ssn: string = '';
  status: string = 'Open';
  claimantType: string = 'Select';
  organizationPlus: string = 'Select';
  organizations: string = 'Select';
  jurisdiction: string = '';
  brokerName: string = 'Select';
  email: string = '';
  phone: string = '';
  dob: string = '';
  adjectiveOffice: string = 'Select';

  constructor(private claimsService: ClaimsService) {}

  ngOnInit(): void {
    // Optional: Load claims automatically on init
    // this.loadClaims();
  }

  loadClaims(): void {
    this.loading = true;
    this.claimsService.getClaims().subscribe({
      next: (data) => {
        console.log('✅ Backend data received:', data);
        this.claims = data;
        this.loading = false;
      },
      error: (err) => {
        console.error('❌ Error fetching claims:', err);
        this.loading = false;
      }
    });
  }

  resetFilters(): void {
    // Reset all form properties
    this.claimantName = '';
    this.lastName = '';
    this.claimNumber = '';
    this.employeeNumber = '';
    this.affiliateClaim = '';
    this.examiner = '';
    this.employer = '';
    this.program = '';
    this.fromDate = '';
    this.toDate = '';
    this.ssn = '';
    this.status = 'Open';
    this.claimantType = 'Select';
    this.organizationPlus = 'Select';
    this.organizations = 'Select';
    this.jurisdiction = '';
    this.brokerName = 'Select';
    this.email = '';
    this.phone = '';
    this.dob = '';
    this.adjectiveOffice = 'Select';
  }

  toggleSelectAll(event: Event): void {
    const isChecked = (event.target as HTMLInputElement).checked;
    
    if (isChecked) {
      // Select all claims
      this.claims.forEach(claim => this.selectedClaimIds.add(claim.claimId));
    } else {
      // Deselect all claims
      this.selectedClaimIds.clear();
    }
  }

  toggleClaimSelection(claimId: number, event: Event): void {
    const isChecked = (event.target as HTMLInputElement).checked;
    
    if (isChecked) {
      this.selectedClaimIds.add(claimId);
    } else {
      this.selectedClaimIds.delete(claimId);
    }
  }

  isSelected(claimId: number): boolean {
    return this.selectedClaimIds.has(claimId);
  }

  areAllClaimsSelected(): boolean {
    return this.claims.length > 0 && this.selectedClaimIds.size === this.claims.length;
  }
}