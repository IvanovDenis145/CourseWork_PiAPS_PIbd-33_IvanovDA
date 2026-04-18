package org.example.Entities;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orders")
public class OrderEntity extends BaseEntity{

    @Column(name = "order_name", nullable = false)
    private String OrderName;

    @Column(name = "products_quantity", nullable = false)
    private int ProductsQuantity;

    @Column(name = "all_price", nullable = false)
    private Float AllPrice;

    @Column(name = "date", nullable = false)
    private LocalDate Date;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "purchase_plan_id", nullable = false)
    private PurchasePlanEntity PurchasePlan;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<DeliveryEntity> Deliveries = new ArrayList<>();

    public OrderEntity() {super();}


    public OrderEntity(String orderName, int productsQuantity, LocalDate date, Float allPrice, PurchasePlanEntity purchasePlan) {
        OrderName = orderName;
        ProductsQuantity = productsQuantity;
        Date = date;
        AllPrice = allPrice;
        PurchasePlan = purchasePlan;
    }


    public String getOrderName() {
        return OrderName;
    }

    public void setOrderName(String orderName) {
        OrderName = orderName;
    }

    public int getProductsQuantity() {
        return ProductsQuantity;
    }

    public void setProductsQuantity(int productsQuantity) {
        ProductsQuantity = productsQuantity;
    }

    public Float getAllPrice() {
        return AllPrice;
    }

    public void setAllPrice(Float allPrice) {
        AllPrice = allPrice;
    }

    public LocalDate getDate() {
        return Date;
    }

    public void setDate(LocalDate date) {
        Date = date;
    }

    public PurchasePlanEntity getPurchasePlan() {
        return PurchasePlan;
    }

    public void setPurchasePlan(PurchasePlanEntity purchasePlan) {
        PurchasePlan = purchasePlan;
    }

    public List<DeliveryEntity> getDeliveries() { return Deliveries; }

    public void setDeliveries(List<DeliveryEntity> deliveries) { Deliveries = deliveries; }
}
