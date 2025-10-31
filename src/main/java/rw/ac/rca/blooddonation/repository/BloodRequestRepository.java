package rw.ac.rca.blooddonation.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import rw.ac.rca.blooddonation.model.BloodRequest;
import rw.ac.rca.blooddonation.model.enums.BloodType;
import rw.ac.rca.blooddonation.model.enums.RequestStatus;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface BloodRequestRepository extends JpaRepository<BloodRequest, Long> {
    
    // findBy methods
    List<BloodRequest> findByHospitalId(Long hospitalId);
    List<BloodRequest> findByBloodType(BloodType bloodType);
    List<BloodRequest> findByStatus(RequestStatus status);
    List<BloodRequest> findByUrgencyLevel(String urgencyLevel);
    List<BloodRequest> findByRequiredDateBefore(LocalDateTime date);  // Changed from findByRequiredByBefore
    List<BloodRequest> findByStatusAndBloodType(RequestStatus status, BloodType bloodType);
    
    // existsBy methods
    boolean existsByHospitalId(Long hospitalId);
    boolean existsByStatus(RequestStatus status);
    
    // Sorting
    List<BloodRequest> findByStatus(RequestStatus status, Sort sort);
    List<BloodRequest> findByHospitalId(Long hospitalId, Sort sort);
    
    // Pagination
    Page<BloodRequest> findByHospitalId(Long hospitalId, Pageable pageable);
    Page<BloodRequest> findByStatus(RequestStatus status, Pageable pageable);
    Page<BloodRequest> findByBloodType(BloodType bloodType, Pageable pageable);
    
    // Custom queries
    @Query("SELECT br FROM BloodRequest br WHERE br.status = :status AND br.urgencyLevel = :urgency")
    List<BloodRequest> findByStatusAndUrgency(@Param("status") RequestStatus status, 
                                               @Param("urgency") String urgency);
    
    @Query("SELECT COUNT(br) FROM BloodRequest br WHERE br.hospital.id = :hospitalId AND br.status = :status")
    Long countByHospitalIdAndStatus(@Param("hospitalId") Long hospitalId, @Param("status") RequestStatus status);
    
    @Query("SELECT SUM(br.quantityInMl) FROM BloodRequest br WHERE br.bloodType = :bloodType AND br.status = :status")
    Integer getTotalQuantityByBloodTypeAndStatus(@Param("bloodType") BloodType bloodType, 
                                                  @Param("status") RequestStatus status);
}