package org.example.Entities;

public class EstimationEntity extends BaseEntity{

    private int Value;

    private ProviderEntity Provider;

    public EstimationEntity() {super();}

    public EstimationEntity(int value, ProviderEntity provider) {
        this();
        Value = value;
        Provider = provider;
    }

    public ProviderEntity getProvider() {
        return Provider;
    }

    public void setProvider(ProviderEntity provider) {
        Provider = provider;
    }

    public int getValue() {
        return Value;
    }

    public void setValue(int value) {
        Value = value;
    }
}
