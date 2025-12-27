package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
@Entity
public class Inventory {
    @Id
    private long inventorId;
    // private Product product;
    private int quantity;
    public long getInventorId() {
        return inventorId;
    }
    public void setInventorId(long inventorId) {
        this.inventorId = inventorId;
    }
    // public Product getProduct() {
    //     return product;
    // }
    // public void setProduct(Product product) {
    //     this.product = product;
    // }
    public int getQuantity() {
        return quantity;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    public Inventory(){}
    public Inventory(long inventorId, int quantity) {
        this.inventorId = inventorId;
        // this.product = product;
        this.quantity = quantity;
    }

    
}
