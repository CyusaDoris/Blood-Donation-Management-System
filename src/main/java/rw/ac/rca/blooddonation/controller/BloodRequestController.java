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
import rw.ac.rca.blooddonation.dto.request.BloodRequestDTO;
import rw.ac.rca.blooddonation.model.BloodRequest;
import rw.ac.rca.blooddonation.model.enums.BloodType;
import rw.ac.rca.blooddonation.model.enums.RequestStatus;
import rw.ac.rca.blooddonation.service.BloodRequestService;

import java.util.List;

@RestController
@RequestMapping("/api/blood-requests")
@RequiredArgsConstructor
public class BloodRequestController {

    private final BloodRequestService bloodRequestService;

    @PostMapping
    @PreAuthorize("hasAnyRole('HOSPITAL_STAFF', 'ADMIN')")
    public ResponseEntity<ApiResponse<BloodRequest>> createBloodRequest(@Valid @RequestBody BloodRequestDTO request) {
        BloodRequest bloodRequest = bloodRequestService.createBloodRequest(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Blood request created successfully", bloodRequest));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('HOSPITAL_STAFF', 'BLOOD_BANK_STAFF', 'ADMIN')")
    public ResponseEntity<ApiResponse<Page<BloodRequest>>> getAllBloodRequests(
            @PageableDefault(size = 10, sort = "requiredDate", direction = Sort.Direction.ASC) Pageable pageable) {
        Page<BloodRequest> requests = bloodRequestService.getAllBloodRequests(pageable);
        return ResponseEntity.ok(ApiResponse.success("Blood requests retrieved successfully", requests));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOSPITAL_STAFF', 'BLOOD_BANK_STAFF', 'ADMIN')")
    public ResponseEntity<ApiResponse<BloodRequest>> getBloodRequestById(@PathVariable Long id) {
        BloodRequest request = bloodRequestService.getBloodRequestById(id);
        return ResponseEntity.ok(ApiResponse.success("Blood request found", request));
    }

    @GetMapping("/hospital/{hospitalId}")
    @PreAuthorize("hasAnyRole('HOSPITAL_STAFF', 'BLOOD_BANK_STAFF', 'ADMIN')")
    public ResponseEntity<ApiResponse<List<BloodRequest>>> getRequestsByHospital(@PathVariable Long hospitalId) {
        List<BloodRequest> requests = bloodRequestService.getRequestsByHospital(hospitalId);
        return ResponseEntity.ok(ApiResponse.success("Requests for hospital retrieved", requests));
    }

    @GetMapping("/blood-type/{bloodType}")
    @PreAuthorize("hasAnyRole('BLOOD_BANK_STAFF', 'ADMIN')")
    public ResponseEntity<ApiResponse<List<BloodRequest>>> getRequestsByBloodType(@PathVariable BloodType bloodType) {
        List<BloodRequest> requests = bloodRequestService.getRequestsByBloodType(bloodType);
        return ResponseEntity.ok(ApiResponse.success("Requests for blood type retrieved", requests));
    }

    @GetMapping("/status/{status}")
    @PreAuthorize("hasAnyRole('HOSPITAL_STAFF', 'BLOOD_BANK_STAFF', 'ADMIN')")
    public ResponseEntity<ApiResponse<List<BloodRequest>>> getRequestsByStatus(@PathVariable RequestStatus status) {
        List<BloodRequest> requests = bloodRequestService.getRequestsByStatus(status);
        return ResponseEntity.ok(ApiResponse.success("Requests with status retrieved", requests));
    }

    @GetMapping("/pending")
    @PreAuthorize("hasAnyRole('BLOOD_BANK_STAFF', 'ADMIN')")
    public ResponseEntity<ApiResponse<List<BloodRequest>>> getPendingRequests() {
        List<BloodRequest> requests = bloodRequestService.getPendingRequests();
        return ResponseEntity.ok(ApiResponse.success("Pending requests retrieved", requests));
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasAnyRole('BLOOD_BANK_STAFF', 'ADMIN')")
    public ResponseEntity<ApiResponse<BloodRequest>> updateRequestStatus(
            @PathVariable Long id,
            @RequestParam RequestStatus status) {
        BloodRequest request = bloodRequestService.updateRequestStatus(id, status);
        return ResponseEntity.ok(ApiResponse.success("Request status updated", request));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOSPITAL_STAFF', 'ADMIN')")
    public ResponseEntity<ApiResponse<BloodRequest>> updateBloodRequest(
            @PathVariable Long id,
            @Valid @RequestBody BloodRequestDTO requestDTO) {
        BloodRequest request = bloodRequestService.updateBloodRequest(id, requestDTO);
        return ResponseEntity.ok(ApiResponse.success("Blood request updated successfully", request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteBloodRequest(@PathVariable Long id) {
        bloodRequestService.deleteBloodRequest(id);
        return ResponseEntity.ok(ApiResponse.success("Blood request deleted successfully", null));
    }
}
