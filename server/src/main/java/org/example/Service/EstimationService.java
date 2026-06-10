package org.example.Service;

import org.example.Entities.EstimationEntity;
import org.example.Entities.ProviderEntity;
import org.example.Service.EstimationRq;
import org.example.Service.EstimationRs;
import org.example.Error.NotFoundException;
import org.example.Repository.EstimationRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class EstimationService {

    private static final Logger log = LoggerFactory.getLogger(EstimationService.class);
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
        log.info("Создание оценки для поставщика ID: {} (оценка: {})", rq.providerId(), rq.value());
        ProviderEntity provider = providerService.getEntity(rq.providerId());
        EstimationEntity entity = new EstimationEntity(rq.value(), provider, rq.comment());
        EstimationEntity saved = estimationRepository.save(entity);
        providerService.updateAverageEstimation(provider.getId());
        log.info("Оценка создана с ID: {}, новая средняя оценка поставщика обновлена", saved.getId());
        return EstimationRs.from(saved);
    }

    @Transactional
    public void delete(UUID id) {

        EstimationEntity entity = getEntity(id);
        UUID providerId = entity.getProvider().getId();
        log.warn("Удаление оценки ID: {} для поставщика ID: {}", id, providerId);
        estimationRepository.delete(entity);
        providerService.updateAverageEstimation(providerId);
        log.info("Оценка удалена, средняя оценка поставщика пересчитана");
    }
}