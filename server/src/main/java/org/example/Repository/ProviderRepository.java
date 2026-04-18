package org.example.Repository;

import org.example.Entities.ProviderEntity;
import org.example.Entities.Types.Product_Type;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ProviderRepository extends JpaRepository<ProviderEntity, UUID> {

    // Поиск поставщиков по имени (частичное совпадение, без учёта регистра)
    @Query("SELECT p FROM ProviderEntity p WHERE LOWER(p.providerName) LIKE LOWER(CONCAT('%', :name, '%'))")
    Page<ProviderEntity> searchByName(@Param("name") String name, Pageable pageable);

    // Фильтрация поставщиков по типу продукта
    Page<ProviderEntity> findByProductType(Product_Type productType, Pageable pageable);

    // Фильтрация по диапазону средней оценки
    @Query("SELECT p FROM ProviderEntity p WHERE p.averageEstimation BETWEEN :min AND :max")
    Page<ProviderEntity> findByAverageEstimationBetween(@Param("min") Double min,
                                                        @Param("max") Double max,
                                                        Pageable pageable);

    // Получение всех поставщиков с их оценками (для расчёта средней)
    @Query("SELECT p FROM ProviderEntity p LEFT JOIN FETCH p.estimations")
    List<ProviderEntity> findAllWithEstimations();

    // Получение поставщиков, участвовавших в тендерах (п.5)
    @Query("SELECT DISTINCT p FROM ProviderEntity p JOIN p.purchasePlans pp WHERE pp.status = 'Agreed'")
    List<ProviderEntity> findProvidersWithAgreedPlans();

    // Статистика по оценкам поставщика (п.2)
    @Query("SELECT AVG(e.value) FROM EstimationEntity e WHERE e.provider.id = :providerId")
    Double calculateAverageEstimation(@Param("providerId") UUID providerId);
}
