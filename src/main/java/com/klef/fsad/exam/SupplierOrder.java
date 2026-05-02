package com.klef.fsad.exam;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "supplier_order_table")
public class SupplierOrder {
    @Id
    @Column(name = "order_id", nullable = false)
    private Long orderId;

    @Column(name = "order_name", nullable = false)
    private String name;

    @Column(name = "order_date", nullable = false)
    private String date;

    @Column(name = "order_status", nullable = false)
    private String status;

    @Column(name = "order_quantity", nullable = false)
    private int quantity;

    @Column(name = "order_price", nullable = false)
    private double price;

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
