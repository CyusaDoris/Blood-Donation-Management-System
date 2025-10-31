package rw.ac.rca.blooddonation.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import rw.ac.rca.blooddonation.model.auth.User;
import rw.ac.rca.blooddonation.model.enums.BloodType;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "donors")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class Donor {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    // ONE-TO-ONE: Donor belongs to one User (bidirectional)
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    @JsonIgnore
    private User user;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BloodType bloodType;
    
    @Column(nullable = false)
    private LocalDate dateOfBirth;
    
    @Column(nullable = false)
    private Double weight; // in kg
    
    @Column(nullable = false)
    private Double height; // in cm
    
    private LocalDate lastDonationDate;
    
    @Column(nullable = false)
    private boolean eligible = true;
    
    private String medicalConditions;
    
    private String allergies;
    
    @Column(nullable = false)
    private Integer totalDonations = 0;
    
    // ONE-TO-MANY: Donor has many BloodDonations
    @OneToMany(mappedBy = "donor", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<BloodDonation> donations = new ArrayList<>();
    
    @CreatedDate
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @LastModifiedDate
    private LocalDateTime updatedAt;
    
    // Helper method to maintain bidirectional relationship
    public void addDonation(BloodDonation donation) {
        donations.add(donation);
        donation.setDonor(this);
        this.totalDonations = donations.size();
    }
    
    public void removeDonation(BloodDonation donation) {
        donations.remove(donation);
        donation.setDonor(null);
        this.totalDonations = donations.size();
    }
}
