package org.example.Repository;

import org.example.Entities.DivisionEntity;
import org.example.Entities.Types.Division_Type;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface DivisionRepository extends JpaRepository<DivisionEntity, UUID> {

    Optional<DivisionEntity> findByName(String name);

    List<DivisionEntity> findByDivision_type(Division_Type type);
}
