package org.example.Repository;

import org.example.Entities.PurchaseRequestEntity;
import org.example.Entities.Types.Product_Type;
import org.example.Entities.Types.Status;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface PurchaseRequestRepository extends JpaRepository<PurchaseRequestEntity, UUID>{

    // Фильтрация заявок по подразделению (п.3)
    Page<PurchaseRequestEntity> findByDivisionId(UUID divisionId, Pageable pageable);

    // Поиск заявок по названию продукта (частичное совпадение)
    @Query("SELECT pr FROM PurchaseRequestEntity pr WHERE LOWER(pr.productName) LIKE LOWER(CONCAT('%', :productName, '%'))")
    Page<PurchaseRequestEntity> searchByProductName(@Param("productName") String productName, Pageable pageable);

    // Фильтрация по типу продукта и статусу
    Page<PurchaseRequestEntity> findByProductTypeAndStatus(Product_Type productType, Status status, Pageable pageable);

    // Заявки с определённым статусом
    Page<PurchaseRequestEntity> findByStatus(Status status, Pageable pageable);

    // Все заявки, готовые для включения в план (например, со статусом Agreed)
    @Query("SELECT pr FROM PurchaseRequestEntity pr WHERE pr.status = 'Agreed'")
    List<PurchaseRequestEntity> findAllAgreedRequests();

    // Заявки подразделений определённого типа (производственные/непроизводственные)
    @Query("SELECT pr FROM PurchaseRequestEntity pr JOIN pr.division d WHERE d.division_type = :divisionType")
    Page<PurchaseRequestEntity> findByDivisionType(@Param("divisionType") String divisionType, Pageable pageable);
}
