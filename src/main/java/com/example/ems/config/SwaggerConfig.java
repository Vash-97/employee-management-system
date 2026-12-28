package com.example.ems.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springdoc.core.customizers.OperationCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {

        String securitySchemeName = "Bearer Authentication";

        return new OpenAPI()
                .info(new Info()
                        .title("员工管理系统 API")
                        .version("1.0.0")
                        .description("企业级员工管理系统接口文档")
                )
                .components(
                        new Components()
                                .addSecuritySchemes(
                                        securitySchemeName,
                                        new SecurityScheme()
                                                .name(securitySchemeName)
                                                .type(SecurityScheme.Type.HTTP)
                                                .scheme("bearer")
                                                .bearerFormat("JWT")
                                )
                );
    }
    @Bean
    public OperationCustomizer customize() {
        return (operation, handlerMethod) -> {
            if (!handlerMethod.getBeanType().getSimpleName()
                    .equals("LoginController")) {
                operation.addSecurityItem(
                        new SecurityRequirement()
                                .addList("Bearer Authentication")
                );
            }
            return operation;
        };
    }
}