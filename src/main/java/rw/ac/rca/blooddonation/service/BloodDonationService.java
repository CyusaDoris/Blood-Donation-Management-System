package rw.ac.rca.blooddonation.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import rw.ac.rca.blooddonation.dto.donation.BloodDonationRequest;
import rw.ac.rca.blooddonation.exception.ResourceNotFoundException;
import rw.ac.rca.blooddonation.model.BloodDonation;
import rw.ac.rca.blooddonation.model.Donor;
import rw.ac.rca.blooddonation.model.enums.BloodType;
import rw.ac.rca.blooddonation.model.enums.DonationStatus;
import rw.ac.rca.blooddonation.repository.BloodDonationRepository;
import rw.ac.rca.blooddonation.repository.DonorRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class BloodDonationService {
    
    private final BloodDonationRepository bloodDonationRepository;
    private final DonorRepository donorRepository;
    
    // CREATE - Demonstrates MANY-TO-ONE relationship (BloodDonation → Donor)
    public BloodDonation createDonation(Long donorId, BloodDonation donation) {
        Donor donor = donorRepository.findById(donorId)
            .orElseThrow(() -> new ResourceNotFoundException("Donor not found with id: " + donorId));
        
        // Set MANY-TO-ONE relationship
        donation.setDonor(donor);
        
        // Use helper method to maintain bidirectional ONE-TO-MANY relationship
        donor.addDonation(donation);
        
        return bloodDonationRepository.save(donation);
    }
    
    // READ
    public BloodDonation getDonationById(Long id) {
        return bloodDonationRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Blood donation not found with id: " + id));
    }
    
    public List<BloodDonation> getDonationsByDonorId(Long donorId) {
        return bloodDonationRepository.findByDonorId(donorId);
    }
    
    public List<BloodDonation> getDonationsByBloodType(BloodType bloodType) {
        return bloodDonationRepository.findByBloodType(bloodType);
    }
    
    public List<BloodDonation> getDonationsByStatus(DonationStatus status) {
        return bloodDonationRepository.findByStatus(status);
    }
    
    public List<BloodDonation> getDonationsByDateRange(LocalDateTime start, LocalDateTime end) {
        return bloodDonationRepository.findByDonationDateBetween(start, end);
    }
    
    // Pagination
    public Page<BloodDonation> getDonationsByDonorId(Long donorId, Pageable pageable) {
        return bloodDonationRepository.findByDonorId(donorId, pageable);
    }
    
    public Page<BloodDonation> getDonationsByStatus(DonationStatus status, Pageable pageable) {
        return bloodDonationRepository.findByStatus(status, pageable);
    }
    
    // Sorting
    public List<BloodDonation> getDonationsByDonorIdSorted(Long donorId, Sort sort) {
        return bloodDonationRepository.findByDonorId(donorId, sort);
    }
    
    // UPDATE
    public BloodDonation updateDonation(Long id, BloodDonation donationDetails) {
        BloodDonation donation = getDonationById(id);
        
        donation.setStatus(donationDetails.getStatus());
        donation.setQuantity(donationDetails.getQuantity());
        donation.setNotes(donationDetails.getNotes());
        donation.setTestResults(donationDetails.getTestResults());
        donation.setTestPassed(donationDetails.isTestPassed());
        
        // Update donor's last donation date if completed
        if (donationDetails.getStatus() == DonationStatus.COMPLETED) {
            Donor donor = donation.getDonor();
            donor.setLastDonationDate(donation.getDonationDate().toLocalDate());
            donorRepository.save(donor);
        }
        
        return bloodDonationRepository.save(donation);
    }
    
    // DELETE
    public void deleteDonation(Long id) {
        BloodDonation donation = getDonationById(id);
        
        // Remove from donor's collection using helper method
        Donor donor = donation.getDonor();
        donor.removeDonation(donation);
        
        bloodDonationRepository.delete(donation);
    }
    
    // Statistics
    public Double getTotalQuantityByBloodType(BloodType bloodType) {
        return bloodDonationRepository.getTotalQuantityByBloodType(bloodType);
    }
    
    public Long countByDonorIdAndStatus(Long donorId, DonationStatus status) {
        return bloodDonationRepository.countByDonorIdAndStatus(donorId, status);
    }
    
    public BloodDonation recordDonation(BloodDonationRequest request) {
        Donor donor = donorRepository.findById(request.getDonorId())
            .orElseThrow(() -> new ResourceNotFoundException("Donor", "id", request.getDonorId()));
        
        BloodDonation donation = new BloodDonation();
        donation.setDonor(donor);
        donation.setBloodType(request.getBloodType());
        donation.setQuantity(request.getQuantity());
        donation.setDonationDate(request.getDonationDate() != null ? request.getDonationDate() : LocalDateTime.now());
        donation.setStatus(DonationStatus.PENDING);
        donation.setNotes(request.getNotes());
        
        donor.addDonation(donation);
        return bloodDonationRepository.save(donation);
    }
    
    public Page<BloodDonation> getAllDonations(Pageable pageable) {
        return bloodDonationRepository.findAll(pageable);
    }
    
    public Double getTotalQuantityByDonor(Long donorId) {
        return bloodDonationRepository.getTotalQuantityByDonor(donorId);
    }
    
    public BloodDonation updateDonationStatus(Long id, DonationStatus status) {
        BloodDonation donation = getDonationById(id);
        donation.setStatus(status);
        
        if (status == DonationStatus.COMPLETED) {
            Donor donor = donation.getDonor();
            donor.setLastDonationDate(donation.getDonationDate().toLocalDate());
            donorRepository.save(donor);
        }
        
        return bloodDonationRepository.save(donation);
    }
    
    public BloodDonation updateDonation(Long id, BloodDonationRequest request) {
        BloodDonation donation = getDonationById(id);
        
        if (request.getQuantity() != null) {
            donation.setQuantity(request.getQuantity());
        }
        if (request.getNotes() != null) {
            donation.setNotes(request.getNotes());
        }
        if (request.getDonationDate() != null) {
            donation.setDonationDate(request.getDonationDate());
        }
        
        return bloodDonationRepository.save(donation);
    }
}
