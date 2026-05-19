package io.github.quarkusscaffold.mojos;

import io.github.quarkusscaffold.utils.FileGenerator;
import io.github.quarkusscaffold.utils.TemplateEngine;
import org.apache.maven.plugin.AbstractMojo;
import org.apache.maven.plugin.MojoExecutionException;
import org.apache.maven.plugins.annotations.Mojo;
import org.apache.maven.plugins.annotations.Parameter;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;
import java.util.Set;

/**
 * Agrega un nuevo driven adapter al proyecto.
 *
 * Tipos soportados:
 *   jpa         - Quarkus Panache JPA repository
 *   rest-client - MicroProfile REST Client
 *
 * Uso:
 *   mvn quarkus-scaffold:generate-driven-adapter \
 *     -Dname=Orders -Dtype=jpa \
 *     -Dpackage=com.example.myapp -DartifactId=my-app
 */
@Mojo(name = "generate-driven-adapter", requiresProject = false)
public class GenerateDrivenAdapterMojo extends AbstractMojo {

    private static final Set<String> SUPPORTED_TYPES = Set.of("jpa", "rest-client");

    @Parameter(property = "package", required = true)
    private String basePackage;

    @Parameter(property = "name", required = true)
    private String name;

    @Parameter(property = "type", defaultValue = "jpa")
    private String type;

    /** artifactId del proyecto padre (el root pom.xml). Coincide con projectName en generate. */
    @Parameter(property = "artifactId", defaultValue = "parent-project")
    private String artifactId;

    @Parameter(property = "projectDir", defaultValue = ".")
    private String projectDir;

    @Override
    public void execute() throws MojoExecutionException {
        if (!SUPPORTED_TYPES.contains(type)) {
            throw new MojoExecutionException(
                "Tipo no soportado: '" + type + "'. Tipos válidos: " + SUPPORTED_TYPES);
        }

        try {
            Path base = Paths.get(projectDir).toAbsolutePath();
            FileGenerator gen = new FileGenerator(getLog(), base);
            String pkgPath = TemplateEngine.packageToPath(basePackage);
            String nameLower = TemplateEngine.toLowerCamel(name);
            String moduleName = TemplateEngine.toKebab(name) + "-" + type;

            // entityName/entityNameLower son aliases de name/nameLower
            // para reusar los mismos templates tanto en generate como en generate-driven-adapter
            Map<String, String> vars = Map.ofEntries(
                Map.entry("basePackage", basePackage),
                Map.entry("artifactId", artifactId),
                Map.entry("name", name),
                Map.entry("nameLower", nameLower),
                Map.entry("moduleName", moduleName),
                Map.entry("entityName", name),
                Map.entry("entityNameLower", nameLower)
            );

            String moduleDir = "infrastructure/driven-adapters/" + moduleName;

            switch (type) {
                case "jpa" -> {
                    gen.generate("/templates/driven-adapter/jpa/adapter-pom.xml",
                        moduleDir + "/pom.xml", vars);
                    gen.generate("/templates/driven-adapter/jpa/JPAEntity.java",
                        moduleDir + "/src/main/java/" + pkgPath + "/jpa/" + name + "Entity.java", vars);
                    gen.generate("/templates/driven-adapter/jpa/JPARepository.java",
                        moduleDir + "/src/main/java/" + pkgPath + "/jpa/" + name + "JPARepository.java", vars);
                    gen.generate("/templates/driven-adapter/jpa/JPARepositoryAdapter.java",
                        moduleDir + "/src/main/java/" + pkgPath + "/jpa/" + name + "RepositoryAdapter.java", vars);
                }
                case "rest-client" -> {
                    gen.generate("/templates/driven-adapter/rest-client/client-pom.xml",
                        moduleDir + "/pom.xml", vars);
                    gen.generate("/templates/driven-adapter/rest-client/RestClientInterface.java",
                        moduleDir + "/src/main/java/" + pkgPath + "/client/" + name + "RestClient.java", vars);
                    gen.generate("/templates/driven-adapter/rest-client/RestClientAdapterImpl.java",
                        moduleDir + "/src/main/java/" + pkgPath + "/client/" + name + "RestClientAdapter.java", vars);
                }
            }

            getLog().info("Driven adapter generado: " + moduleName);
            getLog().info("Agrega '<module>" + moduleName + "</module>' al pom.xml de infrastructure/driven-adapters.");

        } catch (Exception e) {
            throw new MojoExecutionException("Error generando el driven adapter: " + e.getMessage(), e);
        }
    }
}
