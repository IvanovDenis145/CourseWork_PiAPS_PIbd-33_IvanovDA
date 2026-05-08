package org.example.Service;

import org.example.Entities.ProviderEntity;
import org.example.Entities.TenderEntity;
import org.example.Entities.TenderProviderEntity;
import org.example.Pagination.PageRs;
import org.example.Service.TenderRq;
import org.example.Service.TenderRs;
import org.example.Error.NotFoundException;
import org.example.Repository.TenderProviderRepository;
import org.example.Repository.TenderRepository;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class TenderService {

    private final TenderRepository tenderRepository;
    private final TenderProviderRepository tenderProviderRepository;
    private final ProviderService providerService;

    public TenderService(TenderRepository tenderRepository,
                         TenderProviderRepository tenderProviderRepository,
                         ProviderService providerService) {
        this.tenderRepository = tenderRepository;
        this.tenderProviderRepository = tenderProviderRepository;
        this.providerService = providerService;
    }

    @Transactional(readOnly = true)
    public TenderEntity getEntity(UUID id) {
        return tenderRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(TenderEntity.class, id));
    }

    @Transactional(readOnly = true)
    public PageRs<TenderRs> getAll(Pageable pageable) {
        return PageRs.from(tenderRepository.findAll(pageable), TenderRs::from);
    }

    @Transactional(readOnly = true)
    public TenderRs get(UUID id) {
        return TenderRs.from(getEntity(id));
    }

    @Transactional
    public TenderRs create(TenderRq rq) {
        TenderEntity entity = new TenderEntity(rq.tenderName(), rq.finalEstimation());
        return TenderRs.from(tenderRepository.save(entity));
    }

    @Transactional
    public TenderRs update(UUID id, TenderRq rq) {
        TenderEntity entity = getEntity(id);
        entity.setTenderName(rq.tenderName());
        entity.setFinalEstimation(rq.finalEstimation());
        return TenderRs.from(tenderRepository.save(entity));
    }

    @Transactional
    public void delete(UUID id) {
        tenderRepository.delete(getEntity(id));
    }

    @Transactional
    public void addProviderToTender(UUID tenderId, UUID providerId, LocalDate participationDate) {
        TenderEntity tender = getEntity(tenderId);
        ProviderEntity provider = providerService.getEntity(providerId);
        TenderProviderEntity link = new TenderProviderEntity(tender, provider, participationDate);
        tenderProviderRepository.save(link);
    }

    @Transactional(readOnly = true)
    public List<TenderRs> searchByName(String name) {
        return tenderRepository.searchByName(name, Pageable.unpaged()).stream()
                .map(TenderRs::from)
                .collect(Collectors.toList());
    }
}