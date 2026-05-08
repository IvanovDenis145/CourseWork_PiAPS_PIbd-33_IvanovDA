package org.example.Service;

import org.example.Entities.ProviderEntity;
import org.example.Entities.Types.Product_Type;
import org.example.Pagination.PageRs;
import org.example.Service.ProviderRq;
import org.example.Service.ProviderRs;
import org.example.Error.NotFoundException;
import org.example.Repository.ProviderRepository;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class ProviderService {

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
        ProviderEntity entity = new ProviderEntity(
                rq.providerName(),
                rq.avatar(),
                rq.averageEstimation(),
                rq.productType()
        );
        return ProviderRs.from(providerRepository.save(entity));
    }

    @Transactional
    public ProviderRs update(UUID id, ProviderRq rq) {
        ProviderEntity entity = getEntity(id);
        entity.setProviderName(rq.providerName());
        entity.setAvatar(rq.avatar());
        entity.setAverageEstimation(rq.averageEstimation());
        entity.setProductType(rq.productType());
        return ProviderRs.from(providerRepository.save(entity));
    }

    @Transactional
    public void delete(UUID id) {
        providerRepository.delete(getEntity(id));
    }

    @Transactional(readOnly = true)
    public PageRs<ProviderRs> searchByName(String name, Pageable pageable) {
        return PageRs.from(providerRepository.searchByName(name, pageable), ProviderRs::from);
    }

    @Transactional(readOnly = true)
    public PageRs<ProviderRs> filterByType(Product_Type type, Pageable pageable) {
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
