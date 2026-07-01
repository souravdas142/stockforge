package com.stockforge.entity;

import java.math.BigDecimal;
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
    name = "purchase_order_item",
    uniqueConstraints = {
        @UniqueConstraint(name = "uk_purchase_order_item_product", columnNames = {"purchase_order_id", "product_id"})
    }
)
public class PurchaseOrderItem {
    
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "po_item_seq_gen")
    @SequenceGenerator(
        name = "po_item_seq_gen", 
        sequenceName = "seq_purchase_order_item", 
        allocationSize = 1
    )
    @Column(name = "purchase_order_item_id")
    private Long purchaseOrderItemId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "purchase_order_id", referencedColumnName = "purchase_order_id", nullable = false)
    private PurchaseOrder purchaseOrder;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", referencedColumnName = "product_id", nullable = false)
    private Product product;
    
    @Column(name = "quantity", nullable = false)
    private Integer quantity;
    
    @Column(name = "purchase_price", precision = 12, scale = 2, nullable = false)
    private BigDecimal purchasePrice;

    public PurchaseOrderItem() {
        super();
    }

    public PurchaseOrderItem(Long purchaseOrderItemId, PurchaseOrder purchaseOrder, Product product, Integer quantity,
            BigDecimal purchasePrice) {
        super();
        this.purchaseOrderItemId = purchaseOrderItemId;
        this.purchaseOrder = purchaseOrder;
        this.product = product;
        this.quantity = quantity;
        this.purchasePrice = purchasePrice;
    }

    public Long getPurchaseOrderItemId() {
        return purchaseOrderItemId;
    }

    public void setPurchaseOrderItemId(Long purchaseOrderItemId) {
        this.purchaseOrderItemId = purchaseOrderItemId;
    }

    public PurchaseOrder getPurchaseOrder() {
        return purchaseOrder;
    }

    public void setPurchaseOrder(PurchaseOrder purchaseOrder) {
        this.purchaseOrder = purchaseOrder;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getPurchasePrice() {
        return purchasePrice;
    }

    public void setPurchasePrice(BigDecimal purchasePrice) {
        this.purchasePrice = purchasePrice;
    }

    @Override
    public int hashCode() {
        return Objects.hash(purchaseOrderItemId);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        PurchaseOrderItem other = (PurchaseOrderItem) obj;
        return Objects.equals(purchaseOrderItemId, other.purchaseOrderItemId);
    }

    @Override
    public String toString() {
        return "PurchaseOrderItem [purchaseOrderItemId=" + purchaseOrderItemId + ", quantity=" + quantity
                + ", purchasePrice=" + purchasePrice + "]";
    }
}
