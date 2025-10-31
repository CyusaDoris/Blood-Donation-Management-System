package rw.ac.rca.blooddonation.dto.donation;

import jakarta.validation.constraints.*;
import lombok.Data;
import rw.ac.rca.blooddonation.model.enums.BloodType;
import rw.ac.rca.blooddonation.model.enums.DonationStatus;

import java.time.LocalDateTime;

@Data
public class BloodDonationRequest {
    @NotNull(message = "Donor ID is required")
    private Long donorId;

    @NotNull(message = "Blood type is required")
    private BloodType bloodType;

    @NotNull(message = "Donation date is required")
    private LocalDateTime donationDate;

    @NotNull(message = "Quantity is required")
    @Min(value = 100, message = "Minimum donation quantity is 100ml")
    @Max(value = 500, message = "Maximum donation quantity is 500ml")
    private Double quantity;  // Changed from Integer quantityInMl to Double quantity

    private String location;

    private DonationStatus status = DonationStatus.COMPLETED;

    private String notes;
}