package rw.ac.rca.blooddonation.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;
import rw.ac.rca.blooddonation.model.enums.BloodType;
import rw.ac.rca.blooddonation.model.enums.RequestStatus;

import java.time.LocalDateTime;

@Data
public class BloodRequestDTO {
    @NotNull(message = "Hospital ID is required")
    private Long hospitalId;

    @NotNull(message = "Blood type is required")
    private BloodType bloodType;

    @NotNull(message = "Quantity is required")
    @Min(value = 100, message = "Minimum request quantity is 100ml")
    private Integer quantityInMl;

    @NotNull(message = "Required date is required")
    @Future(message = "Required date must be in the future")
    private LocalDateTime requiredDate;

    private RequestStatus status = RequestStatus.PENDING;

    @NotBlank(message = "Reason is required")
    private String reason;

    private String patientName;
}
