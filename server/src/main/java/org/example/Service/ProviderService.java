package org.example.Service;

import org.example.Entities.ProviderEntity;
import org.example.Entities.Types.ProductType;
import org.example.Pagination.PageRs;
import org.example.Error.NotFoundException;
import org.example.Repository.ProviderRepository;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;

@Service
public class ProviderService {

    private static final Logger log = LoggerFactory.getLogger(ProviderService.class);

    private final ProviderRepository providerRepository;

    public ProviderService(ProviderRepository providerRepository) {
        this.providerRepository = providerRepository;
    }

    @Transactional(readOnly = true)
    public ProviderEntity getEntity(UUID id) {
        return providerRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(ProviderEntity.class, id));
    }

    @Transactional(readOnly = true)
    public PageRs<ProviderRs> getAll(Pageable pageable) {
        return PageRs.from(providerRepository.findAll(pageable), ProviderRs::from);
    }

    @Transactional(readOnly = true)
    public ProviderRs get(UUID id) {
        return ProviderRs.from(getEntity(id));
    }

    @Transactional
    public ProviderRs create(ProviderRq rq) {
        log.info("Создание поставщика: {}", rq.providerName());
        ProviderEntity entity = new ProviderEntity(
                rq.providerName(),
                rq.avatar(),
                rq.averageEstimation(),
                rq.productType()
        );
        log.info("Поставщик создан с ID: {}", entity.getId());
        return ProviderRs.from(providerRepository.save(entity));
    }

    @Transactional
    public ProviderRs update(UUID id, ProviderRq rq) {
        log.info("Обновление поставщика с ID: {}", id);
        ProviderEntity entity = getEntity(id);
        entity.setProviderName(rq.providerName());
        entity.setAvatar(rq.avatar());
        entity.setAverageEstimation(rq.averageEstimation());
        entity.setProductType(rq.productType());
        log.info("Поставщик с ID {} обновлён", id);
        return ProviderRs.from(providerRepository.save(entity));
    }

    @Transactional
    public void delete(UUID id) {
        log.warn("Удаление поставщика с ID: {}", id);
        providerRepository.delete(getEntity(id));
        log.info("Поставщик с ID {} удалён", id);
    }

    @Transactional(readOnly = true)
    public PageRs<ProviderRs> searchByName(String name, Pageable pageable) {
        return PageRs.from(providerRepository.searchByName(name, pageable), ProviderRs::from);
    }

    @Transactional(readOnly = true)
    public PageRs<ProviderRs> filterByType(ProductType type, Pageable pageable) {
        return PageRs.from(providerRepository.findByProductType(type, pageable), ProviderRs::from);
    }

    @Transactional(readOnly = true)
    public PageRs<ProviderRs> filterByEstimation(Double min, Double max, Pageable pageable) {
        return PageRs.from(providerRepository.findByAverageEstimationBetween(min, max, pageable), ProviderRs::from);
    }

    @Transactional
    public void updateAverageEstimation(UUID providerId) {
        ProviderEntity provider = getEntity(providerId);
        Double avg = providerRepository.calculateAverageEstimation(providerId);
        provider.setAverageEstimation(avg != null ? avg : 0.0);
        providerRepository.save(provider);
    }
}
