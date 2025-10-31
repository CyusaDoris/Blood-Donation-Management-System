package rw.ac.rca.blooddonation.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import rw.ac.rca.blooddonation.exception.ResourceNotFoundException;
import rw.ac.rca.blooddonation.model.BloodInventory;
import rw.ac.rca.blooddonation.model.Hospital;
import rw.ac.rca.blooddonation.model.enums.BloodType;
import rw.ac.rca.blooddonation.repository.BloodInventoryRepository;
import rw.ac.rca.blooddonation.repository.HospitalRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BloodInventoryService {
    
    private final BloodInventoryRepository inventoryRepository;
    private final HospitalRepository hospitalRepository;
    
    @Transactional
    public BloodInventory createInventory(Long hospitalId, BloodInventory inventory) {
        Hospital hospital = hospitalRepository.findById(hospitalId)
                .orElseThrow(() -> new ResourceNotFoundException("Hospital", "id", hospitalId));
        
        inventory.setHospital(hospital);
        hospital.addInventory(inventory);
        
        return inventoryRepository.save(inventory);
    }
    
    @Transactional(readOnly = true)
    public Page<BloodInventory> getAllInventory(Pageable pageable) {
        return inventoryRepository.findAll(pageable);
    }
    
    @Transactional(readOnly = true)
    public BloodInventory getInventoryById(Long id) {
        return inventoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("BloodInventory", "id", id));
    }
    
    @Transactional(readOnly = true)
    public List<BloodInventory> getInventoryByHospital(Long hospitalId) {
        return inventoryRepository.findByHospitalId(hospitalId);
    }
    
    @Transactional(readOnly = true)
    public List<BloodInventory> getInventoryByBloodType(BloodType bloodType) {
        return inventoryRepository.findByBloodType(bloodType);
    }
    
    @Transactional(readOnly = true)
    public List<BloodInventory> getLowStockInventory(Integer threshold) {
        return inventoryRepository.findByQuantityLessThan(threshold);
    }
    
    @Transactional
    public BloodInventory updateInventory(Long id, BloodInventory inventoryDetails) {
        BloodInventory inventory = getInventoryById(id);
        
        inventory.setBloodType(inventoryDetails.getBloodType());
        inventory.setQuantity(inventoryDetails.getQuantity());
        inventory.setExpiryDate(inventoryDetails.getExpiryDate());
        inventory.setBatchNumber(inventoryDetails.getBatchNumber());
        inventory.setAvailable(inventoryDetails.isAvailable());
        inventory.setStorageLocation(inventoryDetails.getStorageLocation());
        
        return inventoryRepository.save(inventory);
    }
    
    @Transactional
    public void deleteInventory(Long id) {
        BloodInventory inventory = getInventoryById(id);
        inventoryRepository.delete(inventory);
    }
    
    @Transactional
    public BloodInventory updateQuantity(Long id, Integer quantity) {
        BloodInventory inventory = getInventoryById(id);
        inventory.setQuantity(quantity);
        return inventoryRepository.save(inventory);
    }
    
    @Transactional(readOnly = true)
    public Integer getTotalQuantityByBloodType(BloodType bloodType) {
        return inventoryRepository.sumQuantityByBloodType(bloodType);
    }
}
