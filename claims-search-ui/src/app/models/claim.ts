export interface Claim {
  // Core Claim Information
  claimId: number;
  claimNumber: string;
  claimStatusCode: number;  
  claimStatus: string;
  
  // Policy Information
  policyNumber: string;
  insuranceType: number;
  insuranceTypeDesc: string;
  insured: string;
  
  // Claimant Information
  claimantId: number;
  claimantName: string;
  claimantFirstName: string;
  claimantLastName: string;
  claimantSuffix: string;
  ssn: string;
  
  // Examiner Information
  examinerCode: string;     
  examiner: string;
  examinerId: string;
  supervisor: string;       
  
  // Location Information
  adjustingOfficeCode: string;
  adjustingOfficeDesc: string;
  stateCode: string;        
  lossState: string;
  lossStateCode: string;
  jurisdiction: string;     
  jurisdictionClaimNumber: string;  
  
  // Program Information
  programId: string;
  programDesc: string;
  
  // Organization Information
  org1: string;
  org2: string;
  org3: string;
  org4: string;
  
  // Date Information
  incidentDate: Date;
  // ❌ REMOVED: incidentDateStr: string; (not needed if you have incidentDate)
  addDate: Date;
  closedDate: Date | null;
  
  // Status Information
  status: string;
  statusFlag: string;
  
  // Additional Information
  brokerName: string;       
  employeeNumber: string;   
  bodyPart: string;         
}

export interface ClaimsResponse {
  items: Claim[];
  page: number;
  pageSize: number;
  total: number;
}