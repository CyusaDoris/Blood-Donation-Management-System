package rw.ac.rca.blooddonation.repository.location;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import rw.ac.rca.blooddonation.model.location.Cell;
import rw.ac.rca.blooddonation.model.location.Sector;

import java.util.List;
import java.util.Optional;

@Repository
public interface CellRepository extends JpaRepository<Cell, Long> {
    
    // findBy methods
    Optional<Cell> findByCode(String code);
    Optional<Cell> findByName(String name);
    List<Cell> findBySectorId(Long sectorId);
    List<Cell> findByNameContainingIgnoreCase(String name);
     List<Cell> findBySector(Sector sector);
    
    // existsBy methods
    boolean existsByCode(String code);
    boolean existsByName(String name);
    boolean existsBySectorId(Long sectorId);
    
    // Sorting
    List<Cell> findBySectorId(Long sectorId, Sort sort);
    
    // Pagination
    Page<Cell> findBySectorId(Long sectorId, Pageable pageable);
    
    // Custom queries
    @Query("SELECT c FROM Cell c LEFT JOIN FETCH c.villages WHERE c.id = :id")
    Optional<Cell> findByIdWithVillages(@Param("id") Long id);
    
    @Query("SELECT COUNT(v) FROM Cell c JOIN c.villages v WHERE c.id = :id")
    Long countVillagesByCellId(@Param("id") Long id);
}
