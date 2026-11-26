package com.dodo.backendlab;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
public class BackendLabApplication {

    public static void main(String[] args) {
        SpringApplication.run(BackendLabApplication.class, args);
    }

}
