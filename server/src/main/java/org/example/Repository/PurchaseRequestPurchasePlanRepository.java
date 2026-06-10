package org.example.Repository;

import org.example.Entities.PurchaseRequestPurchasePlanEntity;
import org.example.Entities.PurchaseRequestPurchasePlanId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface PurchaseRequestPurchasePlanRepository extends JpaRepository<PurchaseRequestPurchasePlanEntity, PurchaseRequestPurchasePlanId> {

    // Связи для конкретного плана
    List<PurchaseRequestPurchasePlanEntity> findByIdPurchasePlanId(UUID planId);

    // Связи для конкретной заявки
    List<PurchaseRequestPurchasePlanEntity> findByIdPurchaseRequestId(UUID requestId);

    // Суммарное количество товара по плану (для контроля объёмов)
    @Query("SELECT SUM(prpp.quantity) FROM PurchaseRequestPurchasePlanEntity prpp WHERE prpp.purchasePlan.id = :planId")
    Integer sumQuantityByPlanId(@Param("planId") UUID planId);

    @Modifying
    @Query("DELETE FROM PurchaseRequestPurchasePlanEntity l WHERE l.purchasePlan.id = :planId")
    void deleteByPlanId(@Param("planId") UUID planId);
}
