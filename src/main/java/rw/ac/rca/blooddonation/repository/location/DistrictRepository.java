package rw.ac.rca.blooddonation.repository.location;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import rw.ac.rca.blooddonation.model.location.District;
import rw.ac.rca.blooddonation.model.location.Province;

import java.util.List;
import java.util.Optional;

@Repository
public interface DistrictRepository extends JpaRepository<District, Long> {
    
    // findBy methods
    Optional<District> findByCode(String code);
    Optional<District> findByName(String name);
    List<District> findByProvinceId(Long provinceId);
    List<District> findByProvinceCode(String provinceCode);
    List<District> findByNameContainingIgnoreCase(String name);

    List<District> findByProvince(Province province);
    
    // existsBy methods
    boolean existsByCode(String code);
    boolean existsByName(String name);
    boolean existsByProvinceId(Long provinceId);
    
    // Sorting
    List<District> findByProvinceId(Long provinceId, Sort sort);
    
    // Pagination
    Page<District> findByProvinceId(Long provinceId, Pageable pageable);
    
    // Custom queries
    @Query("SELECT d FROM District d LEFT JOIN FETCH d.sectors WHERE d.id = :id")
    Optional<District> findByIdWithSectors(@Param("id") Long id);
    
    @Query("SELECT COUNT(s) FROM District d JOIN d.sectors s WHERE d.id = :id")
    Long countSectorsByDistrictId(@Param("id") Long id);
}
