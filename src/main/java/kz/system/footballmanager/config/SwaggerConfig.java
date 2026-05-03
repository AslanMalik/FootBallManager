package kz.system.footballmanager.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI footballManagerOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Football Manager API")
                        .description("REST API for Football Manager – clubs, players, matches, transfers")
                        .version("1.0.0"));
    }
}
