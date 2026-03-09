package main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {
        "main",
        "controller",
        "dao",
        "database",
        "model"
})
public class ArLivreApplication {
    public static void main(String[] args) {
        SpringApplication.run(ArLivreApplication.class, args);
    }
}