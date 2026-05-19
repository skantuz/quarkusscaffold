package {{basePackage}}.model.gateways;

import {{basePackage}}.model.{{entityName}};
import java.util.List;
import java.util.Optional;

public interface {{entityName}}Gateway {

    {{entityName}} save({{entityName}} entity);

    Optional<{{entityName}}> findById(String id);

    List<{{entityName}}> findAll();

    void deleteById(String id);
}
