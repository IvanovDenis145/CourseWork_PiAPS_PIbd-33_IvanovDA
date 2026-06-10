package org.example.Repository;

import org.example.Entities.TenderEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface TenderRepository extends JpaRepository<TenderEntity, UUID> {

    // Поиск тендера по названию (частичное совпадение)
    @Query("SELECT t FROM TenderEntity t WHERE LOWER(t.tenderName) LIKE LOWER(CONCAT('%', :name, '%'))")
    Page<TenderEntity> searchByName(@Param("name") String name, Pageable pageable);

    // Тендеры с итоговой оценкой выше порога
    List<TenderEntity> findByFinalEstimationGreaterThanEqual(Double minEstimation);

    // Получение тендеров с участниками
    @Query("SELECT DISTINCT t FROM TenderEntity t LEFT JOIN FETCH t.providerLinks")
    List<TenderEntity> findAllWithProviders();

    // Тендеры, в которых участвует конкретный поставщик
    @Query("SELECT t FROM TenderEntity t JOIN t.providerLinks pl WHERE pl.provider.id = :providerId")
    List<TenderEntity> findByProviderId(@Param("providerId") UUID providerId);

    @Query("SELECT DISTINCT t FROM TenderEntity t " +
            "LEFT JOIN FETCH t.providerLinks pl " +
            "LEFT JOIN FETCH pl.provider " +
            "WHERE t.id = :id")
    Optional<TenderEntity> findByIdWithProviders(@Param("id") UUID id);
}
