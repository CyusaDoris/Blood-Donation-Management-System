package rw.ac.rca.blooddonation.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import rw.ac.rca.blooddonation.dto.ApiResponse;
import rw.ac.rca.blooddonation.dto.donor.DonorRegistrationRequest;
import rw.ac.rca.blooddonation.model.Donor;
import rw.ac.rca.blooddonation.model.enums.BloodType;
import rw.ac.rca.blooddonation.service.DonorService;

import java.util.List;

@RestController
@RequestMapping("/api/donors")
@RequiredArgsConstructor
public class DonorController {

    private final DonorService donorService;

    @PostMapping
    @PreAuthorize("hasAnyRole('DONOR', 'ADMIN')")
    public ResponseEntity<ApiResponse<Donor>> registerDonor(@Valid @RequestBody DonorRegistrationRequest request) {
        Donor donor = donorService.registerDonor(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Donor registered successfully", donor));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('BLOOD_BANK_STAFF', 'ADMIN', 'HOSPITAL_STAFF')")
    public ResponseEntity<ApiResponse<Page<Donor>>> getAllDonors(
            @PageableDefault(size = 10, sort = "id", direction = Sort.Direction.ASC) Pageable pageable) {
        Page<Donor> donors = donorService.getAllDonors(pageable);
        return ResponseEntity.ok(ApiResponse.success("Donors retrieved successfully", donors));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('DONOR', 'BLOOD_BANK_STAFF', 'ADMIN')")
    public ResponseEntity<ApiResponse<Donor>> getDonorById(@PathVariable Long id) {
        Donor donor = donorService.getDonorById(id);
        return ResponseEntity.ok(ApiResponse.success("Donor found", donor));
    }

    @GetMapping("/user/{userId}")
    @PreAuthorize("hasAnyRole('DONOR', 'BLOOD_BANK_STAFF', 'ADMIN')")
    public ResponseEntity<ApiResponse<Donor>> getDonorByUserId(@PathVariable Long userId) {
        Donor donor = donorService.getDonorByUserId(userId);
        return ResponseEntity.ok(ApiResponse.success("Donor found", donor));
    }

    @GetMapping("/blood-type/{bloodType}")
    @PreAuthorize("hasAnyRole('BLOOD_BANK_STAFF', 'ADMIN', 'HOSPITAL_STAFF')")
    public ResponseEntity<ApiResponse<List<Donor>>> getDonorsByBloodType(@PathVariable BloodType bloodType) {
        List<Donor> donors = donorService.getDonorsByBloodType(bloodType);
        return ResponseEntity.ok(ApiResponse.success("Donors with blood type " + bloodType + " found", donors));
    }

    @GetMapping("/eligible")
    @PreAuthorize("hasAnyRole('BLOOD_BANK_STAFF', 'ADMIN')")
    public ResponseEntity<ApiResponse<List<Donor>>> getEligibleDonors() {
        List<Donor> donors = donorService.getEligibleDonors();
        return ResponseEntity.ok(ApiResponse.success("Eligible donors retrieved", donors));
    }

    @GetMapping("/count/blood-type/{bloodType}")
    @PreAuthorize("hasAnyRole('BLOOD_BANK_STAFF', 'ADMIN')")
    public ResponseEntity<ApiResponse<Long>> countDonorsByBloodType(@PathVariable BloodType bloodType) {
        Long count = donorService.countDonorsByBloodType(bloodType);
        return ResponseEntity.ok(ApiResponse.success("Count retrieved", count));
    }

    @PatchMapping("/{id}/eligibility")
    @PreAuthorize("hasAnyRole('BLOOD_BANK_STAFF', 'ADMIN')")
    public ResponseEntity<ApiResponse<Donor>> updateDonorEligibility(
            @PathVariable Long id,
            @RequestParam Boolean isEligible) {
        Donor donor = donorService.updateDonorEligibility(id, isEligible);
        return ResponseEntity.ok(ApiResponse.success("Donor eligibility updated", donor));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('DONOR', 'ADMIN')")
    public ResponseEntity<ApiResponse<Donor>> updateDonor(
            @PathVariable Long id,
            @Valid @RequestBody DonorRegistrationRequest request) {
        Donor donor = donorService.updateDonor(id, request);
        return ResponseEntity.ok(ApiResponse.success("Donor updated successfully", donor));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteDonor(@PathVariable Long id) {
        donorService.deleteDonor(id);
        return ResponseEntity.ok(ApiResponse.success("Donor deleted successfully", null));
    }
}
