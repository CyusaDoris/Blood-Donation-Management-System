package rw.ac.rca.blooddonation.repository.auth;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import rw.ac.rca.blooddonation.model.auth.User;
import rw.ac.rca.blooddonation.model.enums.Gender;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    // findBy methods
    Optional<User> findByEmail(String email);
    Optional<User> findByPhoneNumber(String phoneNumber);
    Optional<User> findByNationalId(String nationalId);
    Optional<User> findByEmailVerificationToken(String token);
    Optional<User> findByPasswordResetToken(String token);
    
    List<User> findByFirstNameContainingIgnoreCase(String firstName);
    List<User> findByLastNameContainingIgnoreCase(String lastName);
    List<User> findByGender(Gender gender);
    List<User> findByEnabled(boolean enabled);
    List<User> findByTwoFactorEnabled(boolean twoFactorEnabled);
    List<User> findByVillageId(Long villageId);
    
    // existsBy methods
    boolean existsByEmail(String email);
    boolean existsByPhoneNumber(String phoneNumber);
    boolean existsByNationalId(String nationalId);
    
    // Custom queries for Province-based search (REQUIREMENT)
    @Query("SELECT u FROM User u WHERE u.village.cell.sector.district.province.code = :code")
    List<User> findByProvinceCode(@Param("code") String code);
    
    @Query("SELECT u FROM User u WHERE LOWER(u.village.cell.sector.district.province.name) = LOWER(:name)")
    List<User> findByProvinceName(@Param("name") String name);
    
    // Pagination for province search
    @Query("SELECT u FROM User u WHERE u.village.cell.sector.district.province.code = :code")
    Page<User> findByProvinceCode(@Param("code") String code, Pageable pageable);
    
    // Sorting
    List<User> findByEnabled(boolean enabled, Sort sort);
    
    // Pagination
    // inherit findAll(Pageable) from JpaRepository/PagingAndSortingRepository to avoid nullability mismatch
    Page<User> findByEnabled(boolean enabled, Pageable pageable);
    
    // Complex queries with JOIN FETCH
    @Query("SELECT u FROM User u LEFT JOIN FETCH u.roles WHERE u.id = :id")
    Optional<User> findByIdWithRoles(@Param("id") Long id);
    
    @Query("SELECT u FROM User u LEFT JOIN FETCH u.donor WHERE u.id = :id")
    Optional<User> findByIdWithDonor(@Param("id") Long id);
    
    @Query("SELECT u FROM User u LEFT JOIN FETCH u.village v " +
           "LEFT JOIN FETCH v.cell c " +
           "LEFT JOIN FETCH c.sector s " +
           "LEFT JOIN FETCH s.district d " +
           "LEFT JOIN FETCH d.province WHERE u.id = :id")
    Optional<User> findByIdWithFullLocation(@Param("id") Long id);
    
    // Count queries
    @Query("SELECT COUNT(u) FROM User u WHERE u.village.cell.sector.district.province.id = :provinceId")
    Long countByProvinceId(@Param("provinceId") Long provinceId);
}
