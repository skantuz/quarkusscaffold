package {{basePackage}}.jpa;

import {{basePackage}}.model.{{entityName}};
import {{basePackage}}.model.gateways.{{entityName}}Gateway;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@ApplicationScoped
public class {{entityName}}RepositoryAdapter implements {{entityName}}Gateway {

    @Inject
    {{entityName}}JPARepository repository;

    @Override
    @Transactional
    public {{entityName}} save({{entityName}} entity) {
        {{entityName}}Entity jpaEntity = toJPA(entity);
        repository.persistAndFlush(jpaEntity);
        return toDomain(jpaEntity);
    }

    @Override
    public Optional<{{entityName}}> findById(String id) {
        return repository.findByIdOptional(id).map(this::toDomain);
    }

    @Override
    public List<{{entityName}}> findAll() {
        return repository.listAll().stream()
            .map(this::toDomain)
            .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void deleteById(String id) {
        repository.deleteById(id);
    }

    private {{entityName}}Entity toJPA({{entityName}} domain) {
        {{entityName}}Entity entity = new {{entityName}}Entity();
        entity.setId(domain.getId());
        entity.setName(domain.getName());
        return entity;
    }

    private {{entityName}} toDomain({{entityName}}Entity entity) {
        return new {{entityName}}(entity.getId(), entity.getName());
    }
}
