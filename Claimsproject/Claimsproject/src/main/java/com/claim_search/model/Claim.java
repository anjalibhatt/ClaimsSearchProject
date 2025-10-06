package com.claim_search.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.ALWAYS)
@Entity
@Table(name = "claim", schema = "public")
public class Claim {
    @Id
    @Column(name = "claim_id")
    private Long claimId;
    
    @Column(name = "claim_number")
    private String claimNumber;
    
    @Column(name = "adjusting_office_code")
    private String adjustingOfficeCode;
    
    // ✅ CLAIMANT INFORMATION (from employee fields)
    @Column(name = "employee_first_name")
    private String claimantFirstName;
    
    @Column(name = "employee_last_name")
    private String claimantLastName;
    
    @Column(name = "employee_work_phone")
    private String employeeNumber;
    
    // ✅ STATUS INFORMATION
    @Column(name = "claim_status_code")
    private Integer claimStatusCode;
    
    @Column(name = "active")
    private Boolean active;
    
    // ✅ INCIDENT INFORMATION
    @Column(name = "incident_date")
    private LocalDateTime incidentDate;
    
    // ✅ INSURANCE INFORMATION
    @Column(name = "insurance_company")
    private String brokerName;
    
    @Column(name = "manual_insured_name")
    private String insured;
    
    // ✅ JURISDICTION INFORMATION
    @Column(name = "jurisdiction_code")
    private String jurisdiction;
    
    @Column(name = "jurisdiction_claim_number")
    private String jurisdictionClaimNumber;
    
    // ✅ OTHER INFORMATION
    @Column(name = "body_part")
    private String bodyPart;
    
    @Column(name = "org1_code")
    private String org1;
    
    @Column(name = "org2_code")
    private String org2;
    
    @Column(name = "add_date")
    private LocalDateTime addDate;
    
    @Column(name = "examiner_code")
    private String examinerCode;
    
    @Column(name = "state_code")
    private String stateCode;
    
    // ✅ COMPUTED FIELDS FOR FRONTEND (not stored in database)
    @Transient
    private String claimantName;
    
    @Transient
    private String status;
    
    @Transient
    private String insuranceTypeDesc;
    
    @Transient
    private String supervisor;
    
    @Transient
    private String ssn;
    
    @Transient
	private String examiner;

    // ✅ CONSTRUCTORS
    public Claim() {
    }
    
    public Claim(Long claimId, String claimNumber, String adjustingOfficeCode) {
        this.claimId = claimId;
        this.claimNumber = claimNumber;
        this.adjustingOfficeCode = adjustingOfficeCode;
    }

    // ✅ GETTERS AND SETTERS FOR DATABASE FIELDS
    public Long getClaimId() { return claimId; }
    public void setClaimId(Long claimId) { this.claimId = claimId; }
    
    public String getClaimNumber() { return claimNumber; }
    public void setClaimNumber(String claimNumber) { this.claimNumber = claimNumber; }
    
    public String getAdjustingOfficeCode() { return adjustingOfficeCode; }
    public void setAdjustingOfficeCode(String adjustingOfficeCode) { this.adjustingOfficeCode = adjustingOfficeCode; }
    
    public String getClaimantFirstName() { return claimantFirstName; }
    public void setClaimantFirstName(String claimantFirstName) { this.claimantFirstName = claimantFirstName; }
    
    public String getClaimantLastName() { return claimantLastName; }
    public void setClaimantLastName(String claimantLastName) { this.claimantLastName = claimantLastName; }
    
    public String getEmployeeNumber() { return employeeNumber; }
    public void setEmployeeNumber(String employeeNumber) { this.employeeNumber = employeeNumber; }
    
    public Integer getClaimStatusCode() { return claimStatusCode; }
    public void setClaimStatusCode(Integer claimStatusCode) { this.claimStatusCode = claimStatusCode; }
    
    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }
    
    public LocalDateTime getIncidentDate() { return incidentDate; }
    public void setIncidentDate(LocalDateTime incidentDate) { this.incidentDate = incidentDate; }
    
    public String getBrokerName() { return brokerName; }
    public void setBrokerName(String brokerName) { this.brokerName = brokerName; }
    
    public String getInsured() { return insured; }
    public void setInsured(String insured) { this.insured = insured; }
    
    public String getJurisdiction() { return jurisdiction; }
    public void setJurisdiction(String jurisdiction) { this.jurisdiction = jurisdiction; }
    
    public String getJurisdictionClaimNumber() { return jurisdictionClaimNumber; }
    public void setJurisdictionClaimNumber(String jurisdictionClaimNumber) { this.jurisdictionClaimNumber = jurisdictionClaimNumber; }
    
    public String getBodyPart() { return bodyPart; }
    public void setBodyPart(String bodyPart) { this.bodyPart = bodyPart; }
    
    public String getOrg1() { return org1; }
    public void setOrg1(String org1) { this.org1 = org1; }
    
    public String getOrg2() { return org2; }
    public void setOrg2(String org2) { this.org2 = org2; }
    
    public LocalDateTime getAddDate() { return addDate; }
    public void setAddDate(LocalDateTime addDate) { this.addDate = addDate; }
    
    public String getExaminerCode() { return examinerCode; }
    public void setExaminerCode(String examinerCode) { this.examinerCode = examinerCode; }
    
    public String getStateCode() { return stateCode; }
    public void setStateCode(String stateCode) { this.stateCode = stateCode; }

    // ✅ COMPUTED GETTERS FOR FRONTEND
    public String getClaimantName() {
        if (claimantFirstName != null && claimantLastName != null) {
            return claimantFirstName + " " + claimantLastName;
        } else if (claimantFirstName != null) {
            return claimantFirstName;
        } else if (claimantLastName != null) {
            return claimantLastName;
        }
        return "Unknown Claimant";
    }
    
    public String getStatus() {
        if (active != null && !active) {
            return "Closed";
        }
        if (claimStatusCode == null) return "Unknown";
        switch (claimStatusCode) {
            case 1: return "Open";
            case 2: return "Closed"; 
            case 3: return "Pending";
            default: return "Unknown";
        }
    }
    
    public String getInsuranceTypeDesc() {
        return "Workers Comp"; // Default value based on your data
    }
    
    public String getSupervisor() {
        if (examinerCode != null) {
            return "SUP" + examinerCode.replace("EXM", "");
        }
        return "Unknown Supervisor";
    }
    
    public String getSsn() {
        return "N/A"; // Since SSN doesn't exist in your database
    }
    
    public String getExaminer() {
        return examinerCode != null ? examinerCode : "Unknown Examiner";
    }

    // ✅ POST-LOAD METHOD TO INITIALIZE COMPUTED FIELDS
    @PostLoad
    private void initializeComputedFields() {
        // This ensures computed fields are populated when entity is loaded from DB
        this.claimantName = getClaimantName();
        this.status = getStatus();
        this.insuranceTypeDesc = getInsuranceTypeDesc();
        this.supervisor = getSupervisor();
        this.ssn = getSsn();
        this.examiner = getExaminer(); 
    }
}