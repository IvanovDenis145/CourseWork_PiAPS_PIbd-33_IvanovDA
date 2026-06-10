package org.example.Entities;

import org.example.Entities.Types.Status;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "purchase_plans")
public class PurchasePlanEntity extends BaseEntity{

    @Column(name = "plan_name", nullable = false)
    private String planName;

    @Column(name = "date", nullable = false)
    private LocalDate date;


    @Column(name = "price", nullable = false)
    private Float price;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private Status status;

    @Column(name = "comments", length = 1000)
    private String comments;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "provider_id", nullable = false)
    private ProviderEntity provider;

    @OneToMany(mappedBy = "purchasePlan", cascade = CascadeType.REMOVE, fetch = FetchType.LAZY)
    private List<PurchaseRequestPurchasePlanEntity> requestLinks = new ArrayList<>();

    @OneToOne(mappedBy = "purchasePlan", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private OrderEntity order;

    public PurchasePlanEntity() {super();}

    public PurchasePlanEntity(String planName, LocalDate date, Status status,
                              Float price, String comments, ProviderEntity provider) {
        this();
        this.planName = planName;
        this.date = date;
        this.price = price;
        this.status = status;
        this.comments = comments;
        this.provider = provider;
    }


    public String getPlanName() {
        return planName;
    }

    public void setPlanName(String planName) {
        this.planName = planName;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Float getPrice() {
        return price;
    }

    public void setPrice(Float price) {
        this.price = price;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public ProviderEntity getProvider() {
        return provider;
    }

    public void setProvider(ProviderEntity provider) {
        this.provider = provider;
    }

    public List<PurchaseRequestPurchasePlanEntity> getRequestLinks() { return requestLinks; }

    public void setRequestLinks(List<PurchaseRequestPurchasePlanEntity> requestLinks) { this.requestLinks = requestLinks; }

    public OrderEntity getOrder() { return order; }

    public void setOrder(OrderEntity order) { this.order = order; }
}
