package com.niceactimize.sida.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * OpenAPI/Swagger configuration
 */
@Configuration
public class OpenApiConfig {
    
    @Bean
    public OpenAPI sidaOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("SIDA - Synthetic Identity Defense AI")
                        .description("Real-time synthetic identity fraud detection API")
                        .version("1.0.0-MVP")
                        .contact(new Contact()
                                .name("NICE Actimize")
                                .url("https://github.com/hoodini/nice-actimize-sida"))
                        .license(new License()
                                .name("MIT License")
                                .url("https://opensource.org/licenses/MIT")));
    }
}
