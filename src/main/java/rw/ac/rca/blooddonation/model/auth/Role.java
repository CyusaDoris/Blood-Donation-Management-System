package rw.ac.rca.blooddonation.model.auth;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import rw.ac.rca.blooddonation.model.enums.RoleType;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "roles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EntityListeners(AuditingEntityListener.class)
public class Role {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, unique = true)
    private RoleType name;
    
    private String description;
    
    // MANY-TO-MANY: Roles can be assigned to many Users
    @ManyToMany(mappedBy = "roles")
    @JsonIgnore  // CRITICAL: Prevents infinite JSON serialization loop
    @ToString.Exclude  // CRITICAL: Prevents infinite toString loop
    @Builder.Default
    private Set<User> users = new HashSet<>();
    
    @CreatedDate
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    public Role(RoleType name) {
        this.name = name;
    }
    
    public Role(RoleType name, String description) {
        this.name = name;
        this.description = description;
    }
    
    // CRITICAL: Custom equals and hashCode to prevent infinite loops
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Role)) return false;
        Role role = (Role) o;
        return id != null && id.equals(role.id);
    }
    
    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
