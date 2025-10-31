package rw.ac.rca.blooddonation.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import rw.ac.rca.blooddonation.dto.donor.DonorRegistrationRequest;
import rw.ac.rca.blooddonation.exception.ResourceNotFoundException;
import rw.ac.rca.blooddonation.model.Donor;
import rw.ac.rca.blooddonation.model.auth.User;
import rw.ac.rca.blooddonation.model.enums.BloodType;
import rw.ac.rca.blooddonation.repository.DonorRepository;
import rw.ac.rca.blooddonation.repository.auth.UserRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class DonorService {
    
    private final DonorRepository donorRepository;
    private final UserRepository userRepository;
    
    public Donor createDonor(Long userId, Donor donor) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));
        
        if (donorRepository.existsByUserId(userId)) {
            throw new IllegalStateException("Donor profile already exists for this user");
        }
        
        donor.setUser(user);
        user.setDonor(donor);
        
        return donorRepository.save(donor);
    }
    
    public Donor getDonorById(Long id) {
        return donorRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Donor not found with id: " + id));
    }
    
    public Donor getDonorByUserId(Long userId) {
        return donorRepository.findByUserId(userId)
            .orElseThrow(() -> new ResourceNotFoundException("Donor not found for user id: " + userId));
    }
    
    public Donor getDonorWithDonations(Long id) {
        return donorRepository.findByIdWithDonations(id)
            .orElseThrow(() -> new ResourceNotFoundException("Donor not found with id: " + id));
    }
    
    public List<Donor> getDonorsByBloodType(BloodType bloodType) {
        return donorRepository.findByBloodType(bloodType);
    }
    
    public List<Donor> getEligibleDonors(boolean eligible) {
        return donorRepository.findByEligible(eligible);
    }
    
    public List<Donor> getEligibleDonorsByBloodType(BloodType bloodType) {
        LocalDate minDate = LocalDate.now().minusMonths(3);
        return donorRepository.findEligibleDonorsByBloodType(bloodType, minDate);
    }
    
    public Page<Donor> getDonorsByBloodType(BloodType bloodType, Pageable pageable) {
        return donorRepository.findByBloodType(bloodType, pageable);
    }
    
    public List<Donor> getDonorsByBloodTypeSorted(BloodType bloodType, Sort sort) {
        return donorRepository.findByBloodType(bloodType, sort);
    }
    
    public Donor updateDonor(Long id, Donor donorDetails) {
        Donor donor = getDonorById(id);
        
        donor.setBloodType(donorDetails.getBloodType());
        donor.setDateOfBirth(donorDetails.getDateOfBirth());
        donor.setWeight(donorDetails.getWeight());
        donor.setHeight(donorDetails.getHeight());
        donor.setEligible(donorDetails.isEligible());
        donor.setMedicalConditions(donorDetails.getMedicalConditions());
        donor.setAllergies(donorDetails.getAllergies());
        
        return donorRepository.save(donor);
    }
    
    public void deleteDonor(Long id) {
        Donor donor = getDonorById(id);
        donorRepository.delete(donor);
    }
    
    public Long countEligibleDonorsByBloodType(BloodType bloodType) {
        return donorRepository.countEligibleDonorsByBloodType(bloodType);
    }
    
    public Donor registerDonor(DonorRegistrationRequest request) {
        User user = userRepository.findById(request.getUserId())
            .orElseThrow(() -> new ResourceNotFoundException("User", "id", request.getUserId()));
        
        if (donorRepository.existsByUserId(request.getUserId())) {
            throw new IllegalStateException("Donor profile already exists for this user");
        }
        
        Donor donor = new Donor();
        donor.setUser(user);
        donor.setBloodType(request.getBloodType());
        donor.setDateOfBirth(request.getDateOfBirth());
        donor.setWeight(request.getWeight());
        donor.setHeight(request.getHeight());
        donor.setEligible(true);
        donor.setMedicalConditions(request.getMedicalConditions());
        donor.setAllergies(request.getAllergies());
        
        user.setDonor(donor);
        
        return donorRepository.save(donor);
    }
    
    public Page<Donor> getAllDonors(Pageable pageable) {
        return donorRepository.findAll(pageable);
    }
    
    public List<Donor> getEligibleDonors() {
        return donorRepository.findByEligible(true);
    }
    
    public Long countDonorsByBloodType(BloodType bloodType) {
        return donorRepository.countByBloodType(bloodType);
    }
    
    public Donor updateDonorEligibility(Long id, Boolean eligible) {
        Donor donor = getDonorById(id);
        donor.setEligible(eligible);
        return donorRepository.save(donor);
    }
    
    public Donor updateDonor(Long id, DonorRegistrationRequest request) {
        Donor donor = getDonorById(id);
        
        if (request.getBloodType() != null) {
            donor.setBloodType(request.getBloodType());
        }
        if (request.getDateOfBirth() != null) {
            donor.setDateOfBirth(request.getDateOfBirth());
        }
        if (request.getWeight() != null) {
            donor.setWeight(request.getWeight());
        }
        if (request.getHeight() != null) {
            donor.setHeight(request.getHeight());
        }
        if (request.getMedicalConditions() != null) {
            donor.setMedicalConditions(request.getMedicalConditions());
        }
        if (request.getAllergies() != null) {
            donor.setAllergies(request.getAllergies());
        }
        
        return donorRepository.save(donor);
    }
}
