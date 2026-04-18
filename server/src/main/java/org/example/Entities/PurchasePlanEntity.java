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
    private String PlanName;

    @Column(name = "date", nullable = false)
    private LocalDate Date;


    @Column(name = "price", nullable = false)
    private Float Price;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private Status Status;

    @Column(name = "comments", length = 1000)
    private String Comments;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "provider_id", nullable = false)
    private ProviderEntity Provider;

    @OneToMany(mappedBy = "purchasePlan", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<PurchaseRequestPurchasePlanEntity> RequestLinks = new ArrayList<>();

    @OneToOne(mappedBy = "purchasePlan", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private OrderEntity Order;

    public PurchasePlanEntity() {super();}

    public PurchasePlanEntity(String planName, LocalDate date, Status status,
                              Float price, String comments, ProviderEntity provider) {
        this();
        PlanName = planName;
        Date = date;
        Price = price;
        Status = status;
        Comments = comments;
        Provider = provider;
    }


    public String getPlanName() {
        return PlanName;
    }

    public void setPlanName(String planName) {
        PlanName = planName;
    }

    public LocalDate getDate() {
        return Date;
    }

    public void setDate(LocalDate date) {
        Date = date;
    }

    public Float getPrice() {
        return Price;
    }

    public void setPrice(Float price) {
        Price = price;
    }

    public Status getStatus() {
        return Status;
    }

    public void setStatus(Status status) {
        Status = status;
    }

    public String getComments() {
        return Comments;
    }

    public void setComments(String comments) {
        Comments = comments;
    }

    public ProviderEntity getProvider() {
        return Provider;
    }

    public void setProvider(ProviderEntity provider) {
        Provider = provider;
    }

    public List<PurchaseRequestPurchasePlanEntity> getRequestLinks() { return RequestLinks; }

    public void setRequestLinks(List<PurchaseRequestPurchasePlanEntity> requestLinks) { RequestLinks = requestLinks; }

    public OrderEntity getOrder() { return Order; }

    public void setOrder(OrderEntity order) { Order = order; }
}
