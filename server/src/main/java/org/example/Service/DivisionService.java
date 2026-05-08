package org.example.Service;

import org.example.Entities.DivisionEntity;
import org.example.Entities.Types.Division_Type;
import org.example.Service.DivisionRq;
import org.example.Service.DivisionRs;
import org.example.Error.NotFoundException;
import org.example.Repository.DivisionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class DivisionService {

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
        DivisionEntity entity = new DivisionEntity(rq.name(), rq.divisionType());
        return DivisionRs.from(divisionRepository.save(entity));
    }

    @Transactional
    public DivisionRs update(UUID id, DivisionRq rq) {
        DivisionEntity entity = getEntity(id);
        entity.setName(rq.name());
        entity.setDivision_type(rq.divisionType());
        return DivisionRs.from(divisionRepository.save(entity));
    }

    @Transactional
    public void delete(UUID id) {
        divisionRepository.delete(getEntity(id));
    }

    @Transactional(readOnly = true)
    public List<DivisionRs> getByType(Division_Type type) {
        return divisionRepository.findByDivision_type(type).stream()
                .map(DivisionRs::from)
                .collect(Collectors.toList());
    }
}