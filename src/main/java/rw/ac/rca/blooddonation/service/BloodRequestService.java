package rw.ac.rca.blooddonation.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import rw.ac.rca.blooddonation.dto.request.BloodRequestDTO;
import rw.ac.rca.blooddonation.exception.ResourceNotFoundException;
import rw.ac.rca.blooddonation.model.BloodRequest;
import rw.ac.rca.blooddonation.model.Hospital;
import rw.ac.rca.blooddonation.model.enums.BloodType;
import rw.ac.rca.blooddonation.model.enums.RequestStatus;
import rw.ac.rca.blooddonation.repository.BloodRequestRepository;
import rw.ac.rca.blooddonation.repository.HospitalRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class BloodRequestService {

    private final BloodRequestRepository bloodRequestRepository;
    private final HospitalRepository hospitalRepository;

    public BloodRequest createBloodRequest(BloodRequestDTO dto) {
        Hospital hospital = hospitalRepository.findById(dto.getHospitalId())
                .orElseThrow(() -> new ResourceNotFoundException("Hospital not found with id: " + dto.getHospitalId()));

        BloodRequest bloodRequest = new BloodRequest();
        bloodRequest.setHospital(hospital);
        bloodRequest.setBloodType(dto.getBloodType());
        bloodRequest.setQuantityInMl(dto.getQuantityInMl());
        bloodRequest.setRequiredDate(dto.getRequiredDate());
        bloodRequest.setStatus(dto.getStatus());
        bloodRequest.setReason(dto.getReason());
        bloodRequest.setPatientName(dto.getPatientName());

        return bloodRequestRepository.save(bloodRequest);
    }

    @Transactional(readOnly = true)
    public Page<BloodRequest> getAllBloodRequests(Pageable pageable) {
        return bloodRequestRepository.findAll(pageable);
    }

    @Transactional(readOnly = true)
    public BloodRequest getBloodRequestById(Long id) {
        return bloodRequestRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Blood request not found with id: " + id));
    }

    @Transactional(readOnly = true)
    public List<BloodRequest> getRequestsByHospital(Long hospitalId) {
        return bloodRequestRepository.findByHospitalId(hospitalId);
    }

    @Transactional(readOnly = true)
    public List<BloodRequest> getRequestsByBloodType(BloodType bloodType) {
        return bloodRequestRepository.findByBloodType(bloodType);
    }

    @Transactional(readOnly = true)
    public List<BloodRequest> getRequestsByStatus(RequestStatus status) {
        return bloodRequestRepository.findByStatus(status);
    }

    @Transactional(readOnly = true)
    public List<BloodRequest> getPendingRequests() {
        return bloodRequestRepository.findByStatus(RequestStatus.PENDING);
    }

    public BloodRequest updateRequestStatus(Long id, RequestStatus status) {
        BloodRequest bloodRequest = getBloodRequestById(id);
        bloodRequest.setStatus(status);
        return bloodRequestRepository.save(bloodRequest);
    }

    public BloodRequest updateBloodRequest(Long id, BloodRequestDTO dto) {
        BloodRequest bloodRequest = getBloodRequestById(id);
        
        if (dto.getHospitalId() != null && !dto.getHospitalId().equals(bloodRequest.getHospital().getId())) {
            Hospital hospital = hospitalRepository.findById(dto.getHospitalId())
                    .orElseThrow(() -> new ResourceNotFoundException("Hospital not found with id: " + dto.getHospitalId()));
            bloodRequest.setHospital(hospital);
        }

        bloodRequest.setBloodType(dto.getBloodType());
        bloodRequest.setQuantityInMl(dto.getQuantityInMl());
        bloodRequest.setRequiredDate(dto.getRequiredDate());
        bloodRequest.setStatus(dto.getStatus());
        bloodRequest.setReason(dto.getReason());
        bloodRequest.setPatientName(dto.getPatientName());

        return bloodRequestRepository.save(bloodRequest);
    }

    public void deleteBloodRequest(Long id) {
        BloodRequest bloodRequest = getBloodRequestById(id);
        bloodRequestRepository.delete(bloodRequest);
    }
}
