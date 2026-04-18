package org.example.Entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

@Embeddable
public class PurchaseRequestPurchasePlanId implements Serializable {

    @Column(name = "purchase_request_id", nullable = false)
    private UUID purchaseRequestId;

    @Column(name = "purchase_plan_id", nullable = false)
    private UUID purchasePlanId;

    public PurchaseRequestPurchasePlanId() {}

    public PurchaseRequestPurchasePlanId(UUID purchaseRequestId, UUID purchasePlanId) {
        this.purchaseRequestId = purchaseRequestId;
        this.purchasePlanId = purchasePlanId;
    }

    public UUID getPurchaseRequestId() {
        return purchaseRequestId;
    }

    public void setPurchaseRequestId(UUID purchaseRequestId) {
        this.purchaseRequestId = purchaseRequestId;
    }

    public UUID getPurchasePlanId() {
        return purchasePlanId;
    }

    public void setPurchasePlanId(UUID purchasePlanId) {
        this.purchasePlanId = purchasePlanId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PurchaseRequestPurchasePlanId that = (PurchaseRequestPurchasePlanId) o;
        return Objects.equals(purchaseRequestId, that.purchaseRequestId) &&
                Objects.equals(purchasePlanId, that.purchasePlanId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(purchaseRequestId, purchasePlanId);
    }
}