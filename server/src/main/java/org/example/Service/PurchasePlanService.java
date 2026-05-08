package org.example.Service;

import org.example.Entities.ProviderEntity;
import org.example.Entities.PurchasePlanEntity;
import org.example.Entities.PurchaseRequestEntity;
import org.example.Entities.PurchaseRequestPurchasePlanEntity;
import org.example.Entities.Types.Status;
import org.example.Pagination.PageRs;
import org.example.Service.PurchasePlanRq;
import org.example.Service.PurchasePlanRs;
import org.example.Error.NotFoundException;
import org.example.Repository.PurchasePlanRepository;
import org.example.Repository.PurchaseRequestPurchasePlanRepository;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class PurchasePlanService {

    private final PurchasePlanRepository planRepository;
    private final PurchaseRequestPurchasePlanRepository linkRepository;
    private final ProviderService providerService;
    private final PurchaseRequestService requestService;

    public PurchasePlanService(PurchasePlanRepository planRepository,
                               PurchaseRequestPurchasePlanRepository linkRepository,
                               ProviderService providerService,
                               PurchaseRequestService requestService) {
        this.planRepository = planRepository;
        this.linkRepository = linkRepository;
        this.providerService = providerService;
        this.requestService = requestService;
    }

    @Transactional(readOnly = true)
    public PurchasePlanEntity getEntity(UUID id) {
        return planRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(PurchasePlanEntity.class, id));
    }

    @Transactional(readOnly = true)
    public PageRs<PurchasePlanRs> getAll(Pageable pageable) {
        return PageRs.from(planRepository.findAll(pageable), PurchasePlanRs::from);
    }

    @Transactional(readOnly = true)
    public PurchasePlanRs get(UUID id) {
        return PurchasePlanRs.from(getEntity(id));
    }

    @Transactional
    public PurchasePlanRs create(PurchasePlanRq rq) {
        ProviderEntity provider = providerService.getEntity(rq.providerId());
        PurchasePlanEntity entity = new PurchasePlanEntity(
                rq.planName(),
                rq.date(),
                rq.status(),
                rq.price(),
                rq.comments(),
                provider
        );
        return PurchasePlanRs.from(planRepository.save(entity));
    }

    @Transactional
    public PurchasePlanRs update(UUID id, PurchasePlanRq rq) {
        PurchasePlanEntity entity = getEntity(id);
        ProviderEntity provider = providerService.getEntity(rq.providerId());
        entity.setPlanName(rq.planName());
        entity.setDate(rq.date());
        entity.setPrice(rq.price());
        entity.setStatus(rq.status());
        entity.setComments(rq.comments());
        entity.setProvider(provider);
        return PurchasePlanRs.from(planRepository.save(entity));
    }

    @Transactional
    public void delete(UUID id) {
        planRepository.delete(getEntity(id));
    }

    @Transactional
    public void addRequestToPlan(UUID planId, UUID requestId, int quantity) {
        PurchasePlanEntity plan = getEntity(planId);
        PurchaseRequestEntity request = requestService.getEntity(requestId);
        PurchaseRequestPurchasePlanEntity link = new PurchaseRequestPurchasePlanEntity(request, plan, quantity);
        linkRepository.save(link);
    }

    @Transactional(readOnly = true)
    public List<PurchasePlanRs> getPlansReadyForOrder() {
        return planRepository.findPlansReadyForOrder().stream()
                .map(PurchasePlanRs::from)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public PageRs<PurchasePlanRs> filterByStatus(Status status, Pageable pageable) {
        return PageRs.from(planRepository.findByStatus(status, pageable), PurchasePlanRs::from);
    }

    @Transactional(readOnly = true)
    public PageRs<PurchasePlanRs> filterByDateRange(LocalDate start, LocalDate end, Pageable pageable) {
        return PageRs.from(planRepository.findByDateBetween(start, end, pageable), PurchasePlanRs::from);
    }
}