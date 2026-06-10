package org.example.Repository;

import org.example.Entities.PurchasePlanEntity;
import org.example.Entities.Types.Status;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Repository
public interface PurchasePlanRepository extends JpaRepository<PurchasePlanEntity, UUID> {

    // Фильтрация планов по статусу
    Page<PurchasePlanEntity> findByStatus(Status status, Pageable pageable);

    // Планы для конкретного поставщика
    Page<PurchasePlanEntity> findByProviderId(UUID providerId, Pageable pageable);

    // Планы, созданные в заданном диапазоне дат
    Page<PurchasePlanEntity> findByDateBetween(LocalDate start, LocalDate end, Pageable pageable);

    // Получение планов, готовых к преобразованию в заказ (п.6)
    @Query("SELECT pp FROM PurchasePlanEntity pp WHERE pp.status = 'Agreed' AND pp.order IS NULL")
    List<PurchasePlanEntity> findPlansReadyForOrder();

    // Планы, по которым ещё не создан заказ (для формирования заказов)
    @Query("SELECT pp FROM PurchasePlanEntity pp LEFT JOIN pp.order o WHERE o IS NULL")
    List<PurchasePlanEntity> findPlansWithoutOrder();

    // Отчёт по планам за период с агрегацией (п.8)
    @Query("SELECT pp.provider.id, COUNT(pp), SUM(pp.price) FROM PurchasePlanEntity pp " +
            "WHERE pp.date BETWEEN :start AND :end GROUP BY pp.provider.id")
    List<Object[]> getPurchasePlanSummaryByProvider(@Param("start") LocalDate start,
                                                    @Param("end") LocalDate end);

    @Query("SELECT p.id, p.providerName, COUNT(pp), SUM(pp.price) " +
            "FROM PurchasePlanEntity pp " +
            "JOIN pp.provider p " +
            "WHERE pp.date BETWEEN :start AND :end " +
            "GROUP BY p.id, p.providerName")
    List<Object[]> getPurchasePlanSummaryWithProviderName(@Param("start") LocalDate start,
                                                          @Param("end") LocalDate end);
}
