package org.example.Repository;

import org.example.Entities.EstimationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.rmi.server.UID;
import java.util.List;
import java.util.UUID;

@Repository
public interface EstimationRepository extends JpaRepository<EstimationEntity, UUID> {

    // Оценки конкретного поставщика
    List<EstimationEntity> findByProviderId(UUID providerId);

    // Средняя оценка поставщика (может использоваться для обновления поля в ProviderEntity)
    @Query("SELECT AVG(e.value) FROM EstimationEntity e WHERE e.provider.id = :providerId")
    Double getAverageValueByProviderId(@Param("providerId") UUID providerId);

    // Количество оценок для поставщика
    long countByProviderId(UUID providerId);
}
