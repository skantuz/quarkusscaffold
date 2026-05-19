# quarkus-scaffold-maven-plugin

[![Maven Central](https://img.shields.io/maven-central/v/io.github.skantuz/quarkus-scaffold-maven-plugin)](https://central.sonatype.com/artifact/io.github.skantuz/quarkus-scaffold-maven-plugin)
[![License](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](https://www.apache.org/licenses/LICENSE-2.0)

Maven plugin para generar proyectos **Quarkus** siguiendo **Clean Architecture**.

## Estructura que genera

```
my-app/
├── pom.xml                                  ← Padre (aggregator)
├── domain/
│   ├── model/                               ← Entidades y gateway interfaces (Java puro)
│   └── usecase/                             ← Lógica de negocio (Java puro)
├── infrastructure/
│   ├── entry-points/
│   │   └── api-rest/                        ← Jakarta REST Resources + OpenAPI
│   └── driven-adapters/
│       └── jpa-repository/                  ← Panache JPA + PostgreSQL
└── application/                             ← Quarkus app (main + configuración)
    └── src/main/resources/
        └── application.properties           ← Configs para dev/test/prod
```

---

## Uso rápido

### Agregar el plugin al proyecto (una vez publicado)

```xml
<plugin>
    <groupId>io.github.skantuz</groupId>
    <artifactId>quarkus-scaffold-maven-plugin</artifactId>
    <version>1.0.0</version>
</plugin>
```

### Comandos

```bash
# Generar proyecto nuevo
mvn io.github.skantuz:quarkus-scaffold-maven-plugin:generate \
  -Dpackage=com.ejemplo.miapp \
  -DprojectName=mi-app

# Agregar caso de uso
mvn quarkus-scaffold:generate-use-case \
  -DuseCaseName=CrearOrden \
  -Dpackage=com.ejemplo.miapp \
  -DartifactId=mi-app

# Agregar entry point REST
mvn quarkus-scaffold:generate-entry-point \
  -Dname=Ordenes -Dtype=rest \
  -Dpackage=com.ejemplo.miapp \
  -DartifactId=mi-app

# Agregar entry point Kafka consumer
mvn quarkus-scaffold:generate-entry-point \
  -Dname=Ordenes -Dtype=async-event \
  -Dpackage=com.ejemplo.miapp \
  -DartifactId=mi-app

# Agregar driven adapter JPA
mvn quarkus-scaffold:generate-driven-adapter \
  -Dname=Ordenes -Dtype=jpa \
  -Dpackage=com.ejemplo.miapp \
  -DartifactId=mi-app

# Agregar driven adapter REST Client externo
mvn quarkus-scaffold:generate-driven-adapter \
  -Dname=Pagos -Dtype=rest-client \
  -Dpackage=com.ejemplo.miapp \
  -DartifactId=mi-app
```

---

## Parámetros

| Goal | Parámetro | Requerido | Default | Descripción |
|------|-----------|-----------|---------|-------------|
| `generate` | `package` | ✅ | — | Package base, ej: `com.example.myapp` |
| `generate` | `projectName` | | `my-quarkus-app` | Nombre del proyecto |
| `generate` | `quarkusVersion` | | `3.17.4` | Versión de Quarkus |
| `generate` | `javaVersion` | | `17` | Versión de Java |
| `generate` | `outputDir` | | `.` | Directorio de salida |
| `generate-use-case` | `useCaseName` | ✅ | — | Nombre PascalCase, ej: `CreateOrder` |
| `generate-entry-point` | `name` | ✅ | — | Nombre PascalCase, ej: `Orders` |
| `generate-entry-point` | `type` | | `rest` | `rest` \| `async-event` |
| `generate-driven-adapter` | `name` | ✅ | — | Nombre PascalCase, ej: `Orders` |
| `generate-driven-adapter` | `type` | | `jpa` | `jpa` \| `rest-client` |
| todos (standalone) | `package` | ✅ | — | Package base |
| todos (standalone) | `artifactId` | | `parent-project` | artifactId del pom padre |
| todos (standalone) | `projectDir` | | `.` | Raíz del proyecto existente |

---

## Desarrollo local

```bash
git clone https://github.com/skantuz/quarkusscaffold.git
cd quarkusscaffold
mvn install
```

---

## Licencia

Apache License 2.0
