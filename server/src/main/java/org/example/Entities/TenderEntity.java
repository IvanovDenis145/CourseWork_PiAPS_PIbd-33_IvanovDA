package org.example.Entities;

public class TenderEntity extends BaseEntity{
    private String TenderName;

    private Double FinalEstimation;

    public TenderEntity() {super();}

    public TenderEntity(String tenderName, Double finalEstimation) {
        this();
        TenderName = tenderName;
        FinalEstimation = finalEstimation;
    }

    public String getTenderName() {
        return TenderName;
    }

    public void setTenderName(String name) {
        TenderName = name;
    }

    public Double getFinalEstimation() {
        return FinalEstimation;
    }

    public void setFinalEstimation(Double finalEstimation) {
        FinalEstimation = finalEstimation;
    }
}
