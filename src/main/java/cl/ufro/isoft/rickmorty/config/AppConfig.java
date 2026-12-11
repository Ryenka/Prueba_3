package cl.ufro.isoft.rickmorty.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class AppConfig {

    @Bean
    public RestClient rickMortyRestClient() {
        return RestClient.builder()
                .baseUrl("https://rickandmortyapi.com/api")
                .build();
    }
}