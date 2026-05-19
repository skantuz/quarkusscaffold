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

/**
 * Agrega un nuevo caso de uso al módulo domain/usecase.
 *
 * Uso (desde la raíz del proyecto generado):
 *   mvn quarkus-scaffold:generate-use-case -DuseCaseName=CreateOrder -Dpackage=com.example.myapp
 */
@Mojo(name = "generate-use-case", requiresProject = false)
public class GenerateUseCaseMojo extends AbstractMojo {

    @Parameter(property = "package", required = true)
    private String basePackage;

    @Parameter(property = "useCaseName", required = true)
    private String useCaseName;

    @Parameter(property = "projectDir", defaultValue = ".")
    private String projectDir;

    @Override
    public void execute() throws MojoExecutionException {
        try {
            Path base = Paths.get(projectDir).toAbsolutePath();
            FileGenerator gen = new FileGenerator(getLog(), base);
            String pkgPath = TemplateEngine.packageToPath(basePackage);
            String useCaseNameLower = TemplateEngine.toLowerCamel(useCaseName);

            Map<String, String> vars = Map.of(
                "basePackage", basePackage,
                "useCaseName", useCaseName,
                "useCaseNameLower", useCaseNameLower
            );

            String targetPath = "domain/usecase/src/main/java/" + pkgPath + "/usecase/"
                + useCaseNameLower + "/" + useCaseName + "UseCase.java";

            gen.generate("/templates/usecase/UseCase.java", targetPath, vars);

            getLog().info("Caso de uso generado: " + useCaseName + "UseCase");
            getLog().info("Recuerda registrar el bean en application/src/main/resources/application.properties si es necesario.");

        } catch (Exception e) {
            throw new MojoExecutionException("Error generando el caso de uso: " + e.getMessage(), e);
        }
    }
}
