package rw.ac.rca.blooddonation.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import rw.ac.rca.blooddonation.model.BloodInventory;
import rw.ac.rca.blooddonation.model.enums.BloodType;
import rw.ac.rca.blooddonation.service.BloodInventoryService;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class BloodInventoryController {
    
    private final BloodInventoryService inventoryService;
    
    @GetMapping
    @PreAuthorize("hasAnyRole('BLOOD_BANK_STAFF', 'ADMIN', 'HOSPITAL_STAFF')")
    public ResponseEntity<Page<BloodInventory>> getAllInventory(Pageable pageable) {
        return ResponseEntity.ok(inventoryService.getAllInventory(pageable));
    }
    
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('BLOOD_BANK_STAFF', 'ADMIN', 'HOSPITAL_STAFF')")
    public ResponseEntity<BloodInventory> getInventoryById(@PathVariable Long id) {
        return ResponseEntity.ok(inventoryService.getInventoryById(id));
    }
    
    @GetMapping("/hospital/{hospitalId}")
    @PreAuthorize("hasAnyRole('BLOOD_BANK_STAFF', 'ADMIN', 'HOSPITAL_STAFF')")
    public ResponseEntity<List<BloodInventory>> getInventoryByHospital(@PathVariable Long hospitalId) {
        return ResponseEntity.ok(inventoryService.getInventoryByHospital(hospitalId));
    }
    
    @GetMapping("/blood-type/{bloodType}")
    @PreAuthorize("hasAnyRole('BLOOD_BANK_STAFF', 'ADMIN')")
    public ResponseEntity<List<BloodInventory>> getInventoryByBloodType(@PathVariable BloodType bloodType) {
        return ResponseEntity.ok(inventoryService.getInventoryByBloodType(bloodType));
    }
    
    @GetMapping("/low-stock")
    @PreAuthorize("hasAnyRole('BLOOD_BANK_STAFF', 'ADMIN')")
    public ResponseEntity<List<BloodInventory>> getLowStockInventory(@RequestParam(defaultValue = "500") Integer threshold) {
        return ResponseEntity.ok(inventoryService.getLowStockInventory(threshold));
    }
}
