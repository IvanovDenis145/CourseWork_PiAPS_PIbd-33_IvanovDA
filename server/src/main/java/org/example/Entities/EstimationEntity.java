package org.example.Entities;

import jakarta.persistence.*;

@Entity
@Table(name = "estimations")
public class EstimationEntity extends BaseEntity{

    @Column(name = "value", nullable = false)
    private int Value;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "provider_id", nullable = false)
    private ProviderEntity Provider;

    @Column(name = "comment")
    private String Сomment;

    public EstimationEntity() {super();}

    public EstimationEntity(int value, ProviderEntity provider) {
        this();
        Value = value;
        Provider = provider;
    }

    public EstimationEntity(int value, ProviderEntity provider, String comment) {
        this();
        Value = value;
        Provider = provider;
        Сomment = comment;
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

    public String getComment() { return Сomment; }
    public void setComment(String comment) { Сomment = comment; }
}
