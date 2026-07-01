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
@Table(name = "audit_log")
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "audit_log_seq_gen")
    @SequenceGenerator(
        name = "audit_log_seq_gen", 
        sequenceName = "seq_audit_log", 
        allocationSize = 1
    )
    @Column(name = "audit_log_id")
    private Long auditLogId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", referencedColumnName = "user_id", nullable = true)
    private AppUser user;
    
    @Column(name = "entity_name", nullable = false, length = 50)
    private String entityName;
    
    @Column(name = "entity_id", nullable = false)
    private Long entityId;
    
    @Column(name = "action", nullable = false, length = 50)
    private String action; // Update type to AuditAction (Enum) later if implemented
    
    @Column(name = "status", nullable = false, length = 20)
    private String status; // Update type to AuditStatus (Enum) later if implemented
    
    @Column(name = "description", nullable = false, columnDefinition = "TEXT")
    private String description;
    
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    public AuditLog() {
        super();
    }

    public AuditLog(Long auditLogId, AppUser user, String entityName, Long entityId, String action, String status,
            String description, LocalDateTime createdAt) {
        super();
        this.auditLogId = auditLogId;
        this.user = user;
        this.entityName = entityName;
        this.entityId = entityId;
        this.action = action;
        this.status = status;
        this.description = description;
        this.createdAt = createdAt;
    }

    public Long getAuditLogId() {
        return auditLogId;
    }

    public void setAuditLogId(Long auditLogId) {
        this.auditLogId = auditLogId;
    }

    public AppUser getUser() {
        return user;
    }

    public void setUser(AppUser user) {
        this.user = user;
    }

    public String getEntityName() {
        return entityName;
    }

    public void setEntityName(String entityName) {
        this.entityName = entityName;
    }

    public Long getEntityId() {
        return entityId;
    }

    public void setEntityId(Long entityId) {
        this.entityId = entityId;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public int hashCode() {
        return Objects.hash(auditLogId);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        AuditLog other = (AuditLog) obj;
        return Objects.equals(auditLogId, other.auditLogId);
    }

    @Override
    public String toString() {
        return "AuditLog [auditLogId=" + auditLogId + ", entityName=" + entityName + ", entityId=" + entityId
                + ", action=" + action + ", status=" + status + "]";
    }
}
