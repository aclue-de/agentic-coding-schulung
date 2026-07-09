package de.rewe.marketbasket.core.service;

import de.rewe.marketbasket.core.mapper.BaseMapper;
import de.rewe.marketbasket.core.model.BaseModel;
import de.rewe.marketbasket.data.entity.BaseEntity;
import de.rewe.marketbasket.data.repository.BaseRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.transaction.annotation.Transactional;

/**
 * Reusable CRUD implementation at model level. Wraps the repository (entities) and the
 * {@link BaseMapper} so that concrete services work purely with models.
 */
public abstract class AbstractService<M extends BaseModel, E extends BaseEntity, ID>
        implements CrudService<M, ID> {

    protected final BaseRepository<E, ID> repository;
    protected final BaseMapper<E, M> mapper;

    protected AbstractService(BaseRepository<E, ID> repository, BaseMapper<E, M> mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<M> findAll() {
        // Transaction stays open through mapping → LAZY collections (e.g. tags) load correctly.
        return mapper.toModel(repository.findAll());
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<M> findById(ID id) {
        return repository.findById(id).map(mapper::toModel);
    }

    @Override
    @Transactional
    public M create(M model) {
        E saved = repository.save(mapper.toEntity(model));
        return mapper.toModel(saved);
    }

    @Override
    @Transactional
    public void deleteById(ID id) {
        repository.deleteById(id);
    }
}
