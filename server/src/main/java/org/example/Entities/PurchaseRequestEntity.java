package org.example.Entities;

import org.example.Entities.Types.ProductType;
import org.example.Entities.Types.Status;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "purchase_requests")
public class PurchaseRequestEntity extends BaseEntity{

    @Column(name = "product_name", nullable = false)
    private String productName;

    @Enumerated(EnumType.STRING)
    @Column(name = "product_type", nullable = false)
    private ProductType productType;

    @Column(name = "price", nullable = false)
    private Float price;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private Status status;

    @Column(name = "image")
    private String image;

    @Column(name = "comments", length = 1000)
    private String comments;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "division_id", nullable = false)
    private DivisionEntity division;

    @OneToMany(mappedBy = "purchaseRequest", cascade = CascadeType.REMOVE, fetch = FetchType.LAZY)
    private List<PurchaseRequestPurchasePlanEntity> PlanLinks = new ArrayList<>();

    public PurchaseRequestEntity() {super();}

    public PurchaseRequestEntity(String productName, ProductType type, Float price, Status status,
                                 String image, String comments, DivisionEntity division) {
        this();
        this.productName = productName;
        productType = type;
        this.price = price;
        this.status = status;
        this.image = image;
        this.comments = comments;
        this.division = division;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String name){
        productName = name;
    }

    public ProductType getProduct_type() {
        return productType;
    }

    public void setProduct_type(ProductType type){
        productType = type;
    }

    public Float getPrice() {
        return price;
    }

    public void setPrice(Float price){
        this.price = price;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status){
        this.status = status;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image){
        this.image = image;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments){
        this.comments = comments;
    }

    public DivisionEntity getDivision() {
        return division;
    }

    public void setDivision(DivisionEntity division){
        this.division = division;
    }

    public List<PurchaseRequestPurchasePlanEntity> getPlanLinks() { return PlanLinks; }

    public void setPlanLinks(List<PurchaseRequestPurchasePlanEntity> planLinks) { PlanLinks = planLinks; }
}
