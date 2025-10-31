package rw.ac.rca.blooddonation.repository.location;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import rw.ac.rca.blooddonation.model.location.Cell;
import rw.ac.rca.blooddonation.model.location.Village;

import java.util.List;
import java.util.Optional;

@Repository
public interface VillageRepository extends JpaRepository<Village, Long> {
    
    // findBy methods
    Optional<Village> findByCode(String code);
    Optional<Village> findByName(String name);
    List<Village> findByCell(Cell cell);
    List<Village> findByCellId(Long cellId);
    List<Village> findByNameContainingIgnoreCase(String name);
    
    // existsBy methods
    boolean existsByCode(String code);
    boolean existsByName(String name);
    boolean existsByCellId(Long cellId);
    
    // Sorting
    List<Village> findByCellId(Long cellId, Sort sort);
    
    // Pagination
    Page<Village> findByCellId(Long cellId, Pageable pageable);
    
    // Custom queries
    @Query("SELECT v FROM Village v LEFT JOIN FETCH v.users WHERE v.id = :id")
    Optional<Village> findByIdWithUsers(@Param("id") Long id);
    
    @Query("SELECT COUNT(u) FROM Village v JOIN v.users u WHERE v.id = :id")
    Long countUsersByVillageId(@Param("id") Long id);
}
