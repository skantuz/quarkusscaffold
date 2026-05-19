package {{basePackage}}.model;

import java.util.UUID;

public class {{entityName}} {

    private String id;
    private String name;

    public {{entityName}}() {
        this.id = UUID.randomUUID().toString();
    }

    public {{entityName}}(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
