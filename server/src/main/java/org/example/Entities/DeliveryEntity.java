package org.example.Entities;

import jakarta.persistence.*;
import org.example.Entities.Types.DeliveryStatus;

import java.time.LocalDate;

@Entity
@Table(name = "deliveries")
public class DeliveryEntity extends BaseEntity{

    @Column(name = "delivery_name", nullable = false)
    private String deliveryName;

    @Column(name = "products_quantity", nullable = false)
    private int productsQuantity;

    @Column(name = "all_price", nullable = false)
    private Float allPrice;

    @Column(name = "date", nullable = false)
    private LocalDate date;

    @Column(name = "delivery_time", nullable = false)
    private LocalDate deliveryTime;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private DeliveryStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    private OrderEntity order;

    public DeliveryEntity() {super();}


    public DeliveryEntity(String deliveryName, int productsQuantity, Float allPrice, LocalDate date, LocalDate deliveryTime, DeliveryStatus status, OrderEntity order) {
        this.deliveryName = deliveryName;
        this.productsQuantity = productsQuantity;
        this.allPrice = allPrice;
        this.date = date;
        this.deliveryTime = deliveryTime;
        this.status = status;
        this.order = order;
    }


    public String getDeliveryName() {
        return deliveryName;
    }

    public void setDeliveryName(String deliveryName) {
        this.deliveryName = deliveryName;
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

    public LocalDate getDeliveryTime() {
        return deliveryTime;
    }

    public void setDeliveryTime(LocalDate deliveryTime) {
        this.deliveryTime = deliveryTime;
    }

    public DeliveryStatus getStatus() {
        return status;
    }

    public void setStatus(DeliveryStatus status) {
        this.status = status;
    }

    public OrderEntity getOrder() {
        return order;
    }

    public void setOrder(OrderEntity order) {
        this.order = order;
    }
}
