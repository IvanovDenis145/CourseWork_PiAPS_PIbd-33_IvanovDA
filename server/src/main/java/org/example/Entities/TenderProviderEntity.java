package org.example.Entities;

import java.time.LocalDate;

public class TenderProviderEntity {

    private TenderEntity Tender;

    private ProviderEntity Provider;

    private LocalDate Date;

    public TenderProviderEntity() {}

    public TenderProviderEntity(TenderEntity tender, ProviderEntity provider, LocalDate date) {
        Tender = tender;
        Provider = provider;
        Date = date;
    }

    public TenderEntity getTender() {
        return Tender;
    }

    public void setTender(TenderEntity tender) {
        Tender = tender;
    }

    public ProviderEntity getProvider() {
        return Provider;
    }

    public void setProvider(ProviderEntity provider) {
        Provider = provider;
    }

    public LocalDate getDate() {
        return Date;
    }

    public void setDate(LocalDate date) {
        Date = date;
    }
}
