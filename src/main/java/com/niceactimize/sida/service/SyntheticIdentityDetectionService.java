package com.niceactimize.sida.service;

import com.niceactimize.sida.model.BehavioralData;
import com.niceactimize.sida.model.IdentityData;
import com.niceactimize.sida.model.VerificationRequest;
import com.niceactimize.sida.model.VerificationResponse;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * Core service for synthetic identity detection
 * MVP implementation with rule-based detection
 */
@Service
public class SyntheticIdentityDetectionService {
    
    /**
     * Perform identity verification and synthetic detection
     */
    public VerificationResponse verifyIdentity(VerificationRequest request) {
        long startTime = System.currentTimeMillis();
        
        String verificationId = UUID.randomUUID().toString();
        
        // Calculate risk scores from different components
        int behavioralScore = analyzeBehavioralData(request.getBehavioralData());
        int identityConsistencyScore = analyzeIdentityConsistency(request.getIdentityData());
        int documentScore = analyzeDocument(request.getDocumentType(), request.getDocumentImageBase64());
        
        // Build risk factors
        List<VerificationResponse.RiskFactor> factors = new ArrayList<>();
        
        factors.add(VerificationResponse.RiskFactor.builder()
                .category("behavioral")
                .score(behavioralScore)
                .signals(getBehavioralSignals(request.getBehavioralData()))
                .description("Analysis of user interaction patterns")
                .build());
        
        factors.add(VerificationResponse.RiskFactor.builder()
                .category("identity_consistency")
                .score(identityConsistencyScore)
                .signals(getIdentitySignals(request.getIdentityData()))
                .description("Identity data consistency checks")
                .build());
        
        factors.add(VerificationResponse.RiskFactor.builder()
                .category("document")
                .score(documentScore)
                .signals(getDocumentSignals(request.getDocumentType()))
                .description("Document authenticity verification")
                .build());
        
        // Calculate overall risk score (weighted average)
        int overallRiskScore = (int) Math.round(
                behavioralScore * 0.4 + 
                identityConsistencyScore * 0.35 + 
                documentScore * 0.25
        );
        
        // Calculate synthetic probability
        double syntheticProbability = calculateSyntheticProbability(overallRiskScore);
        
        // Make decision based on risk score
        VerificationResponse.Decision decision = makeDecision(overallRiskScore);
        
        // Generate recommended actions
        List<String> recommendedActions = generateRecommendedActions(decision, overallRiskScore);
        
        // Build explainability data
        Map<String, Object> explainability = buildExplainability(factors, overallRiskScore);
        
        long processingTime = System.currentTimeMillis() - startTime;
        
        return VerificationResponse.builder()
                .verificationId(verificationId)
                .syntheticProbability(syntheticProbability)
                .riskScore(overallRiskScore)
                .decision(decision)
                .factors(factors)
                .recommendedActions(recommendedActions)
                .explainability(explainability)
                .processingTimeMs(processingTime)
                .build();
    }
    
    /**
     * Analyze behavioral biometrics data
     */
    private int analyzeBehavioralData(BehavioralData data) {
        if (data == null) {
            return 50; // Neutral score if no data
        }
        
        int riskScore = 0;
        
        // Check mouse movements
        if (data.getMouseMovements() != null) {
            if (data.getMouseMovements().size() < 10) {
                riskScore += 30; // Too few movements - suspicious
            }
            if (areMovementsTooLinear(data.getMouseMovements())) {
                riskScore += 25; // Bot-like behavior
            }
        } else {
            riskScore += 20;
        }
        
        // Check typing patterns
        if (data.getTypingPatterns() != null) {
            if (areTypingPatternsSuspicious(data.getTypingPatterns())) {
                riskScore += 25;
            }
        }
        
        // Check session duration
        if (data.getSessionDuration() != null && data.getSessionDuration() < 5000) {
            riskScore += 15; // Too fast - automated
        }
        
        return Math.min(riskScore, 100);
    }
    
    /**
     * Analyze identity data consistency
     */
    private int analyzeIdentityConsistency(IdentityData data) {
        int riskScore = 0;
        
        // Check for common synthetic patterns
        if (data.getName() != null && data.getName().matches(".*\\d+.*")) {
            riskScore += 25; // Numbers in name
        }
        
        // Check email pattern
        if (data.getEmail() != null) {
            if (data.getEmail().contains("+") || data.getEmail().matches(".*\\d{5,}.*@.*")) {
                riskScore += 20; // Suspicious email pattern
            }
        }
        
        // Check SSN pattern
        if (data.getSsn() != null) {
            if (data.getSsn().startsWith("000") || data.getSsn().startsWith("666")) {
                riskScore += 40; // Invalid SSN range
            }
        }
        
        // Check phone number
        if (data.getPhoneNumber() != null) {
            if (data.getPhoneNumber().matches("\\d{10}") && 
                data.getPhoneNumber().matches("(\\d)\\1{9}")) {
                riskScore += 30; // Repetitive phone number
            }
        }
        
        return Math.min(riskScore, 100);
    }
    
    /**
     * Analyze document authenticity
     */
    private int analyzeDocument(String documentType, String documentData) {
        if (documentType == null || documentData == null) {
            return 60; // Missing document is suspicious
        }
        
        int riskScore = 0;
        
        // Simple checks for MVP
        if (documentData.length() < 100) {
            riskScore += 50; // Document data too small
        }
        
        // In a real system, this would use computer vision AI
        return Math.min(riskScore, 100);
    }
    
    /**
     * Check if mouse movements are suspiciously linear (bot-like)
     */
    private boolean areMovementsTooLinear(List<BehavioralData.MouseMovement> movements) {
        if (movements.size() < 3) return false;
        
        int linearCount = 0;
        for (int i = 2; i < movements.size(); i++) {
            BehavioralData.MouseMovement m1 = movements.get(i - 2);
            BehavioralData.MouseMovement m2 = movements.get(i - 1);
            BehavioralData.MouseMovement m3 = movements.get(i);
            
            if (isLinear(m1, m2, m3)) {
                linearCount++;
            }
        }
        
        return linearCount > movements.size() * 0.7;
    }
    
    private boolean isLinear(BehavioralData.MouseMovement m1, 
                           BehavioralData.MouseMovement m2, 
                           BehavioralData.MouseMovement m3) {
        int dx1 = m2.getX() - m1.getX();
        int dy1 = m2.getY() - m1.getY();
        int dx2 = m3.getX() - m2.getX();
        int dy2 = m3.getY() - m2.getY();
        
        // Check if vectors are nearly parallel
        return Math.abs(dx1 * dy2 - dy1 * dx2) < 10;
    }
    
    /**
     * Check for suspicious typing patterns
     */
    private boolean areTypingPatternsSuspicious(List<BehavioralData.TypingPattern> patterns) {
        if (patterns.isEmpty()) return true;
        
        // Check for too consistent timing (bot-like)
        List<Integer> durations = patterns.stream()
                .map(BehavioralData.TypingPattern::getDuration)
                .filter(Objects::nonNull)
                .toList();
        
        if (durations.size() > 3) {
            double avg = durations.stream().mapToInt(Integer::intValue).average().orElse(0);
            double variance = durations.stream()
                    .mapToDouble(d -> Math.pow(d - avg, 2))
                    .average()
                    .orElse(0);
            
            // Very low variance indicates bot
            return variance < 10;
        }
        
        return false;
    }
    
    /**
     * Calculate synthetic probability from risk score
     */
    private double calculateSyntheticProbability(int riskScore) {
        // Non-linear mapping: risk score to probability
        return Math.min(1.0, Math.pow(riskScore / 100.0, 1.5));
    }
    
    /**
     * Make decision based on risk score
     */
    private VerificationResponse.Decision makeDecision(int riskScore) {
        if (riskScore < 30) {
            return VerificationResponse.Decision.APPROVE;
        } else if (riskScore < 70) {
            return VerificationResponse.Decision.REVIEW;
        } else {
            return VerificationResponse.Decision.DECLINE;
        }
    }
    
    /**
     * Generate recommended actions
     */
    private List<String> generateRecommendedActions(VerificationResponse.Decision decision, int riskScore) {
        List<String> actions = new ArrayList<>();
        
        switch (decision) {
            case APPROVE:
                actions.add("proceed_with_account_opening");
                break;
            case REVIEW:
                actions.add("manual_review_required");
                actions.add("request_additional_documentation");
                if (riskScore > 50) {
                    actions.add("enhanced_due_diligence");
                }
                break;
            case DECLINE:
                actions.add("reject_application");
                actions.add("file_suspicious_activity_report");
                actions.add("add_to_watchlist");
                break;
        }
        
        return actions;
    }
    
    /**
     * Get behavioral signals
     */
    private List<String> getBehavioralSignals(BehavioralData data) {
        List<String> signals = new ArrayList<>();
        
        if (data == null) {
            signals.add("no_behavioral_data");
            return signals;
        }
        
        if (data.getMouseMovements() != null && areMovementsTooLinear(data.getMouseMovements())) {
            signals.add("bot_like_mouse_movements");
        }
        
        if (data.getSessionDuration() != null && data.getSessionDuration() < 5000) {
            signals.add("unusually_fast_completion");
        }
        
        if (data.getTypingPatterns() != null && areTypingPatternsSuspicious(data.getTypingPatterns())) {
            signals.add("suspicious_typing_patterns");
        }
        
        return signals;
    }
    
    /**
     * Get identity consistency signals
     */
    private List<String> getIdentitySignals(IdentityData data) {
        List<String> signals = new ArrayList<>();
        
        if (data.getName() != null && data.getName().matches(".*\\d+.*")) {
            signals.add("numbers_in_name");
        }
        
        if (data.getEmail() != null && data.getEmail().contains("+")) {
            signals.add("email_alias_detected");
        }
        
        if (data.getSsn() != null && (data.getSsn().startsWith("000") || data.getSsn().startsWith("666"))) {
            signals.add("invalid_ssn_range");
        }
        
        return signals;
    }
    
    /**
     * Get document signals
     */
    private List<String> getDocumentSignals(String documentType) {
        List<String> signals = new ArrayList<>();
        
        if (documentType == null) {
            signals.add("missing_document");
        }
        
        return signals;
    }
    
    /**
     * Build explainability data
     */
    private Map<String, Object> buildExplainability(List<VerificationResponse.RiskFactor> factors, int overallScore) {
        Map<String, Object> explainability = new HashMap<>();
        
        explainability.put("overall_risk_score", overallScore);
        explainability.put("risk_level", getRiskLevel(overallScore));
        
        Map<String, Integer> componentScores = new HashMap<>();
        for (VerificationResponse.RiskFactor factor : factors) {
            componentScores.put(factor.getCategory(), factor.getScore());
        }
        explainability.put("component_scores", componentScores);
        
        explainability.put("model_version", "1.0.0-mvp");
        explainability.put("detection_method", "rule_based");
        
        return explainability;
    }
    
    private String getRiskLevel(int score) {
        if (score < 30) return "LOW";
        if (score < 70) return "MEDIUM";
        return "HIGH";
    }
}
