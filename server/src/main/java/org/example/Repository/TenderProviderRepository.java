package org.example.Repository;

import org.example.Entities.TenderProviderEntity;
import org.example.Entities.TenderProviderId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Repository
public interface TenderProviderRepository  extends JpaRepository<TenderProviderEntity, TenderProviderId> {

    // Участники конкретного тендера
    List<TenderProviderEntity> findByIdTenderId(UUID tenderId);

    // Тендеры, в которых участвовал поставщик в указанный период
    @Query("SELECT tp FROM TenderProviderEntity tp WHERE tp.provider.id = :providerId AND tp.date BETWEEN :start AND :end")
    List<TenderProviderEntity> findByProviderAndDateBetween(@Param("providerId") UUID providerId,
                                                            @Param("start") LocalDate start,
                                                            @Param("end") LocalDate end);
}
