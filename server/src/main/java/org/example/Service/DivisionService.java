package org.example.Service;

import org.example.Entities.DivisionEntity;
import org.example.Entities.Types.DivisionType;
import org.example.Error.NotFoundException;
import org.example.Repository.DivisionRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class DivisionService {
    private static final Logger log = LoggerFactory.getLogger(DivisionService.class);
    private final DivisionRepository divisionRepository;

    public DivisionService(DivisionRepository divisionRepository) {
        this.divisionRepository = divisionRepository;
    }

    @Transactional(readOnly = true)
    public DivisionEntity getEntity(UUID id) {
        return divisionRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(DivisionEntity.class, id));
    }

    @Transactional(readOnly = true)
    public List<DivisionRs> getAll() {
        return divisionRepository.findAll().stream()
                .map(DivisionRs::from)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public DivisionRs get(UUID id) {
        return DivisionRs.from(getEntity(id));
    }

    @Transactional
    public DivisionRs create(DivisionRq rq) {
        log.info("Создание подразделения: {} (тип: {})", rq.name(), rq.divisionType());
        DivisionEntity entity = new DivisionEntity(rq.name(), rq.divisionType());
        log.info("Подразделение создано с ID: {}", entity.getId());
        return DivisionRs.from(divisionRepository.save(entity));
    }

    @Transactional
    public DivisionRs update(UUID id, DivisionRq rq) {
        log.info("Обновление подразделения ID: {}", id);
        DivisionEntity entity = getEntity(id);
        entity.setName(rq.name());
        entity.setDivision_type(rq.divisionType());
        log.info("Подразделение ID {} обновлено", id);
        return DivisionRs.from(divisionRepository.save(entity));
    }

    @Transactional
    public void delete(UUID id) {
        log.warn("Удаление подразделения ID: {}", id);
        divisionRepository.delete(getEntity(id));
        log.info("Подразделение ID {} удалено", id);
    }

    @Transactional(readOnly = true)
    public List<DivisionRs> getByType(DivisionType type) {
        return divisionRepository.findByDivisionType(type).stream()
                .map(DivisionRs::from)
                .collect(Collectors.toList());
    }
}