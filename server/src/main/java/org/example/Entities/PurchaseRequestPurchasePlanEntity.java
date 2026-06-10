package org.example.Entities;

import jakarta.persistence.*;

@Entity
@Table(name = "purchase_request_purchase_plan")
public class PurchaseRequestPurchasePlanEntity {

    @EmbeddedId
    private PurchaseRequestPurchasePlanId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("purchaseRequestId")
    @JoinColumn(name = "purchase_request_id", nullable = false)
    private PurchaseRequestEntity purchaseRequest;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("purchasePlanId")
    @JoinColumn(name = "purchase_plan_id", nullable = false)
    private PurchasePlanEntity purchasePlan;

    @Column(name = "quantity", nullable = false)
    private int quantity;

    public PurchaseRequestPurchasePlanEntity() {}

    public PurchaseRequestPurchasePlanEntity(PurchaseRequestEntity purchaseRequest, PurchasePlanEntity purchasePlan, int quantity) {
        this.purchaseRequest = purchaseRequest;
        this.purchasePlan = purchasePlan;
        this.quantity = quantity;
        this.id = new PurchaseRequestPurchasePlanId(purchaseRequest.getId(), purchasePlan.getId());
    }

    public PurchaseRequestPurchasePlanId getId() {
        return id;
    }

    public void setId(PurchaseRequestPurchasePlanId id) {
        this.id = id;
    }

    public PurchasePlanEntity getPurchasePlan() {
        return purchasePlan;
    }

    public void setPurchaseRequest(PurchaseRequestEntity purchaseRequest) {
        this.purchaseRequest = purchaseRequest;
        if (this.id == null) {
            this.id = new PurchaseRequestPurchasePlanId();
        }
        this.id.setPurchaseRequestId(purchaseRequest.getId());
    }

    public PurchaseRequestEntity getPurchaseRequest() {
        return purchaseRequest;
    }

    public void setPurchasePlan(PurchasePlanEntity purchasePlan) {
        this.purchasePlan = purchasePlan;
        if (this.id == null) {
            this.id = new PurchaseRequestPurchasePlanId();
        }
        this.id.setPurchasePlanId(purchasePlan.getId());
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
