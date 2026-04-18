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
    private PurchaseRequestEntity PurchaseRequest;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("purchasePlanId")
    @JoinColumn(name = "purchase_plan_id", nullable = false)
    private PurchasePlanEntity PurchasePlan;

    @Column(name = "quantity", nullable = false)
    private int Quantity;

    public PurchaseRequestPurchasePlanEntity() {}

    public PurchaseRequestPurchasePlanEntity(PurchaseRequestEntity purchaseRequest, PurchasePlanEntity purchasePlan, int quantity) {
        PurchaseRequest = purchaseRequest;
        PurchasePlan = purchasePlan;
        Quantity = quantity;
        this.id = new PurchaseRequestPurchasePlanId(purchaseRequest.getId(), purchasePlan.getId());
    }

    public PurchaseRequestPurchasePlanId getId() {
        return id;
    }

    public void setId(PurchaseRequestPurchasePlanId id) {
        this.id = id;
    }

    public PurchasePlanEntity getPurchasePlan() {
        return PurchasePlan;
    }

    public void setPurchaseRequest(PurchaseRequestEntity purchaseRequest) {
        PurchaseRequest = purchaseRequest;
        if (this.id == null) {
            this.id = new PurchaseRequestPurchasePlanId();
        }
        this.id.setPurchaseRequestId(purchaseRequest.getId());
    }

    public PurchaseRequestEntity getPurchaseRequest() {
        return PurchaseRequest;
    }

    public void setPurchasePlan(PurchasePlanEntity purchasePlan) {
        PurchasePlan = purchasePlan;
        if (this.id == null) {
            this.id = new PurchaseRequestPurchasePlanId();
        }
        this.id.setPurchasePlanId(purchasePlan.getId());
    }

    public int getQuantity() {
        return Quantity;
    }

    public void setQuantity(int quantity) {
        Quantity = quantity;
    }
}
