package cl.ufro.isoft.rickmorty.config;

import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
@EnableCaching
public class AppConfig {

    @Bean
    public RestClient rickMortyRestClient(RestClient.Builder builder) {
        return builder
                .baseUrl("https://rickandmortyapi.com/api")
                .build();
    }
}