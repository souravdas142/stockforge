package com.stockforge.entity;

import java.time.LocalDateTime;
import java.util.Objects;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(
    name = "storage_location",
    uniqueConstraints = {
        @UniqueConstraint(name = "uk_storage_location_warehouse_code", columnNames = {"warehouse_id", "location_code"})
    }
)
public class StorageLocation {
    
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "storage_loc_seq_gen")
    @SequenceGenerator(
        name = "storage_loc_seq_gen", 
        sequenceName = "seq_storage_location", 
        allocationSize = 1
    )
    @Column(name = "storage_location_id")
    private Long storageLocationId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "warehouse_id", referencedColumnName = "warehouse_id", nullable = false)
    private Warehouse warehouse;
    
    @Column(name = "location_code", nullable = false, length = 30)
    private String locationCode;
    
    @Column(name = "location_name", nullable = false, length = 100)
    private String locationName;
    
    @Column(name = "description", columnDefinition = "TEXT")
    private String description;
    
    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;
    
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();
    
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt = LocalDateTime.now();

    public StorageLocation() {
        super();
    }

    public StorageLocation(Long storageLocationId, Warehouse warehouse, String locationCode,
            String locationName, String description, Boolean isActive, LocalDateTime createdAt,
            LocalDateTime updatedAt) {
        super();
        this.storageLocationId = storageLocationId;
        this.warehouse = warehouse;
        this.locationCode = locationCode;
        this.locationName = locationName;
        this.description = description;
        this.isActive = isActive;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getStorageLocationId() {
        return storageLocationId;
    }

    public void setStorageLocationId(Long storageLocationId) {
        this.storageLocationId = storageLocationId;
    }

    public Warehouse getWarehouse() {
        return warehouse;
    }

    public void setWarehouse(Warehouse warehouse) {
        this.warehouse = warehouse;
    }

    public String getLocationCode() {
        return locationCode;
    }

    public void setLocationCode(String locationCode) {
        this.locationCode = locationCode;
    }

    public String getLocationName() {
        return locationName;
    }

    public void setLocationName(String locationName) {
        this.locationName = locationName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    @Override
    public int hashCode() {
        return Objects.hash(storageLocationId);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        StorageLocation other = (StorageLocation) obj;
        return Objects.equals(storageLocationId, other.storageLocationId);
    }

    @Override
    public String toString() {
        return "StorageLocation [storageLocationId=" + storageLocationId + ", locationCode="
                + locationCode + ", locationName=" + locationName + ", isActive=" + isActive + "]";
    }
}
