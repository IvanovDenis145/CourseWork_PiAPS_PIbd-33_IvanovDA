package org.example.Entities;

import org.example.Entities.Types.Division_Type;

public class DivisionEntity extends BaseEntity {

    private String Name;

    private Division_Type Division_type;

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
}
