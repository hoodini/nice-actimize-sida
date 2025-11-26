package com.niceactimize.sida.service;

import com.niceactimize.sida.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for SyntheticIdentityDetectionService
 */
class SyntheticIdentityDetectionServiceTest {
    
    private SyntheticIdentityDetectionService service;
    
    @BeforeEach
    void setUp() {
        service = new SyntheticIdentityDetectionService();
    }
    
    @Test
    void testVerifyIdentity_LowRisk() {
        VerificationRequest request = createLowRiskRequest();
        
        VerificationResponse response = service.verifyIdentity(request);
        
        assertNotNull(response);
        assertNotNull(response.getVerificationId());
        assertEquals(VerificationResponse.Decision.APPROVE, response.getDecision());
        assertTrue(response.getRiskScore() < 30);
    }
    
    @Test
    void testVerifyIdentity_HighRisk() {
        VerificationRequest request = createHighRiskRequest();
        
        VerificationResponse response = service.verifyIdentity(request);
        
        assertNotNull(response);
        assertEquals(VerificationResponse.Decision.DECLINE, response.getDecision());
        assertTrue(response.getRiskScore() > 70);
    }
    
    @Test
    void testVerifyIdentity_MediumRisk() {
        VerificationRequest request = createMediumRiskRequest();
        
        VerificationResponse response = service.verifyIdentity(request);
        
        assertNotNull(response);
        assertEquals(VerificationResponse.Decision.REVIEW, response.getDecision());
        assertTrue(response.getRiskScore() >= 30 && response.getRiskScore() < 70);
    }
    
    private VerificationRequest createLowRiskRequest() {
        IdentityData identity = new IdentityData();
        identity.setName("John Doe");
        identity.setSsn("123-45-6789");
        identity.setDateOfBirth("1990-01-01");
        identity.setEmail("john.doe@example.com");
        identity.setPhoneNumber("5551234567");
        
        BehavioralData behavioral = new BehavioralData();
        behavioral.setSessionDuration(30000L);
        behavioral.setClickCount(50);
        behavioral.setMouseMovements(createNaturalMouseMovements());
        behavioral.setTypingPatterns(createNaturalTypingPatterns());
        
        VerificationRequest request = new VerificationRequest();
        request.setSessionId("test-session-1");
        request.setIdentityData(identity);
        request.setBehavioralData(behavioral);
        request.setDocumentType("drivers_license");
        request.setDocumentImageBase64("valid_document_data_here");
        
        return request;
    }
    
    private VerificationRequest createHighRiskRequest() {
        IdentityData identity = new IdentityData();
        identity.setName("John123");  // Numbers in name
        identity.setSsn("000-45-6789");  // Invalid SSN
        identity.setDateOfBirth("1990-01-01");
        identity.setEmail("test+fake@example.com");  // Email alias
        identity.setPhoneNumber("1111111111");  // Repetitive
        
        BehavioralData behavioral = new BehavioralData();
        behavioral.setSessionDuration(2000L);  // Too fast
        behavioral.setClickCount(5);
        behavioral.setMouseMovements(createBotLikeMouseMovements());
        
        VerificationRequest request = new VerificationRequest();
        request.setSessionId("test-session-2");
        request.setIdentityData(identity);
        request.setBehavioralData(behavioral);
        
        return request;
    }
    
    private VerificationRequest createMediumRiskRequest() {
        IdentityData identity = new IdentityData();
        identity.setName("Jane Smith");
        identity.setSsn("123-45-6789");
        identity.setDateOfBirth("1990-01-01");
        identity.setEmail("jane.smith12345@example.com");  // Suspicious pattern
        
        BehavioralData behavioral = new BehavioralData();
        behavioral.setSessionDuration(15000L);
        behavioral.setMouseMovements(createNaturalMouseMovements());
        
        VerificationRequest request = new VerificationRequest();
        request.setSessionId("test-session-3");
        request.setIdentityData(identity);
        request.setBehavioralData(behavioral);
        request.setDocumentType("passport");
        request.setDocumentImageBase64("doc");  // Too short
        
        return request;
    }
    
    private List<BehavioralData.MouseMovement> createNaturalMouseMovements() {
        List<BehavioralData.MouseMovement> movements = new ArrayList<>();
        for (int i = 0; i < 20; i++) {
            movements.add(new BehavioralData.MouseMovement(
                    (long) i * 100,
                    (int) (Math.random() * 100 + i * 10),
                    (int) (Math.random() * 100 + i * 5),
                    "move"
            ));
        }
        return movements;
    }
    
    private List<BehavioralData.MouseMovement> createBotLikeMouseMovements() {
        List<BehavioralData.MouseMovement> movements = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            movements.add(new BehavioralData.MouseMovement(
                    (long) i * 100,
                    i * 10,
                    i * 10,
                    "move"
            ));
        }
        return movements;
    }
    
    private List<BehavioralData.TypingPattern> createNaturalTypingPatterns() {
        List<BehavioralData.TypingPattern> patterns = new ArrayList<>();
        patterns.add(new BehavioralData.TypingPattern("a", 100L, 80));
        patterns.add(new BehavioralData.TypingPattern("b", 250L, 120));
        patterns.add(new BehavioralData.TypingPattern("c", 420L, 95));
        patterns.add(new BehavioralData.TypingPattern("d", 600L, 110));
        return patterns;
    }
}
