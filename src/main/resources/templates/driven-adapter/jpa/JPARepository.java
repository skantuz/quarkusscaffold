package {{basePackage}}.jpa;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class {{entityName}}JPARepository implements PanacheRepositoryBase<{{entityName}}Entity, String> {
}
