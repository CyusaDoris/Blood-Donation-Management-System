package rw.ac.rca.blooddonation.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import rw.ac.rca.blooddonation.model.BloodDonation;
import rw.ac.rca.blooddonation.model.enums.BloodType;
import rw.ac.rca.blooddonation.model.enums.DonationStatus;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface BloodDonationRepository extends JpaRepository<BloodDonation, Long> {
    
    // findBy methods
    List<BloodDonation> findByDonorId(Long donorId);
    List<BloodDonation> findByBloodType(BloodType bloodType);
    List<BloodDonation> findByStatus(DonationStatus status);
    List<BloodDonation> findByTestPassed(boolean testPassed);
    List<BloodDonation> findByDonationDateBetween(LocalDateTime start, LocalDateTime end);
    List<BloodDonation> findByDonorIdAndStatus(Long donorId, DonationStatus status);
     @Query("SELECT SUM(bd.quantity) FROM BloodDonation bd WHERE bd.donor.id = :donorId")
    Double getTotalQuantityByDonor(@Param("donorId") Long donorId);
    
    // existsBy methods
    boolean existsByDonorId(Long donorId);
    boolean existsByDonorIdAndStatus(Long donorId, DonationStatus status);
    
    // Sorting
    List<BloodDonation> findByDonorId(Long donorId, Sort sort);
    List<BloodDonation> findByStatus(DonationStatus status, Sort sort);
    
    // Pagination
    Page<BloodDonation> findByDonorId(Long donorId, Pageable pageable);
    Page<BloodDonation> findByStatus(DonationStatus status, Pageable pageable);
    Page<BloodDonation> findByBloodType(BloodType bloodType, Pageable pageable);
    
    // Custom queries
    @Query("SELECT bd FROM BloodDonation bd LEFT JOIN FETCH bd.donor d LEFT JOIN FETCH d.user WHERE bd.id = :id")
    BloodDonation findByIdWithDonorAndUser(@Param("id") Long id);
    
    @Query("SELECT COUNT(bd) FROM BloodDonation bd WHERE bd.donor.id = :donorId AND bd.status = :status")
    Long countByDonorIdAndStatus(@Param("donorId") Long donorId, @Param("status") DonationStatus status);
    
    @Query("SELECT SUM(bd.quantity) FROM BloodDonation bd WHERE bd.bloodType = :bloodType AND bd.testPassed = true")
    Double getTotalQuantityByBloodType(@Param("bloodType") BloodType bloodType);
    
    @Query("SELECT bd FROM BloodDonation bd WHERE bd.status = :status AND bd.donationDate BETWEEN :start AND :end")
    List<BloodDonation> findByStatusAndDateRange(@Param("status") DonationStatus status,
                                                  @Param("start") LocalDateTime start,
                                                  @Param("end") LocalDateTime end);
}
