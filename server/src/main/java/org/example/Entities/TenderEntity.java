package org.example.Entities;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "tenders")
public class TenderEntity extends BaseEntity{

    @Column(name = "tender_name", nullable = false)
    private String TenderName;

    @Column(name = "final_estimation")
    private Double FinalEstimation;

    public TenderEntity() {super();}

    @OneToMany(mappedBy = "tender", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<TenderProviderEntity> ProviderLinks = new ArrayList<>();

    public TenderEntity(String tenderName, Double finalEstimation) {
        this();
        TenderName = tenderName;
        FinalEstimation = finalEstimation;
    }

    public String getTenderName() {
        return TenderName;
    }

    public void setTenderName(String name) {
        TenderName = name;
    }

    public Double getFinalEstimation() {
        return FinalEstimation;
    }

    public void setFinalEstimation(Double finalEstimation) {
        FinalEstimation = finalEstimation;
    }

    public List<TenderProviderEntity> getProviderLinks() { return ProviderLinks; }

    public void setProviderLinks(List<TenderProviderEntity> providerLinks) { ProviderLinks = providerLinks; }
}
