package org.example.Entities;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orders")
public class OrderEntity extends BaseEntity{

    @Column(name = "order_name", nullable = false)
    private String orderName;

    @Column(name = "products_quantity", nullable = false)
    private int productsQuantity;

    @Column(name = "all_price", nullable = false)
    private Float allPrice;

    @Column(name = "date", nullable = false)
    private LocalDate date;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "purchase_plan_id", nullable = false)
    private PurchasePlanEntity purchasePlan;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<DeliveryEntity> deliveries = new ArrayList<>();

    public OrderEntity() {super();}


    public OrderEntity(String orderName, int productsQuantity, LocalDate date, Float allPrice, PurchasePlanEntity purchasePlan) {
        this.orderName = orderName;
        this.productsQuantity = productsQuantity;
        this.date = date;
        this.allPrice = allPrice;
        this.purchasePlan = purchasePlan;
    }


    public String getOrderName() {
        return orderName;
    }

    public void setOrderName(String orderName) {
        this.orderName = orderName;
    }

    public int getProductsQuantity() {
        return productsQuantity;
    }

    public void setProductsQuantity(int productsQuantity) {
        this.productsQuantity = productsQuantity;
    }

    public Float getAllPrice() {
        return allPrice;
    }

    public void setAllPrice(Float allPrice) {
        this.allPrice = allPrice;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public PurchasePlanEntity getPurchasePlan() {
        return purchasePlan;
    }

    public void setPurchasePlan(PurchasePlanEntity purchasePlan) {
        this.purchasePlan = purchasePlan;
    }

    public List<DeliveryEntity> getDeliveries() { return deliveries; }

    public void setDeliveries(List<DeliveryEntity> deliveries) { this.deliveries = deliveries; }
}
