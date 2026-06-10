package org.example.Repository;

import org.example.Entities.DeliveryEntity;
import org.example.Entities.Types.DeliveryStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Repository
public interface DeliveryRepository extends JpaRepository<DeliveryEntity, UUID> {

    // Поставки по статусу (контроль сроков)
    List<DeliveryEntity> findByStatus(DeliveryStatus status);

    // Поставки, ожидающие доставки к определённой дате
    List<DeliveryEntity> findByStatusAndDeliveryTimeBefore(DeliveryStatus status, LocalDate date);

    // Просроченные поставки (п.7)
    @Query("SELECT d FROM DeliveryEntity d WHERE d.status = 'Delayed' OR (d.status IN ('Pending', 'OnTheWay') AND d.deliveryTime < CURRENT_DATE)")
    List<DeliveryEntity> findDelayedOrOverdue();

    // Поставки по заказу
    List<DeliveryEntity> findByOrderId(UUID orderId);

    // Объём поставок (количество продуктов) за период для отчёта
    @Query("SELECT SUM(d.productsQuantity) FROM DeliveryEntity d WHERE d.date BETWEEN :start AND :end")
    Integer sumProductsQuantityBetweenDates(@Param("start") LocalDate start, @Param("end") LocalDate end);

    @Query("SELECT d FROM DeliveryEntity d JOIN FETCH d.order WHERE d.date BETWEEN :start AND :end")
    List<DeliveryEntity> findByDateBetween(@Param("start") LocalDate start, @Param("end") LocalDate end);

    @Query("SELECT d FROM DeliveryEntity d JOIN FETCH d.order WHERE LOWER(d.order.orderName) LIKE LOWER(CONCAT('%', :orderName, '%'))")
    List<DeliveryEntity> findByOrderNameContainingIgnoreCase(@Param("orderName") String orderName);
}
