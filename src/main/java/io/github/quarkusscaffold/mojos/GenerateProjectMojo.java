package io.github.quarkusscaffold.mojos;

import io.github.quarkusscaffold.utils.FileGenerator;
import io.github.quarkusscaffold.utils.TemplateEngine;
import org.apache.maven.plugin.AbstractMojo;
import org.apache.maven.plugin.MojoExecutionException;
import org.apache.maven.plugins.annotations.Mojo;
import org.apache.maven.plugins.annotations.Parameter;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

/**
 * Genera la estructura completa de un proyecto Quarkus con Clean Architecture.
 *
 * Uso:
 *   mvn quarkus-scaffold:generate -Dpackage=com.example.myapp -DprojectName=my-app
 */
@Mojo(name = "generate", requiresProject = false)
public class GenerateProjectMojo extends AbstractMojo {

    @Parameter(property = "package", required = true)
    private String basePackage;

    @Parameter(property = "projectName", defaultValue = "my-quarkus-app")
    private String projectName;

    @Parameter(property = "quarkusVersion", defaultValue = "3.17.4")
    private String quarkusVersion;

    @Parameter(property = "javaVersion", defaultValue = "17")
    private String javaVersion;

    @Parameter(property = "outputDir", defaultValue = ".")
    private String outputDir;

    @Override
    public void execute() throws MojoExecutionException {
        try {
            Path projectDir = Paths.get(outputDir).resolve(projectName).toAbsolutePath();
            FileGenerator gen = new FileGenerator(getLog(), projectDir);

            String pkgPath = TemplateEngine.packageToPath(basePackage);
            String entityName = "Sample";
            String entityNameLower = "sample";

            // Base vars compartidos por todos los templates
            Map<String, String> base = new HashMap<>();
            base.put("basePackage", basePackage);
            base.put("pkgPath", pkgPath);
            base.put("projectName", projectName);
            base.put("artifactId", projectName);
            base.put("quarkusVersion", quarkusVersion);
            base.put("javaVersion", javaVersion);
            base.put("entityName", entityName);
            base.put("entityNameLower", entityNameLower);
            base.put("name", entityName);
            base.put("nameLower", entityNameLower);

            getLog().info("=== Generando proyecto Quarkus: " + projectName + " ===");

            // Parent POM
            gen.generate("/templates/structure/parent-pom.xml", "pom.xml", base);

            // domain/model
            gen.generate("/templates/structure/domain-model-pom.xml", "domain/model/pom.xml", base);
            gen.generate("/templates/structure/SampleEntity.java",
                "domain/model/src/main/java/" + pkgPath + "/model/" + entityName + ".java", base);
            gen.generate("/templates/structure/SampleGateway.java",
                "domain/model/src/main/java/" + pkgPath + "/model/gateways/" + entityName + "Gateway.java", base);
            gen.createDir("domain/model/src/test/java/" + pkgPath + "/model");

            // domain/usecase
            gen.generate("/templates/structure/domain-usecase-pom.xml", "domain/usecase/pom.xml", base);
            gen.generate("/templates/structure/SampleUseCase.java",
                "domain/usecase/src/main/java/" + pkgPath + "/usecase/" + entityNameLower + "/" + entityName + "UseCase.java", base);
            gen.createDir("domain/usecase/src/test/java/" + pkgPath + "/usecase");

            // infrastructure/entry-points/api-rest
            Map<String, String> restVars = new HashMap<>(base);
            restVars.put("moduleName", "api-rest");
            gen.generate("/templates/entry-point/rest/entry-point-pom.xml",
                "infrastructure/entry-points/api-rest/pom.xml", restVars);
            gen.generate("/templates/entry-point/rest/ApiRest.java",
                "infrastructure/entry-points/api-rest/src/main/java/" + pkgPath + "/api/ApiRest.java", restVars);
            gen.createDir("infrastructure/entry-points/api-rest/src/test/java/" + pkgPath + "/api");

            // infrastructure/driven-adapters/jpa-repository
            Map<String, String> jpaVars = new HashMap<>(base);
            jpaVars.put("moduleName", "jpa-repository");
            gen.generate("/templates/driven-adapter/jpa/adapter-pom.xml",
                "infrastructure/driven-adapters/jpa-repository/pom.xml", jpaVars);
            gen.generate("/templates/driven-adapter/jpa/JPAEntity.java",
                "infrastructure/driven-adapters/jpa-repository/src/main/java/" + pkgPath + "/jpa/" + entityName + "Entity.java", jpaVars);
            gen.generate("/templates/driven-adapter/jpa/JPARepository.java",
                "infrastructure/driven-adapters/jpa-repository/src/main/java/" + pkgPath + "/jpa/" + entityName + "JPARepository.java", jpaVars);
            gen.generate("/templates/driven-adapter/jpa/JPARepositoryAdapter.java",
                "infrastructure/driven-adapters/jpa-repository/src/main/java/" + pkgPath + "/jpa/" + entityName + "RepositoryAdapter.java", jpaVars);
            gen.createDir("infrastructure/driven-adapters/jpa-repository/src/test/java/" + pkgPath + "/jpa");

            // application
            gen.generate("/templates/structure/application-pom.xml", "application/pom.xml", base);
            gen.generate("/templates/structure/application.properties",
                "application/src/main/resources/application.properties", base);
            gen.createDir("application/src/main/docker");
            gen.createDir("application/src/test/java/" + pkgPath);

            getLog().info("");
            getLog().info("=== Proyecto generado exitosamente en: " + projectDir + " ===");
            getLog().info("");
            getLog().info("Pasos siguientes:");
            getLog().info("  cd " + projectName);
            getLog().info("  (modo dev)  cd application && mvn quarkus:dev");
            getLog().info("");
            getLog().info("Agregar componentes:");
            getLog().info("  mvn quarkus-scaffold:generate-use-case -DuseCaseName=CreateOrder -Dpackage=" + basePackage + " -DartifactId=" + projectName);
            getLog().info("  mvn quarkus-scaffold:generate-entry-point -Dname=Orders -Dtype=rest -Dpackage=" + basePackage + " -DartifactId=" + projectName);
            getLog().info("  mvn quarkus-scaffold:generate-driven-adapter -Dname=Orders -Dtype=jpa -Dpackage=" + basePackage + " -DartifactId=" + projectName);

        } catch (Exception e) {
            throw new MojoExecutionException("Error generando el proyecto: " + e.getMessage(), e);
        }
    }
}
