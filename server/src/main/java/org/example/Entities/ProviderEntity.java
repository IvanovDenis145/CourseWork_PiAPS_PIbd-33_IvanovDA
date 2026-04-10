package org.example.Entities;

import org.example.Entities.Types.Product_Type;

public class ProviderEntity extends BaseEntity {
    private String ProviderName;

    private String Avatar;

    private Double AverageEstimation;

    private Product_Type ProductType;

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
}

