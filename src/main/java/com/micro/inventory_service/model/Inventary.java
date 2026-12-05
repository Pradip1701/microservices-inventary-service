package com.micro.inventory_service.model;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Inventary {

    @Id
    private Long productId;
    private int quantity;

    public Inventary() {
    }

    public Inventary(Long productId,int quantity) {
        this.productId = productId;
        this.quantity=quantity;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
