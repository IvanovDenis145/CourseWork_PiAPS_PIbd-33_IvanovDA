package org.example.Entities;

import java.time.LocalDate;

public class OrderEntity extends BaseEntity{

    private String OrderName;

    private int ProductsQuantity;

    private Float AllPrice;

    private LocalDate Date;

    private PurchasePlanEntity PurchasePlan;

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
}
