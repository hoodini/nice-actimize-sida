package com.niceactimize.sida.controller;

import com.niceactimize.sida.model.VerificationRequest;
import com.niceactimize.sida.model.VerificationResponse;
import com.niceactimize.sida.service.SyntheticIdentityDetectionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST API Controller for identity verification
 */
@RestController
@RequestMapping("/api/v1/verify")
@RequiredArgsConstructor
@Tag(name = "Identity Verification", description = "Synthetic Identity Detection APIs")
public class VerificationController {
    
    private final SyntheticIdentityDetectionService detectionService;
    
    /**
     * Verify identity and detect synthetic identity fraud
     */
    @PostMapping("/identity")
    @Operation(summary = "Verify Identity", 
               description = "Perform real-time identity verification with synthetic identity detection")
    public ResponseEntity<VerificationResponse> verifyIdentity(
            @Valid @RequestBody VerificationRequest request) {
        
        VerificationResponse response = detectionService.verifyIdentity(request);
        return ResponseEntity.ok(response);
    }
    
    /**
     * Health check endpoint
     */
    @GetMapping("/health")
    @Operation(summary = "Health Check", description = "Check service health status")
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok("SIDA Service is running");
    }
}
