package org.example.Service;

import org.example.Entities.ProviderEntity;
import org.example.Entities.PurchasePlanEntity;
import org.example.Entities.PurchaseRequestEntity;
import org.example.Entities.PurchaseRequestPurchasePlanEntity;
import org.example.Entities.Types.Status;
import org.example.Pagination.PageRs;
import org.example.Error.NotFoundException;
import org.example.Repository.PurchasePlanRepository;
import org.example.Repository.PurchaseRequestPurchasePlanRepository;
import org.example.Util.DateValidator;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class PurchasePlanService {

    private static final Logger log = LoggerFactory.getLogger(PurchasePlanService.class);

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
    public PurchasePlanRs create(PurchasePlanUpsertRq rq) {
        log.info("Создание плана закупок: {}", rq.planName());
        DateValidator.validateDate(rq.date(), "Дата плана");
        ProviderEntity provider = providerService.getEntity(rq.providerId());
        validateRequests(rq.requests(), provider);

        double totalPrice = calculateTotalPrice(rq.requests());
        PurchasePlanEntity plan = new PurchasePlanEntity(
                rq.planName(), rq.date(), rq.status(),
                (float) totalPrice, rq.comments(), provider
        );

        PurchasePlanEntity saved = planRepository.save(plan);
        saveLinks(saved, rq.requests());
        log.info("План создан с ID: {}, общая цена: {}", saved.getId(), saved.getPrice());
        return PurchasePlanRs.from(saved);
    }

    @Transactional
    public PurchasePlanRs update(UUID id, PurchasePlanUpsertRq rq) {
        log.info("Обновление плана закупок с ID: {}", id);
        DateValidator.validateDate(rq.date(), "Дата плана");
        PurchasePlanEntity plan = getEntity(id);
        if (plan.getOrder() != null) {
            throw new IllegalStateException("Нельзя изменить план, по которому уже создан заказ");
        }

        ProviderEntity provider = providerService.getEntity(rq.providerId());
        validateRequests(rq.requests(), provider);

        // 1. Удаляем старые связи из БД
        linkRepository.deleteByPlanId(plan.getId());
        // 2. Очищаем коллекцию в памяти (чтобы избежать каскадных операций)
        plan.getRequestLinks().clear();

        // 3. Обновляем основные поля
        plan.setPlanName(rq.planName());
        plan.setDate(rq.date());
        plan.setStatus(rq.status());
        plan.setComments(rq.comments());
        plan.setProvider(provider);

        // 4. Пересчитываем цену
        double totalPrice = calculateTotalPrice(rq.requests());
        plan.setPrice((float) totalPrice);

        // 5. Сохраняем новые связи
        saveLinks(plan, rq.requests());
        log.info("План закупок с ID {} обновлён", id);

        return PurchasePlanRs.from(planRepository.save(plan));
    }

    // вспомогательные методы
    private void validateRequests(List<PurchasePlanUpsertRq.RequestItem> items, ProviderEntity provider) {
        for (var item : items) {
            PurchaseRequestEntity req = requestService.getEntity(item.requestId());
            if (req.getStatus() != Status.Agreed) {
                throw new IllegalStateException("Заявка " + req.getId() + " не утверждена");
            }
            if (req.getProduct_type() != provider.getProductType()) {
                throw new IllegalStateException(
                        "Тип продукта заявки " + req.getProduct_type() +
                                " не соответствует типу поставщика " + provider.getProductType()
                );
            }
        }
    }

    private double calculateTotalPrice(List<PurchasePlanUpsertRq.RequestItem> items) {
        double total = 0.0;
        for (var item : items) {
            PurchaseRequestEntity req = requestService.getEntity(item.requestId());
            total += req.getPrice() * item.quantity();
        }
        return total;
    }

    private void saveLinks(PurchasePlanEntity plan, List<PurchasePlanUpsertRq.RequestItem> items) {
        for (var item : items) {
            PurchaseRequestEntity req = requestService.getEntity(item.requestId());
            PurchaseRequestPurchasePlanEntity link = new PurchaseRequestPurchasePlanEntity(req, plan, item.quantity());
            linkRepository.save(link);
            plan.getRequestLinks().add(link);
        }
    }

    @Transactional
    public void delete(UUID id) {
        log.warn("Удаление плана с ID: {}", id);
        planRepository.delete(getEntity(id));
        log.info("План с ID {} удалён", id);
    }

    @Transactional
    public void addRequestToPlan(UUID planId, UUID requestId, int quantity) {
        log.info("Добавление заявки {} в план {} с количеством {}", requestId, planId, quantity);
        PurchasePlanEntity plan = getEntity(planId);
        PurchaseRequestEntity request = requestService.getEntity(requestId);

        if (request.getStatus() != Status.Agreed) {
            throw new IllegalStateException("Заявка не утверждена");
        }
        if (request.getProduct_type() != plan.getProvider().getProductType()) {
            throw new IllegalStateException("Тип продукта не совпадает с типом поставщика");
        }

        // Проверка, не добавлена ли уже такая связь (опционально)
        // ...

        PurchaseRequestPurchasePlanEntity link = new PurchaseRequestPurchasePlanEntity(request, plan, quantity);
        linkRepository.save(link);

        // Пересчёт цены плана
        float newPrice = 0.0f;
        for (PurchaseRequestPurchasePlanEntity l : plan.getRequestLinks()) {
            newPrice += l.getPurchaseRequest().getPrice() * l.getQuantity();
        }
        plan.setPrice(newPrice);
        log.info("Заявка добавлена, новая цена плана: {}", plan.getPrice());
        planRepository.save(plan);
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
        if (start.isAfter(end)) {
            throw new IllegalArgumentException("Дата начала не может быть позже даты окончания");
        }
        DateValidator.validateDate(start, "Дата начала");
        DateValidator.validateDate(end, "Дата окончания");
        return PageRs.from(planRepository.findByDateBetween(start, end, pageable), PurchasePlanRs::from);
    }

    @Transactional
    public PurchasePlanRs changeStatus(UUID id, ChangeStatusRq rq) {
        log.info("Изменение статуса плана ID: {} на {}", id, rq.status());
        PurchasePlanEntity entity = getEntity(id);
        entity.setStatus(Status.valueOf(rq.status()));
        if (rq.comment() != null && !rq.comment().isBlank()) {
            entity.setComments(rq.comment());
        }
        log.info("Статус плана ID {} изменён на {} с комментарием: {}", id, rq.status(), rq.comment());
        return PurchasePlanRs.from(planRepository.save(entity));
    }
}