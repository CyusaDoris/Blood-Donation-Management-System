package rw.ac.rca.blooddonation.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import rw.ac.rca.blooddonation.model.enums.BloodType;
import rw.ac.rca.blooddonation.model.enums.DonationStatus;

import java.time.LocalDateTime;

@Entity
@Table(name = "blood_donations")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class BloodDonation {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    // MANY-TO-ONE: Many BloodDonations belong to one Donor
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "donor_id", nullable = false)
    @JsonIgnore
    private Donor donor;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BloodType bloodType;
    
    @Column(nullable = false)
    private Double quantity; // in ml
    
    @Column(nullable = false)
    private LocalDateTime donationDate;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DonationStatus status = DonationStatus.SCHEDULED;
    
    private String location;
    
    private String notes;
    
    private String testResults;
    
    @Column(nullable = false)
    private boolean testPassed = false;
    
    @CreatedDate
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @LastModifiedDate
    private LocalDateTime updatedAt;
}
