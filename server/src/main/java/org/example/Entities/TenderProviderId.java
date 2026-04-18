package org.example.Entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

@Embeddable
public class TenderProviderId implements Serializable {

    @Column(name = "tender_id", nullable = false)
    private UUID tenderId;

    @Column(name = "provider_id", nullable = false)
    private UUID providerId;

    public TenderProviderId() {}

    public TenderProviderId(UUID tenderId, UUID providerId) {
        this.tenderId = tenderId;
        this.providerId = providerId;
    }

    public UUID getTenderId() {
        return tenderId;
    }

    public void setTenderId(UUID tenderId) {
        this.tenderId = tenderId;
    }

    public UUID getProviderId() {
        return providerId;
    }

    public void setProviderId(UUID providerId) {
        this.providerId = providerId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TenderProviderId that = (TenderProviderId) o;
        return Objects.equals(tenderId, that.tenderId) &&
                Objects.equals(providerId, that.providerId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(tenderId, providerId);
    }
}