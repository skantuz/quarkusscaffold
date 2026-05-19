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
 * Agrega un nuevo entry point al proyecto.
 *
 * Tipos soportados:
 *   rest        - Jakarta REST Resource
 *   async-event - Kafka Consumer
 *
 * Uso:
 *   mvn quarkus-scaffold:generate-entry-point -Dname=Orders -Dtype=rest -Dpackage=com.example.myapp
 *   mvn quarkus-scaffold:generate-entry-point -Dname=Orders -Dtype=async-event -Dpackage=com.example.myapp
 */
@Mojo(name = "generate-entry-point", requiresProject = false)
public class GenerateEntryPointMojo extends AbstractMojo {

    private static final Set<String> SUPPORTED_TYPES = Set.of("rest", "async-event");

    @Parameter(property = "package", required = true)
    private String basePackage;

    @Parameter(property = "name", required = true)
    private String name;

    @Parameter(property = "type", defaultValue = "rest")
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

            // entityName/entityNameLower como aliases para compatibilidad con templates compartidos
            Map<String, String> vars = Map.ofEntries(
                Map.entry("basePackage", basePackage),
                Map.entry("artifactId", artifactId),
                Map.entry("name", name),
                Map.entry("nameLower", nameLower),
                Map.entry("moduleName", moduleName),
                Map.entry("entityName", name),
                Map.entry("entityNameLower", nameLower)
            );

            String moduleDir = "infrastructure/entry-points/" + moduleName;

            switch (type) {
                case "rest" -> {
                    gen.generate("/templates/entry-point/rest/entry-point-pom.xml",
                        moduleDir + "/pom.xml", vars);
                    gen.generate("/templates/entry-point/rest/ApiRest.java",
                        moduleDir + "/src/main/java/" + pkgPath + "/api/" + name + "Resource.java", vars);
                    getLog().info("Agrega '<module>" + moduleName + "</module>' al pom.xml de infrastructure/entry-points.");
                }
                case "async-event" -> {
                    gen.generate("/templates/entry-point/async-event/async-pom.xml",
                        moduleDir + "/pom.xml", vars);
                    gen.generate("/templates/entry-point/async-event/Consumer.java",
                        moduleDir + "/src/main/java/" + pkgPath + "/consumer/" + name + "Consumer.java", vars);
                    getLog().info("Agrega '<module>" + moduleName + "</module>' al pom.xml de infrastructure/entry-points.");
                }
            }

            getLog().info("Entry point generado: " + moduleName);

        } catch (Exception e) {
            throw new MojoExecutionException("Error generando el entry point: " + e.getMessage(), e);
        }
    }
}
