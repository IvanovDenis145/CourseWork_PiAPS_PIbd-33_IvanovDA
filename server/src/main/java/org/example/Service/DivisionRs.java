package org.example.Service;

import org.example.Entities.DivisionEntity;
import org.example.Entities.Types.Division_Type;
import java.util.UUID;

public record DivisionRs(
        UUID id,
        String name,
        Division_Type divisionType
) {
    public static DivisionRs from(DivisionEntity entity) {
        return new DivisionRs(entity.getId(), entity.getName(), entity.getDivision_type());
    }
}
