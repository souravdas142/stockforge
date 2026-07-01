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

@Entity
@Table(name = "inventory_adjustment")
public class InventoryAdjustment {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "inv_adj_seq_gen")
    @SequenceGenerator(
        name = "inv_adj_seq_gen", 
        sequenceName = "seq_inventory_adjustment", 
        allocationSize = 1
    )
    @Column(name = "adjustment_id")
    private Long adjustmentId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "inventory_id", referencedColumnName = "inventory_id", nullable = false)
    private Inventory inventory;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", referencedColumnName = "user_id", nullable = false)
    private AppUser user;
    
    @Column(name = "adjustment_type", nullable = false, length = 30)
    private String adjustmentType;
    
    @Column(name = "previous_quantity", nullable = false)
    private Integer previousQuantity;
    
    @Column(name = "new_quantity", nullable = false)
    private Integer newQuantity;
    
    @Column(name = "adjustment_reason", nullable = false, columnDefinition = "TEXT")
    private String adjustmentReason;
    
    @Column(name = "reference_type", length = 30)
    private String referenceType;
    
    @Column(name = "reference_id")
    private Long referenceId;
    
    @Column(name = "adjusted_at", nullable = false, updatable = false)
    private LocalDateTime adjustedAt = LocalDateTime.now();

    public InventoryAdjustment() {
        super();
    }

    public InventoryAdjustment(Long adjustmentId, Inventory inventory, AppUser user, String adjustmentType,
            Integer previousQuantity, Integer newQuantity, String adjustmentReason, String referenceType,
            Long referenceId, LocalDateTime adjustedAt) {
        super();
        this.adjustmentId = adjustmentId;
        this.inventory = inventory;
        this.user = user;
        this.adjustmentType = adjustmentType;
        this.previousQuantity = previousQuantity;
        this.newQuantity = newQuantity;
        this.adjustmentReason = adjustmentReason;
        this.referenceType = referenceType;
        this.referenceId = referenceId;
        this.adjustedAt = adjustedAt;
    }

    public Long getAdjustmentId() {
        return adjustmentId;
    }

    public void setAdjustmentId(Long adjustmentId) {
        this.adjustmentId = adjustmentId;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public void setInventory(Inventory inventory) {
        this.inventory = inventory;
    }

    public AppUser getUser() {
        return user;
    }

    public void setUser(AppUser user) {
        this.user = user;
    }

    public String getAdjustmentType() {
        return adjustmentType;
    }

    public void setAdjustmentType(String adjustmentType) {
        this.adjustmentType = adjustmentType;
    }

    public Integer getPreviousQuantity() {
        return previousQuantity;
    }

    public void setPreviousQuantity(Integer previousQuantity) {
        this.previousQuantity = previousQuantity;
    }

    public Integer getNewQuantity() {
        return newQuantity;
    }

    public void setNewQuantity(Integer newQuantity) {
        this.newQuantity = newQuantity;
    }

    public String getAdjustmentReason() {
        return adjustmentReason;
    }

    public void setAdjustmentReason(String adjustmentReason) {
        this.adjustmentReason = adjustmentReason;
    }

    public String getReferenceType() {
        return referenceType;
    }

    public void setReferenceType(String referenceType) {
        this.referenceType = referenceType;
    }

    public Long getReferenceId() {
        return referenceId;
    }

    public void setReferenceId(Long referenceId) {
        this.referenceId = referenceId;
    }

    public LocalDateTime getAdjustedAt() {
        return adjustedAt;
    }

    public void setAdjustedAt(LocalDateTime adjustedAt) {
        this.adjustedAt = adjustedAt;
    }

    @Override
    public int hashCode() {
        return Objects.hash(adjustmentId);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        InventoryAdjustment other = (InventoryAdjustment) obj;
        return Objects.equals(adjustmentId, other.adjustmentId);
    }

    @Override
    public String toString() {
        return "InventoryAdjustment [adjustmentId=" + adjustmentId + ", adjustmentType=" + adjustmentType
                + ", previousQuantity=" + previousQuantity + ", newQuantity=" + newQuantity + ", adjustedAt="
                + adjustedAt + "]";
    }
}
