package org.example.Entities;

import org.example.Entities.Types.Product_Type;
import org.example.Entities.Types.Status;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "purchase_requests")
public class PurchaseRequestEntity extends BaseEntity{

    @Column(name = "product_name", nullable = false)
    private String ProductName;

    @Enumerated(EnumType.STRING)
    @Column(name = "product_type", nullable = false)
    private Product_Type Product_type;

    @Column(name = "price", nullable = false)
    private Float Price;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private Status Status;

    @Column(name = "image")
    private String Image;

    @Column(name = "comments", length = 1000)
    private String Comments;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "division_id", nullable = false)
    private DivisionEntity Division;

    @OneToMany(mappedBy = "purchaseRequest", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<PurchaseRequestPurchasePlanEntity> PlanLinks = new ArrayList<>();

    public PurchaseRequestEntity() {super();}

    public PurchaseRequestEntity(String productName, Product_Type type, Float price, Status status,
                                 String image, String comments, DivisionEntity division) {
        this();
        ProductName = productName;
        Product_type = type;
        Price = price;
        Status = status;
        Image = image;
        Comments = comments;
        Division = division;
    }

    public String getProductName() {
        return ProductName;
    }

    public void setProductName(String name){
        ProductName = name;
    }

    public Product_Type getProduct_type() {
        return Product_type;
    }

    public void setProduct_type(Product_Type type){
        Product_type = type;
    }

    public Float getPrice() {
        return Price;
    }

    public void setPrice(Float price){
        Price = price;
    }

    public Status getStatus() {
        return Status;
    }

    public void setStatus(Status status){
        Status = status;
    }

    public String getImage() {
        return Image;
    }

    public void setImage(String image){
        Image = image;
    }

    public String getComments() {
        return Comments;
    }

    public void setComments(String comments){
        Comments = comments;
    }

    public DivisionEntity getDivision() {
        return Division;
    }

    public void setDivision(DivisionEntity division){
        Division = division;
    }

    public List<PurchaseRequestPurchasePlanEntity> getPlanLinks() { return PlanLinks; }

    public void setPlanLinks(List<PurchaseRequestPurchasePlanEntity> planLinks) { PlanLinks = planLinks; }
}
