package rw.ac.rca.blooddonation.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import rw.ac.rca.blooddonation.model.Donor;
import rw.ac.rca.blooddonation.model.enums.BloodType;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface DonorRepository extends JpaRepository<Donor, Long> {
    
    // findBy methods
    Optional<Donor> findByUserId(Long userId);
    List<Donor> findByBloodType(BloodType bloodType);
    List<Donor> findByEligible(boolean eligible);
    List<Donor> findByBloodTypeAndEligible(BloodType bloodType, boolean eligible);
    List<Donor> findByLastDonationDateBefore(LocalDate date);
    List<Donor> findByLastDonationDateAfter(LocalDate date);
    List<Donor> findByTotalDonationsGreaterThan(Integer count);
    Long countByBloodType(BloodType bloodType);
    
    // existsBy methods
    boolean existsByUserId(Long userId);
    boolean existsByBloodType(BloodType bloodType);
    
    // Sorting
    List<Donor> findByBloodType(BloodType bloodType, Sort sort);
    List<Donor> findByEligible(boolean eligible, Sort sort);
    
    // Pagination
    Page<Donor> findByBloodType(BloodType bloodType, Pageable pageable);
    Page<Donor> findByEligible(boolean eligible, Pageable pageable);
    Page<Donor> findByBloodTypeAndEligible(BloodType bloodType, boolean eligible, Pageable pageable);
    
    // Custom queries
    @Query("SELECT d FROM Donor d LEFT JOIN FETCH d.donations WHERE d.id = :id")
    Optional<Donor> findByIdWithDonations(@Param("id") Long id);
    
    @Query("SELECT d FROM Donor d LEFT JOIN FETCH d.user WHERE d.id = :id")
    Optional<Donor> findByIdWithUser(@Param("id") Long id);
    
    @Query("SELECT d FROM Donor d WHERE d.bloodType = :bloodType AND d.eligible = true " +
           "AND (d.lastDonationDate IS NULL OR d.lastDonationDate < :minDate)")
    List<Donor> findEligibleDonorsByBloodType(@Param("bloodType") BloodType bloodType, 
                                               @Param("minDate") LocalDate minDate);
    
    @Query("SELECT COUNT(d) FROM Donor d WHERE d.bloodType = :bloodType AND d.eligible = true")
    Long countEligibleDonorsByBloodType(@Param("bloodType") BloodType bloodType);
}
