package org.example.Entities;

import jakarta.persistence.*;
import org.example.Entities.Types.DeliveryStatus;

import java.time.LocalDate;

@Entity
@Table(name = "deliveries")
public class DeliveryEntity extends BaseEntity{

    @Column(name = "delivery_name", nullable = false)
    private String DeliveryName;

    @Column(name = "products_quantity", nullable = false)
    private int ProductsQuantity;

    @Column(name = "all_price", nullable = false)
    private Float AllPrice;

    @Column(name = "date", nullable = false)
    private LocalDate Date;

    @Column(name = "delivery_time", nullable = false)
    private LocalDate DeliveryTime;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private DeliveryStatus Status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    private OrderEntity Order;

    public DeliveryEntity() {super();}


    public DeliveryEntity(String deliveryName, int productsQuantity, Float allPrice, LocalDate date, LocalDate deliveryTime, DeliveryStatus status, OrderEntity order) {
        DeliveryName = deliveryName;
        ProductsQuantity = productsQuantity;
        AllPrice = allPrice;
        Date = date;
        DeliveryTime = deliveryTime;
        Status = status;
        Order = order;
    }


    public String getDeliveryName() {
        return DeliveryName;
    }

    public void setDeliveryName(String deliveryName) {
        DeliveryName = deliveryName;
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

    public LocalDate getDeliveryTime() {
        return DeliveryTime;
    }

    public void setDeliveryTime(LocalDate deliveryTime) {
        DeliveryTime = deliveryTime;
    }

    public DeliveryStatus getStatus() {
        return Status;
    }

    public void setStatus(DeliveryStatus status) {
        Status = status;
    }

    public OrderEntity getOrder() {
        return Order;
    }

    public void setOrder(OrderEntity order) {
        Order = order;
    }
}
