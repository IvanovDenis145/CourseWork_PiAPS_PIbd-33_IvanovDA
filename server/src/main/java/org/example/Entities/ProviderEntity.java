package org.example.Entities;

import org.example.Entities.Types.Product_Type;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "providers")
public class ProviderEntity extends BaseEntity {

    @Column(name = "provider_name", nullable = false, unique = true)
    private String ProviderName;

    @Column(name = "avatar")
    private String Avatar;

    @Column(name = "average_estimation")
    private Double AverageEstimation;

    @Enumerated(EnumType.STRING)
    @Column(name = "product_type", nullable = false)
    private Product_Type ProductType;

    @OneToMany(mappedBy = "provider", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<EstimationEntity> Estimations = new ArrayList<>();

    @OneToMany(mappedBy = "provider", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<PurchasePlanEntity> PurchasePlans = new ArrayList<>();

    public ProviderEntity() {
        super();
    }

    public ProviderEntity(String name, String avatar, Double averageEstimation, Product_Type type) {
        this();
        ProviderName = name;
        Avatar = avatar;
        AverageEstimation = averageEstimation;
        ProductType = type;
    }

    public String getProviderName() {
        return ProviderName;
    }

    public void setProviderName(String name) {
        ProviderName = name;
    }

    public String getAvatar() {
        return Avatar;
    }

    public void setAvatar(String avatar) {
        Avatar = avatar;
    }

    public Double getAverageEstimation() {
        return AverageEstimation;
    }

    public void setAverageEstimation(Double averageEstimation) {
        AverageEstimation = averageEstimation;
    }

    public Product_Type getProductType() {
        return ProductType;
    }

    public void setProductType(Product_Type tipe) {
        ProductType = tipe;
    }

    public List<EstimationEntity> getEstimations() { return Estimations; }

    public void setEstimations(List<EstimationEntity> estimations) { Estimations = estimations; }

    public List<PurchasePlanEntity> getPurchasePlans() { return PurchasePlans; }

    public void setPurchasePlans(List<PurchasePlanEntity> purchasePlans) { PurchasePlans = purchasePlans; }
}

