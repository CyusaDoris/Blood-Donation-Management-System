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
import rw.ac.rca.blooddonation.dto.hospital.HospitalRegistrationRequest;
import rw.ac.rca.blooddonation.model.Hospital;
import rw.ac.rca.blooddonation.service.HospitalService;

import java.util.List;

@RestController
@RequestMapping("/api/hospitals")
@RequiredArgsConstructor
public class HospitalController {

    private final HospitalService hospitalService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'BLOOD_BANK_STAFF')")
    public ResponseEntity<ApiResponse<Hospital>> registerHospital(@Valid @RequestBody HospitalRegistrationRequest request) {
        Hospital hospital = hospitalService.registerHospital(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Hospital registered successfully", hospital));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('HOSPITAL_STAFF', 'BLOOD_BANK_STAFF', 'ADMIN')")
    public ResponseEntity<ApiResponse<Page<Hospital>>> getAllHospitals(
            @PageableDefault(size = 10, sort = "name", direction = Sort.Direction.ASC) Pageable pageable) {
        Page<Hospital> hospitals = hospitalService.getAllHospitals(pageable);
        return ResponseEntity.ok(ApiResponse.success("Hospitals retrieved successfully", hospitals));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOSPITAL_STAFF', 'BLOOD_BANK_STAFF', 'ADMIN')")
    public ResponseEntity<ApiResponse<Hospital>> getHospitalById(@PathVariable Long id) {
        Hospital hospital = hospitalService.getHospitalById(id);
        return ResponseEntity.ok(ApiResponse.success("Hospital found", hospital));
    }

    @GetMapping("/district/{districtId}")
    @PreAuthorize("hasAnyRole('HOSPITAL_STAFF', 'BLOOD_BANK_STAFF', 'ADMIN')")
    public ResponseEntity<ApiResponse<List<Hospital>>> getHospitalsByDistrict(@PathVariable Long districtId) {
        List<Hospital> hospitals = hospitalService.getHospitalsByDistrict(districtId);
        return ResponseEntity.ok(ApiResponse.success("Hospitals in district retrieved", hospitals));
    }

    @GetMapping("/email/{email}")
    @PreAuthorize("hasAnyRole('HOSPITAL_STAFF', 'ADMIN')")
    public ResponseEntity<ApiResponse<Hospital>> getHospitalByEmail(@PathVariable String email) {
        Hospital hospital = hospitalService.getHospitalByEmail(email);
        return ResponseEntity.ok(ApiResponse.success("Hospital found", hospital));
    }

    @GetMapping("/search")
    @PreAuthorize("hasAnyRole('HOSPITAL_STAFF', 'BLOOD_BANK_STAFF', 'ADMIN')")
    public ResponseEntity<ApiResponse<List<Hospital>>> searchHospitalsByName(@RequestParam String name) {
        List<Hospital> hospitals = hospitalService.searchHospitalsByName(name);
        return ResponseEntity.ok(ApiResponse.success("Search results retrieved", hospitals));
    }

    @GetMapping("/exists/email/{email}")
    @PreAuthorize("hasAnyRole('ADMIN', 'BLOOD_BANK_STAFF')")
    public ResponseEntity<ApiResponse<Boolean>> checkHospitalExistsByEmail(@PathVariable String email) {
        Boolean exists = hospitalService.existsByEmail(email);
        return ResponseEntity.ok(ApiResponse.success("Check completed", exists));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOSPITAL_STAFF', 'ADMIN')")
    public ResponseEntity<ApiResponse<Hospital>> updateHospital(
            @PathVariable Long id,
            @Valid @RequestBody HospitalRegistrationRequest request) {
        Hospital hospital = hospitalService.updateHospital(id, request);
        return ResponseEntity.ok(ApiResponse.success("Hospital updated successfully", hospital));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteHospital(@PathVariable Long id) {
        hospitalService.deleteHospital(id);
        return ResponseEntity.ok(ApiResponse.success("Hospital deleted successfully", null));
    }
}
