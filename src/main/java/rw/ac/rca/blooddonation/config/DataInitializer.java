package rw.ac.rca.blooddonation.config;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import rw.ac.rca.blooddonation.model.auth.Role;
import rw.ac.rca.blooddonation.model.auth.User;
import rw.ac.rca.blooddonation.model.enums.Gender;
import rw.ac.rca.blooddonation.model.enums.RoleType;
import rw.ac.rca.blooddonation.repository.auth.RoleRepository;
import rw.ac.rca.blooddonation.repository.auth.UserRepository;

import java.util.Arrays;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {
    
    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    
    @Override
    public void run(String... args) {
        initializeRoles();
        initializeAdminAccount();
    }
    
    private void initializeRoles() {
        if (roleRepository.count() == 0) {
            log.info("Initializing default roles...");
            
            Arrays.stream(RoleType.values()).forEach(roleType -> {
                if (!roleRepository.existsByName(roleType)) {
                    Role role = new Role();
                    role.setName(roleType);
                    role.setDescription(getDescriptionForRole(roleType));
                    roleRepository.save(role);
                    log.info("Created role: {}", roleType);
                }
            });
            
            log.info("Default roles initialized successfully");
        }
    }
    
    private void initializeAdminAccount() {
        String adminEmail = "admin@blooddonation.rw";
        
        if (!userRepository.existsByEmail(adminEmail)) {
            log.info("Creating default admin account...");
            
            Role adminRole = roleRepository.findByName(RoleType.ROLE_ADMIN)
                    .orElseThrow(() -> new RuntimeException("Admin role not found"));
            
            User admin = new User();
            admin.setFirstName("System");
            admin.setLastName("Administrator");
            admin.setEmail(adminEmail);
            admin.setPassword(passwordEncoder.encode("Admin@123"));
            admin.setPhoneNumber("+250788000000");
            admin.setGender(Gender.OTHER);
            admin.setEnabled(true);
            admin.setTwoFactorEnabled(false);
            admin.getRoles().add(adminRole);
            
            userRepository.save(admin);
            
            log.info("Default admin account created successfully");
            log.info("Email: {}", adminEmail);
            log.info("Password: Admin@123");
            log.info("IMPORTANT: Please change the password after first login!");
        }
    }
    
    private String getDescriptionForRole(RoleType roleType) {
        return switch (roleType) {
            case ROLE_ADMIN -> "System administrator with full access";
            case ROLE_DONOR -> "Blood donor user";
            case ROLE_HOSPITAL_STAFF -> "Hospital staff member";
            case ROLE_BLOOD_BANK_STAFF -> "Blood bank staff member";
            case ROLE_USER -> "Regular system user";
        };
    }
}
