package org.example.Entities;

import jakarta.persistence.*;

@Entity
@Table(name = "estimations")
public class EstimationEntity extends BaseEntity{

    @Column(name = "value", nullable = false)
    private int value;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "provider_id", nullable = false)
    private ProviderEntity provider;

    @Column(name = "comment")
    private String comment;

    public EstimationEntity() {super();}

    public EstimationEntity(int value, ProviderEntity provider) {
        this();
        this.value = value;
        this.provider = provider;
    }

    public EstimationEntity(int value, ProviderEntity provider, String comment) {
        this();
        this.value = value;
        this.provider = provider;
        this.comment = comment;
    }

    public ProviderEntity getProvider() {
        return provider;
    }

    public void setProvider(ProviderEntity provider) {
        this.provider = provider;
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }

    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }
}
