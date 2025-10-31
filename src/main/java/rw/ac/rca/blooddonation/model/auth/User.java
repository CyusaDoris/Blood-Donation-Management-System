package rw.ac.rca.blooddonation.model.auth;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import rw.ac.rca.blooddonation.model.Donor;
import rw.ac.rca.blooddonation.model.enums.Gender;
import rw.ac.rca.blooddonation.model.location.Village;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class User {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String firstName;
    
    @Column(nullable = false)
    private String lastName;
    
    @Column(nullable = false, unique = true)
    private String email;
    
    @Column(unique = true)
    private String phoneNumber;
    
    @JsonIgnore
    @Column(nullable = false)
    private String password;
    
    @Enumerated(EnumType.STRING)
    private Gender gender;
    
    private String nationalId;
    
    @Column(nullable = false)
    private boolean enabled = false;
    
    @Column(nullable = false)
    private boolean twoFactorEnabled = false;
    
    private String twoFactorSecret;
    
    private String emailVerificationToken;
    
    private LocalDateTime emailVerificationTokenExpiry;
    
    private String passwordResetToken;
    
    private LocalDateTime passwordResetTokenExpiry;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "village_id")
    @JsonIgnore
    private Village village;
    
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
        name = "user_roles",
        joinColumns = @JoinColumn(name = "user_id"),
        inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private Set<Role> roles = new HashSet<>();
    
    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private Donor donor;
    
    @CreatedDate
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @LastModifiedDate
    private LocalDateTime updatedAt;
    
    public void addRole(Role role) {
        this.roles.add(role);
        role.getUsers().add(this);
    }
    
    public void removeRole(Role role) {
        this.roles.remove(role);
        role.getUsers().remove(this);
    }
    
    public void setDonor(Donor donor) {
        if (donor == null) {
            if (this.donor != null) {
                this.donor.setUser(null);
            }
        } else {
            donor.setUser(this);
        }
        this.donor = donor;
    }
}
