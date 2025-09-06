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
    public OpenAPI orderServiceAPISwagger()
    {
        return new OpenAPI()
                .info(
                        new Info().
                                title("Open Api Swagger ").
                                 description("It Deals With OrderService").license(new License().name("Apache 2.0")))
                .externalDocs(
                        new ExternalDocumentation().description("You can refer this link through wiki").url("https://en.wikipedia.org/wiki/Product-service_system"));
    }
}
