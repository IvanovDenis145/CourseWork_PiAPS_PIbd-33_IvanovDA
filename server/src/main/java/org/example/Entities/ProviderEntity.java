package org.example.Entities;

import org.example.Entities.Types.ProductType;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "providers")
public class ProviderEntity extends BaseEntity {

    @Column(name = "provider_name", nullable = false, unique = true)
    private String providerName;

    @Column(name = "avatar")
    private String avatar;

    @Column(name = "average_estimation")
    private Double averageEstimation;

    @Enumerated(EnumType.STRING)
    @Column(name = "product_type", nullable = false)
    private ProductType productType;

    @OneToMany(mappedBy = "provider", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<EstimationEntity> estimations = new ArrayList<>();

    @OneToMany(mappedBy = "provider", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<PurchasePlanEntity> purchasePlans = new ArrayList<>();

    public ProviderEntity() {
        super();
    }

    public ProviderEntity(String name, String avatar, Double averageEstimation, ProductType type) {
        this();
        this.providerName = name;
        this.avatar = avatar;
        this.averageEstimation = averageEstimation;
        this.productType = type;
    }

    public String getProviderName() {
        return providerName;
    }

    public void setProviderName(String name) {
        providerName = name;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public Double getAverageEstimation() {
        return averageEstimation;
    }

    public void setAverageEstimation(Double averageEstimation) {
        this.averageEstimation = averageEstimation;
    }

    public ProductType getProductType() {
        return productType;
    }

    public void setProductType(ProductType type) {
        productType = type;
    }

    public List<EstimationEntity> getEstimations() { return estimations; }

    public void setEstimations(List<EstimationEntity> estimations) { this.estimations = estimations; }

    public List<PurchasePlanEntity> getPurchasePlans() { return purchasePlans; }

    public void setPurchasePlans(List<PurchasePlanEntity> purchasePlans) { this.purchasePlans = purchasePlans; }
}

