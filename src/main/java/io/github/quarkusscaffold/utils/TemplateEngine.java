package io.github.quarkusscaffold.utils;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Map;

public class TemplateEngine {

    private TemplateEngine() {}

    public static String render(String templatePath, Map<String, String> vars) throws IOException {
        try (InputStream is = TemplateEngine.class.getResourceAsStream(templatePath)) {
            if (is == null) {
                throw new IOException("Template not found: " + templatePath);
            }
            String content = new String(is.readAllBytes(), StandardCharsets.UTF_8);
            return replace(content, vars);
        }
    }

    private static String replace(String content, Map<String, String> vars) {
        for (Map.Entry<String, String> entry : vars.entrySet()) {
            content = content.replace("{{" + entry.getKey() + "}}", entry.getValue());
        }
        return content;
    }

    /** Convert PascalCase name to lower camelCase */
    public static String toLowerCamel(String name) {
        if (name == null || name.isEmpty()) return name;
        return Character.toLowerCase(name.charAt(0)) + name.substring(1);
    }

    /** Convert name to kebab-case (e.g. MyEntity -> my-entity) */
    public static String toKebab(String name) {
        return name.replaceAll("([A-Z])", "-$1").toLowerCase().replaceFirst("^-", "");
    }

    /** Convert package path to directory path (e.g. com.example -> com/example) */
    public static String packageToPath(String pkg) {
        return pkg.replace('.', '/');
    }
}
