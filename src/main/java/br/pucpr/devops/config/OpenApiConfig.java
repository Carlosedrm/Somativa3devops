package br.pucpr.devops.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

  // mostra a URL pública (ex.: Azure App Service) no seletor do Swagger
  @Value("${app.public-url:}") String publicUrl;

  @Bean
  public OpenAPI api() {
    OpenAPI openapi = new OpenAPI()
      .info(new Info()
        .title("API e Pipeline Java Spring + MySQL - GRUPO C")
        .description("Somativa 3: Hexadecimal and movies.")
        .version("v1")
        .contact(new Contact().name("prj-bcc-8u-e05").email("devops@example.com"))
        .license(new License().name("MIT")));
    if (!publicUrl.isBlank()) openapi.addServersItem(new Server().url(publicUrl));
    return openapi;
  }
}