package com.rodrigobsjava.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;

/**
 * Configuração do OpenAPI/Swagger para documentação da API.
 */
@Configuration
public class OpenApiConfig {

	@Bean
	public OpenAPI customOpenAPI() {
		return new OpenAPI()
			.info(new Info()
				.title("Números Pares e Ímpares API")
				.version("1.0.0")
				.description("API REST para separação de números inteiros em pares e ímpares. " +
					"Desenvolvida com Spring Boot 3, seguindo arquitetura DDD e princípios de código limpo.")
				.contact(new Contact()
					.name("Rodrigo Barbosa de Sousa")
					.url("https://github.com/rodrigobsjava"))
				.license(new License()
					.name("MIT License")
					.url("https://opensource.org/licenses/MIT")));
	}
}

