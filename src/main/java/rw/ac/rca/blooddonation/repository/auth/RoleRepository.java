package rw.ac.rca.blooddonation.repository.auth;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import rw.ac.rca.blooddonation.model.auth.Role;
import rw.ac.rca.blooddonation.model.enums.RoleType;

import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {
    
    // findBy methods
    Optional<Role> findByName(RoleType name);
    
    // existsBy methods
    boolean existsByName(RoleType name);
    
    // Custom query
    @Query("SELECT COUNT(u) FROM Role r JOIN r.users u WHERE r.id = :roleId")
    Long countUsersByRoleId(@Param("roleId") Long roleId);
}
