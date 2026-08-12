package com.patrick.desenvolvimento_web.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import com.patrick.desenvolvimento_web.enums.StatusEnum;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="orders")
public class OrderEntity {

    @Id
    @GeneratedValue(strategy=GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="customer_id", nullable=false, updatable=false)
    private CustomerEntity customer;

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="product_id", nullable=false, updatable=false)
    private ProductEntity product;

    @Column(nullable=false)
    private Integer quantity;

    @Column(name="created_at", nullable=false, updatable=false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @Enumerated(EnumType.STRING)
    @Column(nullable=false)
    private StatusEnum status;

    @Column(name="total_value", nullable=false, updatable=false)
    private BigDecimal totalValue;

    public OrderEntity(){
    }

    public OrderEntity(CustomerEntity customer, ProductEntity product, Integer quantity){
        this.customer = customer;
        this.product = product;
        this.quantity = quantity;
        this.status = StatusEnum.PENDING;
        this.totalValue = calculateTotalValue();
    }

    public UUID getId() {
        return this.id;
    }

    public CustomerEntity getCustomer() {
        return this.customer;
    }

    public ProductEntity getProduct() {
        return this.product;
    }

    public Integer getQuantity() {
        return this.quantity;
    }

    public LocalDateTime getCreatedAt() {
        return this.createdAt;
    }

    public StatusEnum getStatus() {
        return this.status;
    }

    public BigDecimal getTotalValue() {
        return this.totalValue;
    }

    public void setStatus(StatusEnum status) {
        this.status = status;
    }

    private BigDecimal calculateTotalValue() {
        BigDecimal productValue = getProduct().getPrice();
        BigDecimal quantitty = BigDecimal.valueOf(getQuantity());
        BigDecimal total = productValue.multiply(quantitty);
        return total;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((id == null) ? 0 : id.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        OrderEntity other = (OrderEntity) obj;
        if (id == null) {
            if (other.id != null)
                return false;
        } else if (!id.equals(other.id))
            return false;
        return true;
    }
}
