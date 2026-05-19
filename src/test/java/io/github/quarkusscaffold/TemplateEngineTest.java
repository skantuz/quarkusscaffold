package io.github.quarkusscaffold;

import io.github.quarkusscaffold.utils.TemplateEngine;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TemplateEngineTest {

    @Test
    void toLowerCamel_convertsFirstCharToLower() {
        assertEquals("myEntity", TemplateEngine.toLowerCamel("MyEntity"));
        assertEquals("order", TemplateEngine.toLowerCamel("Order"));
    }

    @Test
    void toKebab_convertsPascalCaseToKebab() {
        assertEquals("my-entity", TemplateEngine.toKebab("MyEntity"));
        assertEquals("create-order", TemplateEngine.toKebab("CreateOrder"));
    }

    @Test
    void packageToPath_replacesDots() {
        assertEquals("com/example/myapp", TemplateEngine.packageToPath("com.example.myapp"));
    }

    @Test
    void render_replacesPlaceholders() throws Exception {
        String result = TemplateEngine.render("/templates/usecase/UseCase.java",
            java.util.Map.of(
                "basePackage", "com.example",
                "useCaseName", "CreateOrder",
                "useCaseNameLower", "createOrder"
            ));
        assertTrue(result.contains("package com.example.usecase.createOrder;"));
        assertTrue(result.contains("class CreateOrderUseCase"));
    }
}
