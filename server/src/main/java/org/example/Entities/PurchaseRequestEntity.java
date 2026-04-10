package org.example.Entities;

import org.example.Entities.Types.Product_Type;
import org.example.Entities.Types.Status;

public class PurchaseRequestEntity extends BaseEntity{
    private String ProductName;

    private Product_Type Product_type;

    private Float Price;

    private Status Status;

    private String Image;

    private String Comments;

    private DivisionEntity Division;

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
}
