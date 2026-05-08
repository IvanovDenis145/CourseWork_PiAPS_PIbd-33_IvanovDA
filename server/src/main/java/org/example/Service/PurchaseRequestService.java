package org.example.Service;

import org.example.Entities.DivisionEntity;
import org.example.Entities.PurchaseRequestEntity;
import org.example.Entities.Types.Product_Type;
import org.example.Entities.Types.Status;
import org.example.Pagination.PageRs;
import org.example.Service.PurchaseRequestRq;
import org.example.Service.PurchaseRequestRs;
import org.example.Error.NotFoundException;
import org.example.Repository.PurchaseRequestRepository;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class PurchaseRequestService {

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
        return PurchaseRequestRs.from(requestRepository.save(entity));
    }

    @Transactional
    public PurchaseRequestRs update(UUID id, PurchaseRequestRq rq) {
        PurchaseRequestEntity entity = getEntity(id);
        DivisionEntity division = divisionService.getEntity(rq.divisionId());
        entity.setProductName(rq.productName());
        entity.setProduct_type(rq.productType());
        entity.setPrice(rq.price());
        entity.setStatus(rq.status());
        entity.setImage(rq.image());
        entity.setComments(rq.comments());
        entity.setDivision(division);
        return PurchaseRequestRs.from(requestRepository.save(entity));
    }

    @Transactional
    public void delete(UUID id) {
        requestRepository.delete(getEntity(id));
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
    public PageRs<PurchaseRequestRs> filterByTypeAndStatus(Product_Type type, Status status, Pageable pageable) {
        return PageRs.from(requestRepository.findByProductTypeAndStatus(type, status, pageable), PurchaseRequestRs::from);
    }

    @Transactional(readOnly = true)
    public List<PurchaseRequestRs> getAgreedRequests() {
        return requestRepository.findAllAgreedRequests().stream()
                .map(PurchaseRequestRs::from)
                .collect(Collectors.toList());
    }
}