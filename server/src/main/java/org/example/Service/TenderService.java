package org.example.Service;

import org.example.Entities.ProviderEntity;
import org.example.Entities.TenderEntity;
import org.example.Entities.TenderProviderEntity;
import org.example.Pagination.PageRs;
import org.example.Error.NotFoundException;
import org.example.Repository.TenderProviderRepository;
import org.example.Repository.TenderRepository;
import org.example.Util.DateValidator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class TenderService {

    private static final Logger log = LoggerFactory.getLogger(TenderService.class);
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
        Page<TenderEntity> page = tenderRepository.findAll(pageable);
        // Используем PageRs.from с маппингом через toTenderRs
        return PageRs.from(page, this::toTenderRs);
    }

    @Transactional(readOnly = true)
    public TenderRs get(UUID id) {
        return toTenderRs(getEntity(id));
    }

    @Transactional
    public TenderRs create(TenderRq rq) {
        log.info("Создание тендера: {}", rq.tenderName());
        TenderEntity entity = new TenderEntity(rq.tenderName(), null);
        TenderEntity saved = tenderRepository.save(entity);

        for (var p : rq.providers()) {
            ProviderEntity provider = providerService.getEntity(p.providerId());
            TenderProviderEntity link = new TenderProviderEntity(saved, provider, p.participationDate());
            DateValidator.validateDate(link.getDate(), "Дата участия");
            tenderProviderRepository.save(link);
        }

        calculateAndSetFinalEstimation(saved);
        return toTenderRs(saved);
    }

    @Transactional
    public TenderRs update(UUID id, TenderRq rq) {
        log.info("Обновление тендера ID: {}", id);
        TenderEntity entity = getEntity(id);
        entity.setTenderName(rq.tenderName());

        // Удаляем старых поставщиков
        tenderProviderRepository.deleteAll(entity.getProviderLinks());
        entity.getProviderLinks().clear();

        for (var p : rq.providers()) {
            ProviderEntity provider = providerService.getEntity(p.providerId());
            TenderProviderEntity link = new TenderProviderEntity(entity, provider, p.participationDate());
            DateValidator.validateDate(link.getDate(), "Дата участия");
            tenderProviderRepository.save(link);
        }
        calculateAndSetFinalEstimation(entity);
        return toTenderRs(entity);
    }

    @Transactional
    public void delete(UUID id) {
        log.warn("Удаление тендера ID: {}", id);
        tenderRepository.delete(getEntity(id));
        log.info("Тендер ID {} удалён", id);
    }

    @Transactional
    public void addProviderToTender(UUID tenderId, UUID providerId, LocalDate participationDate) {
        log.info("Добавление поставщика {} в тендер {}", providerId, tenderId);
        DateValidator.validateDate(participationDate, "Дата участия");
        TenderEntity tender = getEntity(tenderId);
        ProviderEntity provider = providerService.getEntity(providerId);
        TenderProviderEntity link = new TenderProviderEntity(tender, provider, participationDate);
        tenderProviderRepository.save(link);
        calculateAndSetFinalEstimation(tender);
    }

    @Transactional(readOnly = true)
    public List<TenderRs> searchByName(String name) {
        return tenderRepository.searchByName(name, Pageable.unpaged()).stream()
                .map(this::toTenderRs)
                .collect(Collectors.toList());
    }

    // Вспомогательный метод для получения тендера с поставщиками
    private TenderRs toTenderRs(TenderEntity tender) {
        List<TenderProviderEntity> links = tenderProviderRepository.findByIdTenderId(tender.getId());
        List<TenderRs.ProviderInTender> providers = links.stream()
                .map(link -> new TenderRs.ProviderInTender(
                        link.getProvider().getId(),
                        link.getProvider().getProviderName(),
                        link.getProvider().getProductType(),
                        link.getProvider().getAverageEstimation(),
                        link.getDate()
                ))
                .collect(Collectors.toList());
        return TenderRs.from(tender, providers);
    }

    // Пересчёт средней оценки тендера
    private void calculateAndSetFinalEstimation(TenderEntity tender) {
        List<TenderProviderEntity> links = tenderProviderRepository.findByIdTenderId(tender.getId());
        double avg = links.stream()
                .mapToDouble(link -> link.getProvider().getAverageEstimation() != null
                        ? link.getProvider().getAverageEstimation() : 0.0)
                .average()
                .orElse(0.0);
        tender.setFinalEstimation(avg);
        tenderRepository.save(tender);
    }
}