package rw.ac.rca.blooddonation.dto.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import rw.ac.rca.blooddonation.model.enums.Gender;
import rw.ac.rca.blooddonation.model.enums.RoleType;

import java.util.Set;

@Data
public class AdminCreateUserRequest {
    
    @NotBlank(message = "First name is required")
    private String firstName;
    
    @NotBlank(message = "Last name is required")
    private String lastName;
    
    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    private String email;
    
    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must be at least 6 characters")
    private String password;
    
    private String phoneNumber;
    
    private Gender gender;
    
    @NotNull(message = "At least one role is required")
    private Set<RoleType> roles;
    
    private Boolean enabled = true;
    
    private Boolean skipEmailVerification = false;
}
