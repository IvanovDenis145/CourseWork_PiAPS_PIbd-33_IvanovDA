package org.example.Service;

import org.example.Entities.DivisionEntity;
import org.example.Entities.PurchaseRequestEntity;
import org.example.Entities.Types.ProductType;
import org.example.Entities.Types.Status;
import org.example.Pagination.PageRs;
import org.example.Error.NotFoundException;
import org.example.Repository.PurchaseRequestRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class PurchaseRequestService {
    private static final Logger log = LoggerFactory.getLogger(PurchaseRequestService.class);
    private final PurchaseRequestRepository requestRepository;
    private final DivisionService divisionService;

    public PurchaseRequestService(PurchaseRequestRepository requestRepository, DivisionService divisionService) {
        this.requestRepository = requestRepository;
        this.divisionService = divisionService;
    }

    @Transactional(readOnly = true)
    public PurchaseRequestEntity getEntity(UUID id) {
        return requestRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(PurchaseRequestEntity.class, id));
    }

    @Transactional(readOnly = true)
    public PageRs<PurchaseRequestRs> getAll(Pageable pageable) {
        return PageRs.from(requestRepository.findAll(pageable), PurchaseRequestRs::from);
    }

    @Transactional(readOnly = true)
    public PurchaseRequestRs get(UUID id) {
        return PurchaseRequestRs.from(getEntity(id));
    }

    @Transactional
    public PurchaseRequestRs create(PurchaseRequestRq rq) {
        log.info("Создание заявки на закупку: {} (тип: {}, цена: {}, статус: {}, подразделение: {})",
                rq.productName(), rq.productType(), rq.price(), rq.status(), rq.divisionId());
        DivisionEntity division = divisionService.getEntity(rq.divisionId());
        PurchaseRequestEntity entity = new PurchaseRequestEntity(
                rq.productName(),
                rq.productType(),
                rq.price(),
                rq.status(),
                rq.image(),
                rq.comments(),
                division
        );
        log.info("Заявка создана с ID: {}", entity.getId());
        return PurchaseRequestRs.from(requestRepository.save(entity));
    }

    @Transactional
    public PurchaseRequestRs update(UUID id, PurchaseRequestRq rq) {
        log.info("Обновление заявки ID: {}", id);
        PurchaseRequestEntity entity = getEntity(id);
        DivisionEntity division = divisionService.getEntity(rq.divisionId());
        entity.setProductName(rq.productName());
        entity.setProduct_type(rq.productType());
        entity.setPrice(rq.price());
        entity.setStatus(rq.status());
        entity.setImage(rq.image());
        entity.setComments(rq.comments());
        entity.setDivision(division);
        log.info("Заявка ID {} обновлена", id);
        return PurchaseRequestRs.from(requestRepository.save(entity));
    }

    @Transactional
    public void delete(UUID id) {
        log.warn("Удаление заявки ID: {}", id);
        requestRepository.delete(getEntity(id));
        log.info("Заявка ID {} удалена", id);
    }

    @Transactional(readOnly = true)
    public PageRs<PurchaseRequestRs> filterByDivision(UUID divisionId, Pageable pageable) {
        return PageRs.from(requestRepository.findByDivisionId(divisionId, pageable), PurchaseRequestRs::from);
    }

    @Transactional(readOnly = true)
    public PageRs<PurchaseRequestRs> searchByProductName(String name, Pageable pageable) {
        return PageRs.from(requestRepository.searchByProductName(name, pageable), PurchaseRequestRs::from);
    }

    @Transactional(readOnly = true)
    public PageRs<PurchaseRequestRs> filterByTypeAndStatus(ProductType type, Status status, Pageable pageable) {
        return PageRs.from(requestRepository.findByProductTypeAndStatus(type, status, pageable), PurchaseRequestRs::from);
    }

    @Transactional(readOnly = true)
    public List<PurchaseRequestRs> getAgreedRequests() {
        return requestRepository.findAllAgreedRequests().stream()
                .map(PurchaseRequestRs::from)
                .collect(Collectors.toList());
    }

    @Transactional
    public PurchaseRequestRs changeStatus(UUID id, ChangeStatusRq rq) {
        log.info("Изменение статуса заявки ID: {} на {}", id, rq.status());
        PurchaseRequestEntity entity = getEntity(id);
        entity.setStatus(Status.valueOf(rq.status()));
        if (rq.comment() != null && !rq.comment().isBlank()) {
            entity.setComments(rq.comment());
        }
        log.info("Статус заявки ID {} изменён на {} с комментарием: {}", id, rq.status(), rq.comment());
        return PurchaseRequestRs.from(requestRepository.save(entity));
    }
}