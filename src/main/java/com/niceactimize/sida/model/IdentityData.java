package com.niceactimize.sida.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Identity data model for verification requests
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class IdentityData {
    
    @NotBlank(message = "Name is required")
    private String name;
    
    @Pattern(regexp = "\\d{3}-\\d{2}-\\d{4}", message = "SSN must be in format XXX-XX-XXXX")
    private String ssn;
    
    @Pattern(regexp = "\\d{4}-\\d{2}-\\d{2}", message = "Date of birth must be in format YYYY-MM-DD")
    private String dateOfBirth;
    
    private Address address;
    
    private String email;
    
    private String phoneNumber;
}
