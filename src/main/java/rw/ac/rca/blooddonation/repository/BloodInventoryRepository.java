package rw.ac.rca.blooddonation.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import rw.ac.rca.blooddonation.model.BloodInventory;
import rw.ac.rca.blooddonation.model.enums.BloodType;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface BloodInventoryRepository extends JpaRepository<BloodInventory, Long> {
    
    List<BloodInventory> findByHospitalId(Long hospitalId);
    List<BloodInventory> findByBloodType(BloodType bloodType);
    List<BloodInventory> findByAvailable(boolean available);
    List<BloodInventory> findByExpiryDateBefore(LocalDate date);
    List<BloodInventory> findByExpiryDateAfter(LocalDate date);
    List<BloodInventory> findByHospitalIdAndBloodType(Long hospitalId, BloodType bloodType);
    List<BloodInventory> findByHospitalIdAndAvailable(Long hospitalId, boolean available);
    
    List<BloodInventory> findByQuantityLessThan(Integer threshold);
    
    boolean existsByHospitalId(Long hospitalId);
    boolean existsByBatchNumber(String batchNumber);
    
    List<BloodInventory> findByHospitalId(Long hospitalId, Sort sort);
    List<BloodInventory> findByBloodType(BloodType bloodType, Sort sort);
    
    Page<BloodInventory> findByHospitalId(Long hospitalId, Pageable pageable);
    Page<BloodInventory> findByBloodType(BloodType bloodType, Pageable pageable);
    
    @Query("SELECT SUM(bi.quantity) FROM BloodInventory bi WHERE bi.hospital.id = :hospitalId " +
           "AND bi.bloodType = :bloodType AND bi.available = true")
    Integer getTotalAvailableQuantity(@Param("hospitalId") Long hospitalId, @Param("bloodType") BloodType bloodType);
    
    @Query("SELECT SUM(bi.quantity) FROM BloodInventory bi WHERE bi.bloodType = :bloodType AND bi.available = true")
    Integer sumQuantityByBloodType(@Param("bloodType") BloodType bloodType);
    
    @Query("SELECT bi FROM BloodInventory bi WHERE bi.expiryDate BETWEEN :start AND :end AND bi.available = true")
    List<BloodInventory> findExpiringInventory(@Param("start") LocalDate start, @Param("end") LocalDate end);
    
    @Query("SELECT COUNT(bi) FROM BloodInventory bi WHERE bi.hospital.id = :hospitalId AND bi.available = true")
    Long countAvailableByHospitalId(@Param("hospitalId") Long hospitalId);
}
