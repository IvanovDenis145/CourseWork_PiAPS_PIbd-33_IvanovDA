package org.example.Repository;

import org.example.Entities.OrderEntity;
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
public interface OrderRepository extends JpaRepository<OrderEntity, UUID>{

    // Поиск заказов по имени (частичное совпадение)
    @Query("SELECT o FROM OrderEntity o WHERE LOWER(o.orderName) LIKE LOWER(CONCAT('%', :name, '%'))")
    Page<OrderEntity> searchByName(@Param("name") String name, Pageable pageable);

    // Заказы за период (п.6, п.8)
    Page<OrderEntity> findByDateBetween(LocalDate start, LocalDate end, Pageable pageable);

    // Заказы, связанные с конкретным планом закупок
    OrderEntity findByPurchasePlanId(UUID planId);

    // Заказы, для которых ещё не завершены все поставки (контроль сроков и объёмов – п.7)
    @Query("SELECT o FROM OrderEntity o JOIN o.deliveries d WHERE d.status IN ('Pending', 'OnTheWay', 'Delayed')")
    List<OrderEntity> findOrdersWithActiveDeliveries();

    // Заказы с просроченными поставками
    @Query("SELECT DISTINCT o FROM OrderEntity o JOIN o.deliveries d " +
            "WHERE d.status = 'Delayed' OR (d.status = 'Pending' AND d.deliveryTime < CURRENT_DATE)")
    List<OrderEntity> findOrdersWithDelayedDeliveries();

    // Общая стоимость заказов за период (для отчёта)
    @Query("SELECT SUM(o.allPrice) FROM OrderEntity o WHERE o.date BETWEEN :start AND :end")
    Double sumAllPriceBetweenDates(@Param("start") LocalDate start, @Param("end") LocalDate end);
}
