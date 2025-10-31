package rw.ac.rca.blooddonation.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import rw.ac.rca.blooddonation.dto.ApiResponse;
import rw.ac.rca.blooddonation.dto.donation.BloodDonationRequest;
import rw.ac.rca.blooddonation.model.BloodDonation;
import rw.ac.rca.blooddonation.model.enums.DonationStatus;
import rw.ac.rca.blooddonation.service.BloodDonationService;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/donations")
@RequiredArgsConstructor
public class BloodDonationController {

    private final BloodDonationService bloodDonationService;

    @PostMapping
    @PreAuthorize("hasAnyRole('BLOOD_BANK_STAFF', 'ADMIN')")
    public ResponseEntity<ApiResponse<BloodDonation>> recordDonation(@Valid @RequestBody BloodDonationRequest request) {
        BloodDonation donation = bloodDonationService.recordDonation(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Blood donation recorded successfully", donation));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('BLOOD_BANK_STAFF', 'ADMIN', 'DONOR')")
    public ResponseEntity<ApiResponse<Page<BloodDonation>>> getAllDonations(
            @PageableDefault(size = 10, sort = "donationDate", direction = Sort.Direction.DESC) Pageable pageable) {
        Page<BloodDonation> donations = bloodDonationService.getAllDonations(pageable);
        return ResponseEntity.ok(ApiResponse.success("Donations retrieved successfully", donations));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('BLOOD_BANK_STAFF', 'ADMIN', 'DONOR')")
    public ResponseEntity<ApiResponse<BloodDonation>> getDonationById(@PathVariable Long id) {
        BloodDonation donation = bloodDonationService.getDonationById(id);
        return ResponseEntity.ok(ApiResponse.success("Donation found", donation));
    }

    @GetMapping("/donor/{donorId}")
    @PreAuthorize("hasAnyRole('BLOOD_BANK_STAFF', 'ADMIN', 'DONOR')")
    public ResponseEntity<ApiResponse<List<BloodDonation>>> getDonationsByDonorId(@PathVariable Long donorId) {
        List<BloodDonation> donations = bloodDonationService.getDonationsByDonorId(donorId);
        return ResponseEntity.ok(ApiResponse.success("Donations for donor retrieved", donations));
    }

    @GetMapping("/status/{status}")
    @PreAuthorize("hasAnyRole('BLOOD_BANK_STAFF', 'ADMIN')")
    public ResponseEntity<ApiResponse<List<BloodDonation>>> getDonationsByStatus(@PathVariable DonationStatus status) {
        List<BloodDonation> donations = bloodDonationService.getDonationsByStatus(status);
        return ResponseEntity.ok(ApiResponse.success("Donations with status " + status + " found", donations));
    }

    @GetMapping("/date-range")
    @PreAuthorize("hasAnyRole('BLOOD_BANK_STAFF', 'ADMIN')")
    public ResponseEntity<ApiResponse<List<BloodDonation>>> getDonationsByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        List<BloodDonation> donations = bloodDonationService.getDonationsByDateRange(startDate, endDate);
        return ResponseEntity.ok(ApiResponse.success("Donations in date range retrieved", donations));
    }

   @GetMapping("/donor/{donorId}/total-quantity")
@PreAuthorize("hasAnyRole('BLOOD_BANK_STAFF', 'ADMIN', 'DONOR')")
public ResponseEntity<ApiResponse<Integer>> getTotalQuantityByDonor(@PathVariable Long donorId) {
    Double totalQuantity = bloodDonationService.getTotalQuantityByDonor(donorId);
    return ResponseEntity.ok(ApiResponse.success("Total quantity calculated", 
            totalQuantity != null ? totalQuantity.intValue() : 0));
}

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasAnyRole('BLOOD_BANK_STAFF', 'ADMIN')")
    public ResponseEntity<ApiResponse<BloodDonation>> updateDonationStatus(
            @PathVariable Long id,
            @RequestParam DonationStatus status) {
        BloodDonation donation = bloodDonationService.updateDonationStatus(id, status);
        return ResponseEntity.ok(ApiResponse.success("Donation status updated", donation));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('BLOOD_BANK_STAFF', 'ADMIN')")
    public ResponseEntity<ApiResponse<BloodDonation>> updateDonation(
            @PathVariable Long id,
            @Valid @RequestBody BloodDonationRequest request) {
        BloodDonation donation = bloodDonationService.updateDonation(id, request);
        return ResponseEntity.ok(ApiResponse.success("Donation updated successfully", donation));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteDonation(@PathVariable Long id) {
        bloodDonationService.deleteDonation(id);
        return ResponseEntity.ok(ApiResponse.success("Donation deleted successfully", null));
    }
}
