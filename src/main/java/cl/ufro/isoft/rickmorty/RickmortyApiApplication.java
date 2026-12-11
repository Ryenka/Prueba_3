package cl.ufro.isoft.rickmorty;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class RickmortyApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(RickmortyApiApplication.class, args);
    }
}
