package cl.ufro.isoft.rickmorty.config;

import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.concurrent.ConcurrentMapCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
@EnableCaching
public class AppConfig {

    @Bean
    public CacheManager cacheManager() {
        return new ConcurrentMapCacheManager("characters1To100", "locationById", "charactersStatusByIds");
    }

    @Bean
    public RestClient rickMortyRestClient() {
        return RestClient.builder()
                .baseUrl("https://rickandmortyapi.com/api")
                .build();
    }
}
