package rw.ac.rca.blooddonation.dto.hospital;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class HospitalRegistrationRequest {
    @NotBlank(message = "Hospital name is required")
    @Size(min = 3, max = 100, message = "Hospital name must be between 3 and 100 characters")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;
    private String code;
private String contactPerson;

    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = "^\\+?[0-9]{10,15}$", message = "Invalid phone number format")
    private String phoneNumber;

    @NotBlank(message = "Address is required")
    private String address;

    @NotNull(message = "District ID is required")
    private Long districtId;

    private String licenseNumber;
}
