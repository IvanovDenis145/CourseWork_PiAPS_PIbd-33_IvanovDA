package org.example.Entities;

import org.example.Entities.Types.Status;

import java.time.LocalDate;

public class PurchasePlanEntity extends BaseEntity{

    private String PlanName;

    private LocalDate Date;

    private Float Price;

    private Status Status;

    private String Comments;

    private ProviderEntity Provider;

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
}
