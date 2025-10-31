package rw.ac.rca.blooddonation.dto.donor;

import jakarta.validation.constraints.*;
import lombok.Data;
import rw.ac.rca.blooddonation.model.enums.BloodType;
import rw.ac.rca.blooddonation.model.enums.Gender;

import java.time.LocalDate;

@Data
public class DonorRegistrationRequest {
    @NotNull(message = "User ID is required")
    private Long userId;

    @NotNull(message = "Blood type is required")
    private BloodType bloodType;

    @NotNull(message = "Date of birth is required")
    @Past(message = "Date of birth must be in the past")
    private LocalDate dateOfBirth;

    @NotNull(message = "Gender is required")
    private Gender gender;

    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = "^\\+?[0-9]{10,15}$", message = "Invalid phone number format")
    private String phoneNumber;

    @Min(value = 30, message = "Weight must be at least 30 kg")
    @Max(value = 300, message = "Weight must not exceed 300 kg")
    private Double weight;

    // Add these fields
    @Min(value = 50, message = "Height must be at least 50 cm")
    @Max(value = 250, message = "Height must not exceed 250 cm")
    private Double height;

    private String medicalHistory;
    
    private String medicalConditions;  // Add this
    
    private String allergies;  // Add this
    
    private Boolean isEligible = true;
}