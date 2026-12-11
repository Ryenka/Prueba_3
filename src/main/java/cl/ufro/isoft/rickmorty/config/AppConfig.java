package cl.ufro.isoft.rickmorty.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

import java.time.Duration;

@Configuration
public class AppConfig {
@Bean
    public RestTemplate restTemplate() {
        var factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(Duration.ofSeconds(5));
        factory.setReadTimeout(Duration.ofSeconds(30));

        var rest = new RestTemplate(factory);
        rest.getInterceptors().add((request, body, execution) -> {
            request.getHeaders().set("User-Agent", "pokemon-api-academia/1.0");
            request.getHeaders().set("Accept", "application/json");
            return execution.execute(request, body);
        });
        return rest;
    }

}