package org.example.Entities;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "tenders")
public class TenderEntity extends BaseEntity{

    @Column(name = "tender_name", nullable = false)
    private String tenderName;

    @Column(name = "final_estimation")
    private Double finalEstimation;

    public TenderEntity() {super();}

    @OneToMany(mappedBy = "tender", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<TenderProviderEntity> providerLinks = new ArrayList<>();

    public TenderEntity(String tenderName, Double finalEstimation) {
        this();
        this.tenderName = tenderName;
        this.finalEstimation = finalEstimation;
    }

    public String getTenderName() {
        return tenderName;
    }

    public void setTenderName(String name) {
        this.tenderName = name;
    }

    public Double getFinalEstimation() {
        return finalEstimation;
    }

    public void setFinalEstimation(Double finalEstimation) {
        this.finalEstimation = finalEstimation;
    }

    public List<TenderProviderEntity> getProviderLinks() { return providerLinks; }

    public void setProviderLinks(List<TenderProviderEntity> providerLinks) { this.providerLinks = providerLinks; }
}
