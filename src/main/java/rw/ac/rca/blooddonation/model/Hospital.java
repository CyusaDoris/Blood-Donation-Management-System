package rw.ac.rca.blooddonation.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import rw.ac.rca.blooddonation.model.location.District;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "hospitals")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class Hospital {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, unique = true)
    private String code;
    
    @Column(nullable = false)
    private String name;
    
    @Column(nullable = false)
    private String address;
    
    @Column(nullable = false)
    private String phoneNumber;
    
    private String email;
    
    @Column(nullable = false)
    private String contactPerson;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "district_id", nullable = false)
    private District district;
    
    @OneToMany(mappedBy = "hospital", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<BloodRequest> bloodRequests = new ArrayList<>();
    
    @OneToMany(mappedBy = "hospital", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<BloodInventory> inventory = new ArrayList<>();
    
    @CreatedDate
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @LastModifiedDate
    private LocalDateTime updatedAt;
    
    public void addBloodRequest(BloodRequest request) {
        bloodRequests.add(request);
        request.setHospital(this);
    }
    
    public void removeBloodRequest(BloodRequest request) {
        bloodRequests.remove(request);
        request.setHospital(null);
    }
    
    public void addInventory(BloodInventory item) {
        inventory.add(item);
        item.setHospital(this);
    }
    
    public void addInventoryItem(BloodInventory item) {
        inventory.add(item);
        item.setHospital(this);
    }
    
    public void removeInventoryItem(BloodInventory item) {
        inventory.remove(item);
        item.setHospital(null);
    }
}
