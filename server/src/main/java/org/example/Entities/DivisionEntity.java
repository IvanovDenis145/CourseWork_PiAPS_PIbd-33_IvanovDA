package org.example.Entities;

import org.example.Entities.Types.Division_Type;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "divisions")
public class DivisionEntity extends BaseEntity {

    @Column(name = "name", nullable = false, unique = true)
    private String Name;

    @Enumerated(EnumType.STRING)
    @Column(name = "division_type", nullable = false)
    private Division_Type Division_type;

    @OneToMany(mappedBy = "division", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<PurchaseRequestEntity> purchaseRequests = new ArrayList<>();

    public DivisionEntity() {super();}

    public DivisionEntity(String name, Division_Type type) {
        this();
        Name = name;
        Division_type = type;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public Division_Type getDivision_type() {
        return Division_type;
    }

    public void setDivision_type(Division_Type type) {
        Division_type = type;
    }

    public List<PurchaseRequestEntity> getPurchaseRequests() { return purchaseRequests; }

    public void setPurchaseRequests(List<PurchaseRequestEntity> purchaseRequests) { this.purchaseRequests = purchaseRequests; }
}
