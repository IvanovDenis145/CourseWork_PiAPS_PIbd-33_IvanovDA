package org.example.Entities;

import org.example.Entities.Types.DivisionType;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "divisions")
public class DivisionEntity extends BaseEntity {

    @Column(name = "name", nullable = false, unique = true)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "division_type", nullable = false)
    private DivisionType divisionType;

    @OneToMany(mappedBy = "division", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<PurchaseRequestEntity> purchaseRequests = new ArrayList<>();

    public DivisionEntity() {super();}

    public DivisionEntity(String name, DivisionType type) {
        this();
        this.name = name;
        divisionType = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public DivisionType getDivision_type() {
        return divisionType;
    }

    public void setDivision_type(DivisionType type) {
        divisionType = type;
    }

    public List<PurchaseRequestEntity> getPurchaseRequests() { return purchaseRequests; }

    public void setPurchaseRequests(List<PurchaseRequestEntity> purchaseRequests) { this.purchaseRequests = purchaseRequests; }
}
