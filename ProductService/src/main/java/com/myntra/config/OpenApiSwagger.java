package com.myntra.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiSwagger {

    @Bean
    public OpenAPI openApi()
    {
        return new OpenAPI().info(
                  new Info().
                          title("OPEN API SWAGGER").
                           description("IT DEALS WITH PRODUCT SERVICE").
                            license(new License().name("APACHE 2.0"))
                          ).
                externalDocs(
                        new ExternalDocumentation().
                           description("YOU CAN REFER THIS LINK THROUGH WIKI").
                             url("https://en.wikipedia.org/wiki/Product-service_system"));
    }
}
