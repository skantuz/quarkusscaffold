package {{basePackage}}.usecase.{{entityNameLower}};

import {{basePackage}}.model.{{entityName}};
import {{basePackage}}.model.gateways.{{entityName}}Gateway;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class {{entityName}}UseCase {

    private final {{entityName}}Gateway {{entityNameLower}}Gateway;

    @Inject
    public {{entityName}}UseCase({{entityName}}Gateway {{entityNameLower}}Gateway) {
        this.{{entityNameLower}}Gateway = {{entityNameLower}}Gateway;
    }

    public {{entityName}} create({{entityName}} entity) {
        return {{entityNameLower}}Gateway.save(entity);
    }

    public Optional<{{entityName}}> findById(String id) {
        return {{entityNameLower}}Gateway.findById(id);
    }

    public List<{{entityName}}> findAll() {
        return {{entityNameLower}}Gateway.findAll();
    }

    public void delete(String id) {
        {{entityNameLower}}Gateway.deleteById(id);
    }
}
