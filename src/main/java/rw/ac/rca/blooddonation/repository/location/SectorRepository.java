package rw.ac.rca.blooddonation.repository.location;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import rw.ac.rca.blooddonation.model.location.District;
import rw.ac.rca.blooddonation.model.location.Sector;

import java.util.List;
import java.util.Optional;

@Repository
public interface SectorRepository extends JpaRepository<Sector, Long> {
    
    // findBy methods
    Optional<Sector> findByCode(String code);
    Optional<Sector> findByName(String name);
    List<Sector> findByDistrictId(Long districtId);
    List<Sector> findByNameContainingIgnoreCase(String name);
    List<Sector> findByDistrict(District district);
    
    // existsBy methods
    boolean existsByCode(String code);
    boolean existsByName(String name);
    boolean existsByDistrictId(Long districtId);
    
    // Sorting
    List<Sector> findByDistrictId(Long districtId, Sort sort);
    
    // Pagination
    Page<Sector> findByDistrictId(Long districtId, Pageable pageable);
    
    // Custom queries
    @Query("SELECT s FROM Sector s LEFT JOIN FETCH s.cells WHERE s.id = :id")
    Optional<Sector> findByIdWithCells(@Param("id") Long id);
    
    @Query("SELECT COUNT(c) FROM Sector s JOIN s.cells c WHERE s.id = :id")
    Long countCellsBySectorId(@Param("id") Long id);
}
