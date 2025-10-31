package rw.ac.rca.blooddonation.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import rw.ac.rca.blooddonation.dto.auth.AdminCreateUserRequest;
import rw.ac.rca.blooddonation.exception.ResourceNotFoundException;
import rw.ac.rca.blooddonation.model.auth.Role;
import rw.ac.rca.blooddonation.model.auth.User;
import rw.ac.rca.blooddonation.model.enums.RoleType;
import rw.ac.rca.blooddonation.model.location.Village;
import rw.ac.rca.blooddonation.repository.auth.RoleRepository;
import rw.ac.rca.blooddonation.repository.auth.UserRepository;
import rw.ac.rca.blooddonation.repository.location.VillageRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class UserService {
    
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final VillageRepository villageRepository;
    private final PasswordEncoder passwordEncoder;
    
    public User createUser(User user, Long villageId, List<RoleType> roleTypes) {
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new IllegalStateException("User with email " + user.getEmail() + " already exists");
        }
        
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        
        if (villageId != null) {
            Village village = villageRepository.findById(villageId)
                .orElseThrow(() -> new ResourceNotFoundException("Village not found with id: " + villageId));
            user.setVillage(village);
        }
        
        for (RoleType roleType : roleTypes) {
            Role role = roleRepository.findByName(roleType)
                .orElseThrow(() -> new ResourceNotFoundException("Role not found: " + roleType));
            user.addRole(role);
        }
        
        return userRepository.save(user);
    }
    
    public User createUserWithRoles(AdminCreateUserRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalStateException("User with email " + request.getEmail() + " already exists");
        }
        
        User user = new User();
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setPhoneNumber(request.getPhoneNumber());
        user.setGender(request.getGender());
        user.setEnabled(request.getEnabled());
        
        if (request.getSkipEmailVerification()) {
            user.setEmailVerificationToken(null);
            user.setEmailVerificationTokenExpiry(null);
        }
        
        for (RoleType roleType : request.getRoles()) {
            Role role = roleRepository.findByName(roleType)
                .orElseThrow(() -> new ResourceNotFoundException("Role", "name", roleType));
            user.addRole(role);
        }
        
        return userRepository.save(user);
    }
    
    public User getUserById(Long id) {
        return userRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
    }
    
    public User getUserWithRoles(Long id) {
        return userRepository.findByIdWithRoles(id)
            .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
    }
    
    public User getUserWithDonor(Long id) {
        return userRepository.findByIdWithDonor(id)
            .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
    }
    
    public User getUserWithFullLocation(Long id) {
        return userRepository.findByIdWithFullLocation(id)
            .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
    }
    
    public List<User> getUsersByProvinceCode(String code) {
        return userRepository.findByProvinceCode(code);
    }
    
    public List<User> getUsersByProvinceName(String name) {
        return userRepository.findByProvinceName(name);
    }
    
    public Page<User> getUsersByProvinceCode(String code, Pageable pageable) {
        return userRepository.findByProvinceCode(code, pageable);
    }
    
    public List<User> getUsersByVillageId(Long villageId) {
        return userRepository.findByVillageId(villageId);
    }
    
    public Page<User> getAllUsers(Pageable pageable) {
        return userRepository.findAll(pageable);
    }
    
    public User updateUser(Long id, User userDetails) {
        User user = getUserById(id);
        
        user.setFirstName(userDetails.getFirstName());
        user.setLastName(userDetails.getLastName());
        user.setPhoneNumber(userDetails.getPhoneNumber());
        user.setGender(userDetails.getGender());
        user.setNationalId(userDetails.getNationalId());
        
        return userRepository.save(user);
    }
    
    public User addRoleToUser(Long userId, RoleType roleType) {
        User user = getUserWithRoles(userId);
        Role role = roleRepository.findByName(roleType)
            .orElseThrow(() -> new ResourceNotFoundException("Role not found: " + roleType));
        
        user.addRole(role);
        
        return userRepository.save(user);
    }
    
    public User removeRoleFromUser(Long userId, RoleType roleType) {
        User user = getUserWithRoles(userId);
        Role role = roleRepository.findByName(roleType)
            .orElseThrow(() -> new ResourceNotFoundException("Role not found: " + roleType));
        
        user.removeRole(role);
        
        return userRepository.save(user);
    }
    
    public void deleteUser(Long id) {
        User user = getUserById(id);
        userRepository.delete(user);
    }
    
    public Long countUsersByProvinceId(Long provinceId) {
        return userRepository.countByProvinceId(provinceId);
    }
    
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
            .orElseThrow(() -> new ResourceNotFoundException("User", "email", email));
    }
    
    public List<User> getUsersByVillage(Long villageId) {
        return userRepository.findByVillageId(villageId);
    }
    
    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }
}
