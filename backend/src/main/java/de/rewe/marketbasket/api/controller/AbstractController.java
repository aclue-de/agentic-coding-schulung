package de.rewe.marketbasket.api.controller;

import de.rewe.marketbasket.api.contract.BaseReply;
import de.rewe.marketbasket.api.contract.BaseRequest;
import de.rewe.marketbasket.api.mapper.BaseContractMapper;
import de.rewe.marketbasket.core.model.BaseModel;
import de.rewe.marketbasket.core.service.CrudService;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Generic CRUD endpoints. Depends only on the {@link CrudService} contract (models only), never on the
 * persistence layer, and maps Model &harr; Contract. Concrete controllers add @RestController and @RequestMapping.
 */
public abstract class AbstractController<M extends BaseModel, Q extends BaseRequest, S extends BaseReply, ID> {

    protected final CrudService<M, ID> service;
    protected final BaseContractMapper<M, Q, S> contractMapper;

    protected AbstractController(CrudService<M, ID> service, BaseContractMapper<M, Q, S> contractMapper) {
        this.service = service;
        this.contractMapper = contractMapper;
    }

    @GetMapping
    public List<S> findAll() {
        return contractMapper.toReply(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<S> findById(@PathVariable("id") ID id) {
        return service.findById(id)
                .map(contractMapper::toReply)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public S create(@RequestBody Q request) {
        return contractMapper.toReply(service.create(contractMapper.toModel(request)));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("id") ID id) {
        service.deleteById(id);
    }
}
