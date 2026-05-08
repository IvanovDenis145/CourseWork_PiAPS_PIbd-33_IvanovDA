package org.example.Service;

import org.example.Entities.EstimationEntity;
import org.example.Entities.ProviderEntity;
import org.example.Service.EstimationRq;
import org.example.Service.EstimationRs;
import org.example.Error.NotFoundException;
import org.example.Repository.EstimationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class EstimationService {

    private final EstimationRepository estimationRepository;
    private final ProviderService providerService;

    public EstimationService(EstimationRepository estimationRepository, ProviderService providerService) {
        this.estimationRepository = estimationRepository;
        this.providerService = providerService;
    }

    @Transactional(readOnly = true)
    public EstimationEntity getEntity(UUID id) {
        return estimationRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(EstimationEntity.class, id));
    }

    @Transactional(readOnly = true)
    public List<EstimationRs> getByProvider(UUID providerId) {
        return estimationRepository.findByProviderId(providerId).stream()
                .map(EstimationRs::from)
                .collect(Collectors.toList());
    }

    @Transactional
    public EstimationRs create(EstimationRq rq) {
        ProviderEntity provider = providerService.getEntity(rq.providerId());
        EstimationEntity entity = new EstimationEntity(rq.value(), provider, rq.comment());
        EstimationEntity saved = estimationRepository.save(entity);
        providerService.updateAverageEstimation(provider.getId());
        return EstimationRs.from(saved);
    }

    @Transactional
    public void delete(UUID id) {
        EstimationEntity entity = getEntity(id);
        UUID providerId = entity.getProvider().getId();
        estimationRepository.delete(entity);
        providerService.updateAverageEstimation(providerId);
    }
}