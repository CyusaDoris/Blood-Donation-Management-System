package rw.ac.rca.blooddonation.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import rw.ac.rca.blooddonation.dto.hospital.HospitalRegistrationRequest;
import rw.ac.rca.blooddonation.exception.ResourceNotFoundException;
import rw.ac.rca.blooddonation.model.Hospital;
import rw.ac.rca.blooddonation.model.location.District;
import rw.ac.rca.blooddonation.repository.HospitalRepository;
import rw.ac.rca.blooddonation.repository.location.DistrictRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class HospitalService {
    
    private final HospitalRepository hospitalRepository;
    private final DistrictRepository districtRepository;
    
    // CREATE - Demonstrates MANY-TO-ONE relationship (Hospital → District)
    public Hospital createHospital(Long districtId, Hospital hospital) {
        District district = districtRepository.findById(districtId)
            .orElseThrow(() -> new ResourceNotFoundException("District not found with id: " + districtId));
        
        if (hospitalRepository.existsByCode(hospital.getCode())) {
            throw new IllegalStateException("Hospital with code " + hospital.getCode() + " already exists");
        }
        
        // Set MANY-TO-ONE relationship
        hospital.setDistrict(district);
        
        return hospitalRepository.save(hospital);
    }
    
    // READ
    public Hospital getHospitalById(Long id) {
        return hospitalRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Hospital not found with id: " + id));
    }
    
    public Hospital getHospitalWithRequests(Long id) {
        return hospitalRepository.findByIdWithRequests(id)
            .orElseThrow(() -> new ResourceNotFoundException("Hospital not found with id: " + id));
    }
    
    public Hospital getHospitalWithInventory(Long id) {
        return hospitalRepository.findByIdWithInventory(id)
            .orElseThrow(() -> new ResourceNotFoundException("Hospital not found with id: " + id));
    }
    
    public List<Hospital> getHospitalsByDistrictId(Long districtId) {
        return hospitalRepository.findByDistrictId(districtId);
    }
    
    public List<Hospital> getAllHospitals() {
        return hospitalRepository.findAll();
    }
    
    // Pagination
    public Page<Hospital> getHospitalsByDistrictId(Long districtId, Pageable pageable) {
        return hospitalRepository.findByDistrictId(districtId, pageable);
    }
    
    // UPDATE
    public Hospital updateHospital(Long id, Hospital hospitalDetails) {
        Hospital hospital = getHospitalById(id);
        
        hospital.setName(hospitalDetails.getName());
        hospital.setAddress(hospitalDetails.getAddress());
        hospital.setPhoneNumber(hospitalDetails.getPhoneNumber());
        hospital.setEmail(hospitalDetails.getEmail());
        hospital.setContactPerson(hospitalDetails.getContactPerson());
        
        return hospitalRepository.save(hospital);
    }
    
    // DELETE
    public void deleteHospital(Long id) {
        Hospital hospital = getHospitalById(id);
        hospitalRepository.delete(hospital);
    }
    
    // Statistics
    public Long countRequestsByHospitalId(Long hospitalId) {
        return hospitalRepository.countRequestsByHospitalId(hospitalId);
    }
    
    public Hospital registerHospital(HospitalRegistrationRequest request) {
        District district = districtRepository.findById(request.getDistrictId())
            .orElseThrow(() -> new ResourceNotFoundException("District", "id", request.getDistrictId()));
        
        if (hospitalRepository.existsByCode(request.getCode())) {
            throw new IllegalStateException("Hospital with code " + request.getCode() + " already exists");
        }
        
        Hospital hospital = new Hospital();
        hospital.setCode(request.getCode());
        hospital.setName(request.getName());
        hospital.setAddress(request.getAddress());
        hospital.setPhoneNumber(request.getPhoneNumber());
        hospital.setEmail(request.getEmail());
        hospital.setContactPerson(request.getContactPerson());
        hospital.setDistrict(district);
        
        return hospitalRepository.save(hospital);
    }
    
    public Page<Hospital> getAllHospitals(Pageable pageable) {
        return hospitalRepository.findAll(pageable);
    }
    
    public List<Hospital> getHospitalsByDistrict(Long districtId) {
        return hospitalRepository.findByDistrictId(districtId);
    }
    
    public Hospital getHospitalByEmail(String email) {
        return hospitalRepository.findByEmail(email)
            .orElseThrow(() -> new ResourceNotFoundException("Hospital", "email", email));
    }
    
    public List<Hospital> searchHospitalsByName(String name) {
        return hospitalRepository.findByNameContainingIgnoreCase(name);
    }
    
    public boolean existsByEmail(String email) {
        return hospitalRepository.existsByEmail(email);
    }
    
    public Hospital updateHospital(Long id, HospitalRegistrationRequest request) {
        Hospital hospital = getHospitalById(id);
        
        hospital.setName(request.getName());
        hospital.setAddress(request.getAddress());
        hospital.setPhoneNumber(request.getPhoneNumber());
        hospital.setEmail(request.getEmail());
        hospital.setContactPerson(request.getContactPerson());
        
        if (request.getDistrictId() != null) {
            District district = districtRepository.findById(request.getDistrictId())
                .orElseThrow(() -> new ResourceNotFoundException("District", "id", request.getDistrictId()));
            hospital.setDistrict(district);
        }
        
        return hospitalRepository.save(hospital);
    }
}
