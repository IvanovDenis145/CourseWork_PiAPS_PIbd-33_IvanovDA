package org.example.Entities;

public class PurchaseRequestPurchasePlanEntity {

    private PurchaseRequestEntity PurchaseRequest;

    private PurchasePlanEntity PurchasePlan;

    private int Quantity;

    public PurchaseRequestPurchasePlanEntity() {}

    public PurchaseRequestPurchasePlanEntity(PurchaseRequestEntity purchaseRequest, PurchasePlanEntity purchasePlan, int quantity) {
        PurchaseRequest = purchaseRequest;
        PurchasePlan = purchasePlan;
        Quantity = quantity;
    }


    public PurchasePlanEntity getPurchasePlan() {
        return PurchasePlan;
    }

    public void setPurchasePlan(PurchasePlanEntity purchasePlan) {
        PurchasePlan = purchasePlan;
    }

    public PurchaseRequestEntity getPurchaseRequest() {
        return PurchaseRequest;
    }

    public void setPurchaseRequest(PurchaseRequestEntity purchaseRequest) {
        PurchaseRequest = purchaseRequest;
    }

    public int getQuantity() {
        return Quantity;
    }

    public void setQuantity(int quantity) {
        Quantity = quantity;
    }
}
