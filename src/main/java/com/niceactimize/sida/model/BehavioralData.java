package com.niceactimize.sida.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

/**
 * Behavioral biometrics data model
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BehavioralData {
    
    private List<MouseMovement> mouseMovements;
    
    private List<TypingPattern> typingPatterns;
    
    private Map<String, Object> deviceFingerprint;
    
    private Long sessionDuration;
    
    private Integer clickCount;
    
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class MouseMovement {
        private Long timestamp;
        private Integer x;
        private Integer y;
        private String action; // click, move, scroll
    }
    
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class TypingPattern {
        private String key;
        private Long timestamp;
        private Integer duration;
    }
}
