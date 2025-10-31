package rw.ac.rca.blooddonation.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import rw.ac.rca.blooddonation.model.Hospital;

import java.util.List;
import java.util.Optional;

@Repository
public interface HospitalRepository extends JpaRepository<Hospital, Long> {
    
    // findBy methods
    Optional<Hospital> findByCode(String code);
    Optional<Hospital> findByEmail(String email);
    List<Hospital> findByDistrictId(Long districtId);
    List<Hospital> findByNameContainingIgnoreCase(String name);
    
    // existsBy methods
    boolean existsByCode(String code);
    boolean existsByEmail(String email);
    boolean existsByDistrictId(Long districtId);
    
    // Sorting
    List<Hospital> findByDistrictId(Long districtId, Sort sort);
    
    // Pagination
    Page<Hospital> findByDistrictId(Long districtId, Pageable pageable);
    Page<Hospital> findAll(Pageable pageable);
    
    // Custom queries
    @Query("SELECT h FROM Hospital h LEFT JOIN FETCH h.bloodRequests WHERE h.id = :id")
    Optional<Hospital> findByIdWithRequests(@Param("id") Long id);
    
    @Query("SELECT h FROM Hospital h LEFT JOIN FETCH h.inventory WHERE h.id = :id")
    Optional<Hospital> findByIdWithInventory(@Param("id") Long id);
    
    @Query("SELECT COUNT(br) FROM Hospital h JOIN h.bloodRequests br WHERE h.id = :id")
    Long countRequestsByHospitalId(@Param("id") Long id);
}
