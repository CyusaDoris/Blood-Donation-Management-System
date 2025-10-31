package rw.ac.rca.blooddonation.repository.location;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import rw.ac.rca.blooddonation.model.location.Province;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProvinceRepository extends JpaRepository<Province, Long> {
    
    // findBy methods
    Optional<Province> findByCode(String code);
    Optional<Province> findByName(String name);
    List<Province> findByNameContainingIgnoreCase(String name);
    
    // existsBy methods
    boolean existsByCode(String code);
    boolean existsByName(String name);
    
    
    @Query("SELECT p FROM Province p LEFT JOIN FETCH p.districts WHERE p.id = :id")
    Optional<Province> findByIdWithDistricts(@Param("id") Long id);
    
    @Query("SELECT COUNT(d) FROM Province p JOIN p.districts d WHERE p.id = :id")
    Long countDistrictsByProvinceId(@Param("id") Long id);
}
