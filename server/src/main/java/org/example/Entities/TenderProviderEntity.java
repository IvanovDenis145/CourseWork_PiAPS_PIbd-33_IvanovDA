package org.example.Entities;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "tender_provider")
public class TenderProviderEntity {

    @EmbeddedId
    private TenderProviderId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("tenderId")
    @JoinColumn(name = "tender_id", nullable = false)
    private TenderEntity tender;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("providerId")
    @JoinColumn(name = "provider_id", nullable = false)
    private ProviderEntity provider;

    @Column(name = "date", nullable = false)
    private LocalDate date;

    public TenderProviderEntity() {}

    public TenderProviderEntity(TenderEntity tender, ProviderEntity provider, LocalDate date) {
        this.tender = tender;
        this.provider = provider;
        this.date = date;
        this.id = new TenderProviderId(tender.getId(), provider.getId());
    }

    public TenderProviderId getId() {
        return id;
    }

    public void setId(TenderProviderId id) {
        this.id = id;
    }

    public TenderEntity getTender() {
        return tender;
    }

    public void setTender(TenderEntity tender) {
        this.tender = tender;
        if (this.id == null) {
            this.id = new TenderProviderId();
        }
        this.id.setTenderId(tender.getId());
    }

    public ProviderEntity getProvider() {
        return provider;
    }

    public void setProvider(ProviderEntity provider) {
        this.provider = provider;
        if (this.id == null) {
            this.id = new TenderProviderId();
        }
        this.id.setProviderId(provider.getId());
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }
}
