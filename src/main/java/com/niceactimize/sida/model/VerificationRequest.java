package com.niceactimize.sida.model;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Identity verification request model
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class VerificationRequest {
    
    @NotNull(message = "Session ID is required")
    private String sessionId;
    
    @Valid
    @NotNull(message = "Identity data is required")
    private IdentityData identityData;
    
    private BehavioralData behavioralData;
    
    private String documentType;
    
    private String documentImageBase64;
}
