package com.niceactimize.sida.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

/**
 * Identity verification response model
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VerificationResponse {
    
    private String verificationId;
    
    private Double syntheticProbability;
    
    private Integer riskScore;
    
    private Decision decision;
    
    private List<RiskFactor> factors;
    
    private List<String> recommendedActions;
    
    private Map<String, Object> explainability;
    
    private Long processingTimeMs;
    
    public enum Decision {
        APPROVE,
        REVIEW,
        DECLINE
    }
    
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class RiskFactor {
        private String category;
        private Integer score;
        private List<String> signals;
        private String description;
    }
}
