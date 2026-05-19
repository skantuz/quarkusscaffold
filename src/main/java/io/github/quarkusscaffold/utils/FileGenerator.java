package io.github.quarkusscaffold.utils;

import org.apache.maven.plugin.logging.Log;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

public class FileGenerator {

    private final Log log;
    private final Path baseDir;

    public FileGenerator(Log log, Path baseDir) {
        this.log = log;
        this.baseDir = baseDir;
    }

    public void generate(String templatePath, String targetRelativePath, Map<String, String> vars) throws IOException {
        String content = TemplateEngine.render(templatePath, vars);
        Path target = baseDir.resolve(targetRelativePath);
        Files.createDirectories(target.getParent());
        Files.writeString(target, content, StandardCharsets.UTF_8);
        log.info("Created: " + target);
    }

    public void createDir(String relativePath) throws IOException {
        Path dir = baseDir.resolve(relativePath);
        Files.createDirectories(dir);
        log.info("Created dir: " + dir);
    }
}
