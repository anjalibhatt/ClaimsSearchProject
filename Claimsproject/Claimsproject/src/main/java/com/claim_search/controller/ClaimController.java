package com.claim_search.controller;

import com.claim_search.model.Claim;
import com.claim_search.service.ClaimService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/claims")
@CrossOrigin(origins = "http://localhost:4200") // Allow Angular frontend
public class ClaimController {
    
    @Autowired
    private ClaimService claimService;
    
    @GetMapping
    public List<Claim> getAllClaims() {
        return claimService.getAllClaims();
    }
}