package com.example.ms_factorizacion.Config;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
@Configuration
public class SwaggerConfig {
        @Bean
        public OpenAPI customopenAi(){
            return new OpenAPI()
                    .info(new Info()
                            .title("Api 2026 Juegos")
                            .version("1.0")
                            .description("documentacion de la API para el sistema"));
        }

}
