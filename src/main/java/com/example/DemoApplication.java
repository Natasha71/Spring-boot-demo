package com.example;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.beans.factory.annotation.Autowired;

@SpringBootApplication
public class DemoApplication implements CommandLineRunner {

    @Autowired
    private Car carMixedConfig; // Spring Boot сам внедрит зависимость

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        // Spring Boot сам создает контекст, поэтому не нужно создавать его вручную

        // Получение бина из Java Config контекста (Spring Boot сам его создаст)
        System.out.println("Car (Mixed Config): " + carMixedConfig);

        // Не нужно закрывать контекст, Spring Boot сам об этом позаботится
    }
}

