package com.patrick.desenvolvimento_web.entity;

import java.math.BigDecimal;
import java.util.UUID;

import com.patrick.desenvolvimento_web.exception.BadRequestException;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="products")
public class ProductEntity {
    
    @Id 
    @GeneratedValue(strategy=GenerationType.UUID)
    private UUID id;

    @Column(nullable=false, unique=true)
    private String name;

    @Column(nullable=false)
    private BigDecimal price;

    @Column(nullable=false)
    private Integer quantity;

    @Column(nullable=false)
    private boolean stock;

    public ProductEntity() {
    }

    public ProductEntity(String name, BigDecimal price, Integer quantity){
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.stock = setStock(quantity);
    }

    public UUID getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public BigDecimal getPrice() {
        return this.price;
    }

    public Integer getQuantity() {
        return this.quantity;
    }

    public boolean getStock() {
        return this.stock;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    private boolean setStock(Integer quantity) {
        boolean value = (quantity != null && quantity > 0 );
        return value;
    }

    public void addQuantity(Integer addQuantity) {
        this.quantity += addQuantity;
        this.stock = setStock(this.quantity);
    }

    public void removeQuantity(Integer removeQuantity) {
        if (this.quantity < removeQuantity){
            throw new BadRequestException("Não é possível remover a quantidade de produto.");
        }
        this.quantity -= removeQuantity;
        this.stock = setStock(this.quantity);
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
        ProductEntity other = (ProductEntity) obj;
        if (id == null) {
            if (other.id != null)
                return false;
        } else if (!id.equals(other.id))
            return false;
        return true;
    }
}
