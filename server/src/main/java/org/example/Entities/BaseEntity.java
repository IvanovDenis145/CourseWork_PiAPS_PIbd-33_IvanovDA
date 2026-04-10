package org.example.Entities;


import java.util.UUID;

public abstract class BaseEntity {

    protected UUID Id;

    protected BaseEntity() {}

    public UUID getId() {
        return Id;
    }

    public void setId(UUID Id) {
        this.Id = Id;
    }
}
